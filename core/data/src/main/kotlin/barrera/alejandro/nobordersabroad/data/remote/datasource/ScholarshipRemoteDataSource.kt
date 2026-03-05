package barrera.alejandro.nobordersabroad.data.remote.datasource

import barrera.alejandro.nobordersabroad.data.remote.dto.ScholarshipDto

interface ScholarshipRemoteDataSource {
    suspend fun fetchUpdatedScholarshipsSince(lastSyncMs: Long): List<ScholarshipDto>
}