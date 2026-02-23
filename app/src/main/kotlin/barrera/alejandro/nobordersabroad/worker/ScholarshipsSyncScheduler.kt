package barrera.alejandro.nobordersabroad.worker

import android.content.Context
import androidx.work.*
import dagger.hilt.android.qualifiers.ApplicationContext
import java.util.concurrent.TimeUnit
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ScholarshipsSyncScheduler @Inject constructor(
    @param:ApplicationContext private val context: Context
) {
    fun schedule() {
        val constraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED)
            .build()

        val oneTime = OneTimeWorkRequestBuilder<SyncScholarshipsWorker>()
            .setConstraints(constraints)
            .setBackoffCriteria(
                BackoffPolicy.EXPONENTIAL,
                SYNC_BACKOFF_MINUTES, TimeUnit.MINUTES
            )
            .build()

        WorkManager.getInstance(context).enqueueUniqueWork(
            WORK_SYNC_NOW,
            ExistingWorkPolicy.KEEP,
            oneTime
        )

        val wm = WorkManager.getInstance(context)

        wm.enqueueUniqueWork(WORK_SYNC_NOW, ExistingWorkPolicy.KEEP, oneTime)

        wm.getWorkInfosForUniqueWork(WORK_SYNC_NOW).get().forEach {
            android.util.Log.d("SYNC", "NOW work state=${it.state} id=${it.id} tags=${it.tags}")
        }

        val periodic = PeriodicWorkRequestBuilder<SyncScholarshipsWorker>(
            SYNC_REPEAT_HOURS, TimeUnit.HOURS
        )
            .setConstraints(constraints)
            .setBackoffCriteria(
                BackoffPolicy.EXPONENTIAL,
                SYNC_BACKOFF_MINUTES, TimeUnit.MINUTES
            )
            .setInitialDelay(SYNC_INITIAL_DELAY_HOURS, TimeUnit.HOURS)
            .build()

        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
            WORK_SYNC_DAILY,
            ExistingPeriodicWorkPolicy.KEEP,
            periodic
        )
    }

    private companion object {
        private const val WORK_SYNC_NOW = "sync_scholarships_now"
        private const val WORK_SYNC_DAILY = "sync_scholarships_daily"

        private const val SYNC_REPEAT_HOURS = 24L
        private const val SYNC_INITIAL_DELAY_HOURS = 24L
        private const val SYNC_BACKOFF_MINUTES = 30L
    }
}