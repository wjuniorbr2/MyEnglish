package com.example.myenglish

import android.content.Context
import android.util.Log
import androidx.work.BackoffPolicy
import androidx.work.Constraints
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.ExistingWorkPolicy
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.Worker
import androidx.work.WorkerParameters
import java.util.concurrent.TimeUnit

class ActivitySyncWorker(context: Context, params: WorkerParameters) : Worker(context, params) {
    override fun doWork(): Result {
        if (BuildConfig.REPORT_URL.isBlank()) return Result.success()

        return synchronized(syncLock) {
            try {
                ActivityHistory(applicationContext).use { history ->
                    // The legacy preferences remain available even if import fails.
                    runCatching { history.importLegacyQueue() }
                        .onFailure { Log.e("MyEnglishReport", "Legacy activity import failed", it) }
                    val drained = syncActivityBatch(history, ::sendActivityCompletion) { isStopped }
                    if (drained) Result.success() else Result.retry()
                }
            } catch (error: Exception) {
                Log.e("MyEnglishReport", "Could not sync local activity history", error)
                Result.retry()
            }
        }
    }

    companion object {
        private val syncLock = Any()
        private val online = Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build()

        internal fun schedule(context: Context) {
            val manager = WorkManager.getInstance(context)
            manager.enqueueUniqueWork(
                "activity-sync", ExistingWorkPolicy.KEEP,
                OneTimeWorkRequestBuilder<ActivitySyncWorker>()
                    .setConstraints(online)
                    .setBackoffCriteria(BackoffPolicy.EXPONENTIAL, 30, TimeUnit.SECONDS)
                    .build()
            )
            // Covers a process exit between saving and scheduling, or a save while the worker exits.
            manager.enqueueUniquePeriodicWork(
                "activity-sync-periodic", ExistingPeriodicWorkPolicy.KEEP,
                PeriodicWorkRequestBuilder<ActivitySyncWorker>(15, TimeUnit.MINUTES)
                    .setConstraints(online)
                    .build()
            )
        }
    }
}


internal fun syncActivityBatch(
    history: ActivityHistory,
    send: (ActivityCompletion) -> Boolean,
    stopped: () -> Boolean = { false }
): Boolean {
    for (completion in history.pending(4)) {
        if (stopped()) break
        history.attempted(completion.id, send(completion))
    }
    return history.pending(1).isEmpty()
}
