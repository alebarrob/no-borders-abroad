package barrera.alejandro.nobordersabroad.worker

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import barrera.alejandro.nobordersabroad.domain.use_case.SyncScholarships
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import java.io.IOException
import kotlin.coroutines.cancellation.CancellationException

@HiltWorker
class SyncScholarshipsWorker @AssistedInject constructor(
    @Assisted appContext: Context,
    @Assisted params: WorkerParameters,
    private val syncScholarships: SyncScholarships
) : CoroutineWorker(appContext, params) {
    override suspend fun doWork(): Result {
        val maxAttempts = MAX_ATTEMPTS

        fun retryOrFail(): Result =
            if (runAttemptCount >= maxAttempts) Result.failure() else Result.retry()

        return try {
            syncScholarships()
            Result.success()
        } catch (e: CancellationException) {
            throw e
        } catch (_: IOException) {
            retryOrFail()
        } catch (_: SecurityException) {
            Result.failure()
        } catch (_: IllegalStateException) {
            Result.failure()
        } catch (_: IllegalArgumentException) {
            Result.failure()
        } catch (_: Exception) {
            retryOrFail()
        }
    }

    companion object {
        const val MAX_ATTEMPTS = 3
    }
}