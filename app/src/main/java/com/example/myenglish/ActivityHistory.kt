package com.example.myenglish

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import org.json.JSONArray
import com.example.myenglish.utils.displayStudentName
import java.util.Locale

internal data class ActivityCompletion(
    val id: String,
    val studentName: String,
    val lessonName: String,
    val type: String,
    val score: String,
    val report: String,
    val completedAt: Long,
    val studentIdentity: String = studentName
)

internal class ActivityHistory(
    private val context: Context,
    databaseName: String = "activity_history.db"
) : SQLiteOpenHelper(context, databaseName, null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("""
            CREATE TABLE completion (
                id TEXT PRIMARY KEY NOT NULL,
                student TEXT NOT NULL,
                student_key TEXT NOT NULL,
                lesson TEXT NOT NULL,
                type TEXT NOT NULL,
                score TEXT NOT NULL,
                report TEXT NOT NULL,
                completed_at INTEGER NOT NULL,
                synced INTEGER NOT NULL DEFAULT 0,
                last_attempt INTEGER NOT NULL DEFAULT 0
            )
        """.trimIndent())
        db.execSQL("CREATE INDEX sync_queue ON completion(synced, last_attempt)")
        db.execSQL("CREATE INDEX activity_count ON completion(student_key, lesson, type)")
        db.execSQL("CREATE TABLE migration (name TEXT PRIMARY KEY NOT NULL)")
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        error("Missing activity history migration from $oldVersion to $newVersion")
    }

    fun save(activity: ActivityCompletion) {
        writableDatabase.insertOrThrow("completion", null, values(activity))
    }

    fun importLegacyQueue() {
        val prefs = context.getSharedPreferences("my_english_pending_reports", Context.MODE_PRIVATE)
        val db = writableDatabase
        db.beginTransaction()
        try {
            val imported = db.rawQuery("SELECT 1 FROM migration WHERE name = 'legacy_queue'", null)
                .use { it.moveToFirst() }
            if (!imported) {
                val queue = JSONArray(prefs.getString("pending_practice_reports", "[]") ?: "[]")
                val currentStudent = context.getSharedPreferences("my_english_prefs", Context.MODE_PRIVATE)
                    .getString("student_name", "").orEmpty()
                for (index in 0 until queue.length()) {
                    val item = queue.getJSONObject(index)
                    val student = item.getString("studentName")
                    val identity = currentStudent.takeIf {
                        it.isNotBlank() && studentKey(displayStudentName(it)) == studentKey(student)
                    } ?: student
                    val activity = ActivityCompletion(
                        item.getString("submissionId"), student,
                        item.getString("lessonName"), item.getString("homeworkType"),
                        item.getString("scoreText"), item.getString("report"),
                        item.getLong("createdAtMillis"), studentIdentity = identity
                    )
                    require(activity.id.isNotBlank() && activity.completedAt > 0)
                    db.insertWithOnConflict("completion", null, values(activity), SQLiteDatabase.CONFLICT_IGNORE)
                }
                db.execSQL("INSERT INTO migration VALUES ('legacy_queue')")
            }
            db.setTransactionSuccessful()
        } finally {
            db.endTransaction()
        }
    }

    fun counts(student: String, lesson: String): Map<String, Int> =
        readableDatabase.rawQuery(
            "SELECT type, COUNT(*) FROM completion WHERE student_key = ? AND lesson = ? GROUP BY type",
            arrayOf(studentKey(student), lesson)
        ).use { cursor ->
            buildMap {
                while (cursor.moveToNext()) put(cursor.getString(0), cursor.getInt(1))
            }
        }

    fun pending(limit: Int): List<ActivityCompletion> =
        readableDatabase.rawQuery(
            """SELECT id, student, lesson, type, score, report, completed_at, student_key
                FROM completion WHERE synced = 0 ORDER BY last_attempt, completed_at, id LIMIT ?""",
            arrayOf(limit.toString())
        ).use { cursor ->
            buildList {
                while (cursor.moveToNext()) {
                    add(ActivityCompletion(
                        cursor.getString(0), cursor.getString(1), cursor.getString(2),
                        cursor.getString(3), cursor.getString(4), cursor.getString(5),
                        cursor.getLong(6), cursor.getString(7)
                    ))
                }
            }
        }

    fun attempted(id: String, acknowledged: Boolean) {
        writableDatabase.execSQL(
            "UPDATE completion SET synced = MAX(synced, ?), last_attempt = ? WHERE id = ?",
            arrayOf(if (acknowledged) 1 else 0, System.currentTimeMillis(), id)
        )
    }

    private fun values(activity: ActivityCompletion) = ContentValues().apply {
        put("id", activity.id)
        put("student", activity.studentName)
        put("student_key", studentKey(activity.studentIdentity))
        put("lesson", activity.lessonName)
        put("type", activity.type)
        put("score", activity.score)
        put("report", activity.report)
        put("completed_at", activity.completedAt)
    }

    private fun studentKey(student: String): String = student.trim().replace(Regex("\\s+"), " ").lowercase(Locale.ROOT)
}
