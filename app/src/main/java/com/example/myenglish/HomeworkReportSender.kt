package com.example.myenglish
import java.util.concurrent.atomic.AtomicBoolean
import java.util.UUID
import org.json.JSONObject
import org.json.JSONArray
import android.content.Context

import android.util.Log
import java.io.OutputStreamWriter
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder

private const val HOMEWORK_REPORT_URL = "https://script.google.com/macros/s/AKfycbyi6cDyYEuDI3n6XNZhDrbt-3I7h3cYg7cfaEkJCpKI4_TYVd-vIOHmWcfkDGrl4O3g/exec"
private const val REPORT_CONNECT_TIMEOUT_MS = 15000
private const val REPORT_READ_TIMEOUT_MS = 60000
private const val MAX_REPORT_REDIRECTS = 8
private const val REPORT_LOG_TAG = "MyEnglishReport"

@Volatile
private var latestReportFailure = ""

fun latestReportFailureDetail(): String = latestReportFailure

private const val PENDING_REPORT_PREFS =
    "my_english_pending_reports"

private const val PENDING_PRACTICE_REPORTS_KEY =
    "pending_practice_reports"


private data class PendingPracticeReport(
    val submissionId: String,
    val studentName: String,
    val lessonName: String,
    val homeworkType: String,
    val scoreText: String,
    val report: String,
    val createdAtMillis: Long
)


private val pendingPracticeReportLock =
    Any()

private val pendingPracticeRetryRunning =
    AtomicBoolean(false)


private fun buildHomeworkReportPostData(
    submissionId: String,
    studentName: String,
    lessonName: String,
    homeworkType: String,
    scoreText: String,
    report: String
): String {

    return "studentName=" +
            encodeForPost(studentName) +
            "&lessonName=" +
            encodeForPost(lessonName) +
            "&homeworkType=" +
            encodeForPost(homeworkType) +
            "&scoreText=" +
            encodeForPost(scoreText) +
            "&report=" +
            encodeForPost(report) +
            "&submissionId=" +
            encodeForPost(submissionId)
}


private fun pendingPracticePrefs(
    context: Context
) =
    context.getSharedPreferences(
        PENDING_REPORT_PREFS,
        Context.MODE_PRIVATE
    )


private fun loadPendingPracticeReports(
    context: Context
): List<PendingPracticeReport> {

    synchronized(pendingPracticeReportLock) {

        val raw =
            pendingPracticePrefs(context)
                .getString(
                    PENDING_PRACTICE_REPORTS_KEY,
                    "[]"
                )
                ?: "[]"


        return try {

            val array =
                JSONArray(raw)

            val reports =
                mutableListOf<PendingPracticeReport>()


            for (index in 0 until array.length()) {

                val item =
                    array.optJSONObject(index)
                        ?: continue


                val submissionId =
                    item.optString(
                        "submissionId"
                    )

                if (submissionId.isBlank()) {
                    continue
                }


                reports.add(
                    PendingPracticeReport(
                        submissionId =
                            submissionId,
                        studentName =
                            item.optString(
                                "studentName"
                            ),
                        lessonName =
                            item.optString(
                                "lessonName"
                            ),
                        homeworkType =
                            item.optString(
                                "homeworkType"
                            ),
                        scoreText =
                            item.optString(
                                "scoreText"
                            ),
                        report =
                            item.optString(
                                "report"
                            ),
                        createdAtMillis =
                            item.optLong(
                                "createdAtMillis"
                            )
                    )
                )
            }


            reports

        } catch (error: Exception) {

            Log.e(
                REPORT_LOG_TAG,
                "Could not read pending practice reports",
                error
            )

            emptyList()
        }
    }
}


private fun savePendingPracticeReports(
    context: Context,
    reports: List<PendingPracticeReport>
): Boolean {

    synchronized(pendingPracticeReportLock) {

        return try {

            val array =
                JSONArray()


            reports.forEach { item ->

                array.put(
                    JSONObject()
                        .put(
                            "submissionId",
                            item.submissionId
                        )
                        .put(
                            "studentName",
                            item.studentName
                        )
                        .put(
                            "lessonName",
                            item.lessonName
                        )
                        .put(
                            "homeworkType",
                            item.homeworkType
                        )
                        .put(
                            "scoreText",
                            item.scoreText
                        )
                        .put(
                            "report",
                            item.report
                        )
                        .put(
                            "createdAtMillis",
                            item.createdAtMillis
                        )
                )
            }


            pendingPracticePrefs(context)
                .edit()
                .putString(
                    PENDING_PRACTICE_REPORTS_KEY,
                    array.toString()
                )
                .commit()

        } catch (error: Exception) {

            Log.e(
                REPORT_LOG_TAG,
                "Could not save pending practice reports",
                error
            )

            false
        }
    }
}


private fun queuePendingPracticeReport(
    context: Context,
    pending: PendingPracticeReport
): Boolean {

    synchronized(pendingPracticeReportLock) {

        val existing =
            loadPendingPracticeReports(context)


        if (
            existing.any {
                it.submissionId ==
                    pending.submissionId
            }
        ) {
            return true
        }


        val saved =
            savePendingPracticeReports(
                context,
                existing + pending
            )


        if (saved) {

            Log.d(
                REPORT_LOG_TAG,
                "Practice report queued: " +
                    pending.submissionId
            )
        }


        return saved
    }
}


private fun removePendingPracticeReport(
    context: Context,
    submissionId: String
): Boolean {

    synchronized(pendingPracticeReportLock) {

        val remaining =
            loadPendingPracticeReports(context)
                .filterNot {
                    it.submissionId ==
                        submissionId
                }


        return savePendingPracticeReports(
            context,
            remaining
        )
    }
}


fun pendingPracticeReportCount(
    context: Context
): Int {

    return loadPendingPracticeReports(
        context.applicationContext
    ).size
}


fun retryPendingPracticeReports(
    context: Context
) {

    val appContext =
        context.applicationContext


    if (
        !pendingPracticeRetryRunning
            .compareAndSet(
                false,
                true
            )
    ) {
        return
    }


    Thread {

        try {

            val pending =
                loadPendingPracticeReports(
                    appContext
                )


            if (pending.isEmpty()) {
                return@Thread
            }


            Log.d(
                REPORT_LOG_TAG,
                "Retrying ${pending.size} " +
                    "pending practice report(s)"
            )


            for (item in pending) {

                latestReportFailure = ""


                val success =
                    try {

                        postToReportEndpoint(
                            buildHomeworkReportPostData(
                                submissionId =
                                    item.submissionId,
                                studentName =
                                    item.studentName,
                                lessonName =
                                    item.lessonName,
                                homeworkType =
                                    item.homeworkType,
                                scoreText =
                                    item.scoreText,
                                report =
                                    item.report
                            )
                        )

                    } catch (error: Exception) {

                        recordReportFailure(
                            "${error.javaClass.simpleName}: " +
                                "${error.message ?: "No error message"}",
                            error
                        )

                        false
                    }


                if (!success) {

                    /*
                     * Most failures here are connectivity-wide.
                     * Stop this retry pass and leave this report
                     * plus everything after it safely queued.
                     */
                    break
                }


                if (
                    removePendingPracticeReport(
                        appContext,
                        item.submissionId
                    )
                ) {

                    Log.d(
                        REPORT_LOG_TAG,
                        "Queued practice report delivered: " +
                            item.submissionId
                    )

                } else {

                    /*
                     * Do not continue if we cannot durably remove
                     * a successfully sent item. That avoids sending
                     * later items while persistence is unhealthy.
                     */
                    break
                }
            }

        } finally {

            pendingPracticeRetryRunning
                .set(false)
        }

    }.start()
}


fun sendHomeworkReportToTeacher(
    context: Context? = null,
    queueOnFailure: Boolean = false,
    studentName: String,
    lessonName: String,
    homeworkType: String,
    scoreText: String,
    report: String,
    onFinished: (Boolean) -> Unit
) {

    val submissionId =
        UUID.randomUUID()
            .toString()


    Thread {

        latestReportFailure = ""


        val success =
            try {

                postToReportEndpoint(
                    buildHomeworkReportPostData(
                        submissionId =
                            submissionId,
                        studentName =
                            studentName,
                        lessonName =
                            lessonName,
                        homeworkType =
                            homeworkType,
                        scoreText =
                            scoreText,
                        report =
                            report
                    )
                )

            } catch (error: Exception) {

                recordReportFailure(
                    "${error.javaClass.simpleName}: " +
                        "${error.message ?: "No error message"}",
                    error
                )

                false
            }


        if (success) {

            onFinished(true)
            return@Thread
        }


        /*
         * Only Practice reports opt into the offline outbox.
         *
         * Callback true means:
         *   - delivered now, OR
         *   - durably saved for automatic delivery later.
         */
        if (
            queueOnFailure &&
            context != null &&
            homeworkType.contains(
                "practice",
                ignoreCase = true
            )
        ) {

            val queued =
                queuePendingPracticeReport(
                    context.applicationContext,
                    PendingPracticeReport(
                        submissionId =
                            submissionId,
                        studentName =
                            studentName,
                        lessonName =
                            lessonName,
                        homeworkType =
                            homeworkType,
                        scoreText =
                            scoreText,
                        report =
                            report,
                        createdAtMillis =
                            System.currentTimeMillis()
                    )
                )


            if (queued) {

                onFinished(true)
                return@Thread
            }
        }


        onFinished(false)

    }.start()
}

fun sendBugReportToTeacher(
    studentName: String,
    lessonName: String,
    currentScreen: String,
    bugText: String,
    onFinished: (Boolean) -> Unit
) {
    Thread {
        latestReportFailure = ""

        val success = try {
            val postData =
                "studentName=" + encodeForPost(studentName) +
                    "&lessonName=" + encodeForPost(lessonName) +
                    "&homeworkType=" + encodeForPost("Bug report") +
                    "&reportType=" + encodeForPost("Bug report") +
                    "&currentScreen=" + encodeForPost(currentScreen) +
                    "&bugText=" + encodeForPost(bugText) +
                    "&scoreText=" + encodeForPost("0 / 0") +
                    "&report=" + encodeForPost(bugText)

            postToReportEndpoint(postData)
        } catch (error: Exception) {
            recordReportFailure(
                "${error.javaClass.simpleName}: ${error.message ?: "No error message"}",
                error
            )
            false
        }

        onFinished(success)
    }.start()
}

private fun postToReportEndpoint(postData: String): Boolean {
    val connection = (URL(HOMEWORK_REPORT_URL).openConnection() as HttpURLConnection).apply {
        requestMethod = "POST"
        connectTimeout = REPORT_CONNECT_TIMEOUT_MS
        readTimeout = REPORT_READ_TIMEOUT_MS
        doOutput = true
        instanceFollowRedirects = false
        useCaches = false
        setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8")
        setRequestProperty("Accept", "application/json, text/plain, */*")
        setRequestProperty("User-Agent", "MyEnglish-Android")
        setRequestProperty("Connection", "close")
    }

    OutputStreamWriter(connection.outputStream, Charsets.UTF_8).use { writer ->
        writer.write(postData)
        writer.flush()
    }

    val responseCode = connection.responseCode
    val redirectLocation = connection.getHeaderField("Location")

    if (responseCode in 300..399 && !redirectLocation.isNullOrBlank()) {
        Log.d(REPORT_LOG_TAG, "POST response $responseCode; following redirect")
        connection.disconnect()
        return readRedirectedReportResponse(
            initialUrl = URL(HOMEWORK_REPORT_URL),
            redirectLocation = redirectLocation
        )
    }

    val responseBody = readResponseBody(connection, responseCode)
    connection.disconnect()
    return evaluateReportResponse(responseCode, responseBody, "POST")
}

private fun readRedirectedReportResponse(
    initialUrl: URL,
    redirectLocation: String
): Boolean {
    var currentUrl = URL(initialUrl, redirectLocation)

    repeat(MAX_REPORT_REDIRECTS) { redirectIndex ->
        val connection = (currentUrl.openConnection() as HttpURLConnection).apply {
            requestMethod = "GET"
            connectTimeout = REPORT_CONNECT_TIMEOUT_MS
            readTimeout = REPORT_READ_TIMEOUT_MS
            instanceFollowRedirects = false
            useCaches = false
            setRequestProperty("Accept", "application/json, text/plain, */*")
            setRequestProperty("User-Agent", "MyEnglish-Android")
            setRequestProperty("Connection", "close")
        }

        val responseCode = connection.responseCode
        val nextLocation = connection.getHeaderField("Location")

        if (responseCode in 300..399 && !nextLocation.isNullOrBlank()) {
            Log.d(REPORT_LOG_TAG, "Redirect ${redirectIndex + 1}: HTTP $responseCode")
            currentUrl = URL(currentUrl, nextLocation)
            connection.disconnect()
        } else {
            val responseBody = readResponseBody(connection, responseCode)
            connection.disconnect()
            return evaluateReportResponse(
                responseCode = responseCode,
                responseBody = responseBody,
                stage = "redirect ${redirectIndex + 1}"
            )
        }
    }

    recordReportFailure("Too many Apps Script redirects")
    return false
}

private fun evaluateReportResponse(
    responseCode: Int,
    responseBody: String,
    stage: String
): Boolean {
    val compactBody = responseBody
        .replace(Regex("\\s+"), " ")
        .trim()
        .take(1000)

    Log.d(REPORT_LOG_TAG, "$stage HTTP $responseCode: $compactBody")

    if (responseCode !in 200..299) {
        recordReportFailure("$stage returned HTTP $responseCode: $compactBody")
        return false
    }

    if (responseSaysSuccess(responseBody)) return true

    val serverMessage = Regex(
        "\\\"message\\\"\\s*:\\s*\\\"([^\\\"]*)\\\"",
        RegexOption.IGNORE_CASE
    ).find(responseBody)?.groupValues?.getOrNull(1)

    recordReportFailure(
        serverMessage?.let { "Apps Script error: $it" }
            ?: "$stage returned an unexpected response: $compactBody"
    )
    return false
}

private fun readResponseBody(
    connection: HttpURLConnection,
    responseCode: Int
): String {
    val stream = if (responseCode in 200..399) {
        connection.inputStream
    } else {
        connection.errorStream
    }

    return stream?.bufferedReader(Charsets.UTF_8)?.use { it.readText() }.orEmpty()
}

private fun responseSaysSuccess(responseBody: String): Boolean {
    return Regex("\\\"status\\\"\\s*:\\s*\\\"success\\\"", RegexOption.IGNORE_CASE)
        .containsMatchIn(responseBody)
}

private fun recordReportFailure(message: String, error: Throwable? = null) {
    latestReportFailure = message
    if (error == null) {
        Log.e(REPORT_LOG_TAG, message)
    } else {
        Log.e(REPORT_LOG_TAG, message, error)
    }
}

private fun encodeForPost(value: String): String {
    return URLEncoder.encode(value, "UTF-8")
}
