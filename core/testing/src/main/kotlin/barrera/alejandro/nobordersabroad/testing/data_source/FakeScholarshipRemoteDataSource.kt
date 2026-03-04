package barrera.alejandro.nobordersabroad.testing.data_source

import barrera.alejandro.nobordersabroad.data.remote.data_source.ScholarshipRemoteDataSource
import barrera.alejandro.nobordersabroad.data.remote.dto.ScholarshipDto

class FakeScholarshipRemoteDataSource : ScholarshipRemoteDataSource {
    var lastSyncMsReceived: Long? = null

    var nextResult: List<ScholarshipDto> = emptyList()
    var nextError: Throwable? = null

    override suspend fun fetchUpdatedScholarshipsSince(lastSyncMs: Long): List<ScholarshipDto> {
        lastSyncMsReceived = lastSyncMs
        nextError?.let { error -> throw error }

        return nextResult
    }
}