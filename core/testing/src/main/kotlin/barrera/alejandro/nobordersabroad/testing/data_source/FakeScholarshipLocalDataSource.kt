package barrera.alejandro.nobordersabroad.testing.data_source

import barrera.alejandro.nobordersabroad.data.local.data_source.ScholarshipLocalDataSource
import barrera.alejandro.nobordersabroad.data.local.entity.ScholarshipEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import java.time.LocalDate

class FakeScholarshipLocalDataSource : ScholarshipLocalDataSource {
    var upsertCalls: Int = 0
    var lastUpserted: List<ScholarshipEntity> = emptyList()
    var upsertError: Throwable? = null

    override fun getScholarshipsByDeadlineBetween(
        start: LocalDate,
        end: LocalDate
    ): Flow<List<ScholarshipEntity>> = flowOf(emptyList())

    override fun getScholarshipById(id: String): Flow<ScholarshipEntity?> = flowOf(null)

    override suspend fun upsertScholarships(scholarships: List<ScholarshipEntity>) {
        upsertError?.let { error -> throw error }

        upsertCalls++
        lastUpserted = scholarships
    }
}