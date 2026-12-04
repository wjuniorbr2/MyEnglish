package com.example.myenglish

import android.content.Context
import android.util.Log
import android.os.Handler
import android.os.Looper
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder
import java.util.UUID
import kotlin.concurrent.thread

@Volatile
private var latestReportFailure = ""

fun latestReportFailureDetail(): String = latestReportFailure

// The callback confirms local persistence. The worker handles remote acknowledgment.
fun saveActivityCompletion(
    context: Context,
    studentName: String,
    lessonName: String,
    studentIdentity: String,
    homeworkType: String,
    scoreText: String,
    report: String,
    onSaved: (Boolean) -> Unit
) {
    val app = context.applicationContext
    val completion = ActivityCompletion(
        UUID.randomUUID().toString(), studentName, lessonName, homeworkType,
        scoreText, report, System.currentTimeMillis(), studentIdentity
    )
    thread {
        val saved = runCatching { ActivityHistory(app).use { it.save(completion) } }
            .onFailure { Log.e("MyEnglishReport", "Could not save activity locally", it) }
            .isSuccess
        Handler(Looper.getMainLooper()).post { onSaved(saved) }
        if (saved) ActivitySyncWorker.schedule(app)
    }
}

internal fun sendActivityCompletion(completion: ActivityCompletion): Boolean =
    postToReportEndpoint(
        formData(
            "studentName" to completion.studentName,
            "lessonName" to completion.lessonName,
            "homeworkType" to completion.type,
            "scoreText" to completion.score,
            "report" to completion.report,
            "submissionId" to completion.id,
            "completedAtMillis" to completion.completedAt.toString()
        ),
        completion.id
    )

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

            postToReportEndpoint(postData, null)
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

private fun formData(vararg fields: Pair<String, String>): String =
    fields.joinToString("&") { (name, value) -> "$name=${encodeForPost(value)}" }

private fun encodeForPost(value: String): String = URLEncoder.encode(value, "UTF-8")

private fun postToReportEndpoint(postData: String, submissionId: String?): Boolean {
    val endpoint = BuildConfig.REPORT_URL
    if (endpoint.isBlank()) {
        recordReportFailure("Reporting URL is unconfigured")
        return false
    }

    return try {
        var url = URL(endpoint)
        var method = "POST"
        repeat(5) {
            require(url.protocol == "https" &&
                (url.host == "script.google.com" || url.host == "script.googleusercontent.com"))
            val connection = (url.openConnection() as HttpURLConnection).apply {
                requestMethod = method
                connectTimeout = 15_000
                readTimeout = 60_000
                instanceFollowRedirects = false
                setRequestProperty("Accept", "application/json")
            }
            try {
                if (method == "POST") {
                    connection.doOutput = true
                    connection.setRequestProperty(
                        "Content-Type", "application/x-www-form-urlencoded; charset=UTF-8"
                    )
                    connection.outputStream.use { it.write(postData.toByteArray(Charsets.UTF_8)) }
                }

                val code = connection.responseCode
                val location = connection.getHeaderField("Location")
                if (code in listOf(301, 302, 303) && !location.isNullOrBlank()) {
                    url = URL(url, location)
                    method = "GET"
                } else {
                    if (code !in 200..299) {
                        recordReportFailure("Reporting endpoint returned HTTP $code")
                        return false
                    }
                    val body = connection.inputStream.bufferedReader(Charsets.UTF_8).use { it.readText() }
                    val accepted = acceptsReportResponse(body, submissionId)
                    if (!accepted) recordReportFailure("Server did not acknowledge the report")
                    return accepted
                }
            } finally {
                connection.disconnect()
            }
        }
        recordReportFailure("Too many reporting endpoint redirects")
        false
    } catch (error: Exception) {
        recordReportFailure("Report request failed (${error.javaClass.simpleName})")
        false
    }
}

internal fun acceptsReportResponse(body: String, submissionId: String?): Boolean = runCatching {
    val response = JSONObject(body)
    response.optString("status") == "success" &&
        (submissionId == null || response.optString("submissionId") == submissionId)
}.getOrDefault(false)

private fun recordReportFailure(message: String, error: Throwable? = null) {
    latestReportFailure = message
    Log.w("MyEnglishReport", message, error)
}
