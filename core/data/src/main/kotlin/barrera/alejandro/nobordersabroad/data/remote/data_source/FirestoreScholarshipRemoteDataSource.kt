package barrera.alejandro.nobordersabroad.data.remote.data_source

import barrera.alejandro.nobordersabroad.data.remote.dto.ScholarshipDto
import barrera.alejandro.nobordersabroad.data.remote.mapper.toScholarshipDto
import com.google.firebase.Timestamp
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class FirestoreScholarshipRemoteDataSource(
    private val firestore: FirebaseFirestore
) : ScholarshipRemoteDataSource {
    override suspend fun fetchUpdatedScholarshipsSince(lastSyncMs: Long): List<ScholarshipDto> {
        val collection = firestore.collection(SCHOLARSHIP_COLLECTION)
        val query = if (lastSyncMs <= 0L) {
            collection
        } else {
            val seconds = lastSyncMs / 1000
            val nanoseconds = ((lastSyncMs % 1000) * 1_000_000).toInt()

            collection.whereGreaterThan(UPDATED_AT_FIELD, Timestamp(seconds, nanoseconds))
        }
        val snapshot = query.get().await()

        return snapshot.documents.map { document ->
            document.toScholarshipDto()
        }
    }

    companion object {
        private const val SCHOLARSHIP_COLLECTION = "scholarships"
        private const val UPDATED_AT_FIELD = "updatedAt"
    }
}