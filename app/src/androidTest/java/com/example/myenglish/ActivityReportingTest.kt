package com.example.myenglish

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.json.JSONArray
import org.json.JSONObject
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith
import java.util.UUID

@RunWith(AndroidJUnit4::class)
class ActivityReportingTest {
    private val context = InstrumentationRegistry.getInstrumentation().targetContext

    @Test
    fun offlineSessionsPersistAndOnlyMatchingAcknowledgmentsDrainTheQueue() {
        val name = "reporting-test-${UUID.randomUUID()}.db"
        val time = 1_785_989_280_000L
        val reports = listOf(
            completion("Written practice", "Lesson 8", time),
            completion("Listening practice", "Lesson 8", time + 1),
            completion("Spoken practice", "Lesson 5", time + 2),
            completion("Listening homework", "Lesson 8", time + 3),
            completion("Written practice", "Lesson 8", time + 4, "QA Alex Secondary"),
            completion("Written homework", "Lesson 4", time + 5),
            completion("Spoken homework", "Lesson 5", time + 6)
        )

        try {
            ActivityHistory(context, name).use { offline ->
                reports.forEach(offline::save)
            }
            ActivityHistory(context, name).use { restarted ->
                assertEquals(reports.map { it.id }, restarted.pending(20).map { it.id })
                val qa = restarted.counts("QA Alex Primary", "Lesson 8")
                assertEquals(mapOf("Written practice" to 1, "Listening practice" to 1,
                    "Listening homework" to 1), qa)
                assertEquals(mapOf("Written practice" to 1),
                    restarted.counts("QA Alex Secondary", "Lesson 8"))
                assertEquals(mapOf("Spoken practice" to 1, "Spoken homework" to 1),
                    restarted.counts("QA Alex Primary", "Lesson 5"))

                assertFalse(syncActivityBatch(restarted, { error("Offline worker sent a report") }) { true })
                assertFalse(syncActivityBatch(restarted, { item ->
                    acceptsReportResponse("""{"status":"error","submissionId":"${item.id}"}""", item.id)
                }))
                assertEquals(reports.size, restarted.pending(20).size)
            }
            ActivityHistory(context, name).use { restarted ->
                val received = mutableSetOf<String>()
                val acknowledge: (ActivityCompletion) -> Boolean = { item ->
                    assertEquals(reports.single { it.id == item.id }.completedAt, item.completedAt)
                    assertTrue(received.add(item.id))
                    acceptsReportResponse("""{"status":"success","submissionId":"${item.id}"}""", item.id)
                }
                assertFalse(syncActivityBatch(restarted, acknowledge))
                assertTrue(syncActivityBatch(restarted, acknowledge))
                assertEquals(reports.size, received.size)
                assertEquals(1, restarted.counts("QA Alex Primary", "Lesson 8")["Written practice"])
            }
        } finally {
            context.deleteDatabase(name)
        }
    }

    @Test
    fun legacyQueueImportsOnceAndKeepsTheOriginalIdsAndTimes() {
        val name = "reporting-migration-test-${UUID.randomUUID()}.db"
        val prefs = context.getSharedPreferences("my_english_pending_reports", 0)
        val key = "pending_practice_reports"
        val previous = prefs.getString(key, null)
        val original = listOf(
            completion("Written practice", "Lesson 5", 1_785_989_280_000L),
            completion("Written homework", "Lesson 8", 1_786_000_000_000L)
        )
        val queue = JSONArray()
        original.forEach {
            queue.put(JSONObject().apply {
                put("submissionId", it.id)
                put("studentName", it.studentName)
                put("lessonName", it.lessonName)
                put("homeworkType", it.type)
                put("scoreText", it.score)
                put("report", it.report)
                put("createdAtMillis", it.completedAt)
            })
        }
        try {
            assertTrue(prefs.edit().putString(key, queue.toString()).commit())
            ActivityHistory(context, name).use { history ->
                history.importLegacyQueue()
                assertEquals(original.map { it.id to it.completedAt },
                    history.pending(10).map { it.id to it.completedAt })
                assertTrue(syncActivityBatch(history, { true }))
            }
            ActivityHistory(context, name).use { history ->
                history.importLegacyQueue()
                assertTrue(history.pending(10).isEmpty())
                assertEquals(1, history.counts("QA A.", "Lesson 8")["Written homework"])
                assertEquals(queue.toString(), prefs.getString(key, null))
            }
        } finally {
            prefs.edit().putString(key, previous).commit()
            context.deleteDatabase(name)
        }
    }

    @Test
    fun rejectsHtmlMalformedJsonLegacySuccessAndMismatchedIds() {
        val id = UUID.randomUUID().toString()
        for (body in listOf(
            "<html>Not found</html>",
            """{"status":"success","submissionId":"$id"""",
            """{"status":"success"}""",
            """{"status":"success","submissionId":"different-id"}""",
            """{"nested":{"status":"success","submissionId":"$id"}}"""
        )) {
            assertFalse(acceptsReportResponse(body, id))
        }
        assertTrue(acceptsReportResponse("""{"status":"success","submissionId":"$id"}""", id))
    }

    private fun completion(
        type: String,
        lesson: String,
        at: Long,
        identity: String = "QA Alex Primary"
    ) = ActivityCompletion(UUID.randomUUID().toString(), "QA A.", lesson, type, "1 / 1",
        "QA fixture", at, identity)
}
