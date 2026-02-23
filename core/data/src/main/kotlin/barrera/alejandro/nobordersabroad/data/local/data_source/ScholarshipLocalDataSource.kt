package barrera.alejandro.nobordersabroad.data.local.data_source

import barrera.alejandro.nobordersabroad.data.local.entity.ScholarshipEntity
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

interface ScholarshipLocalDataSource {
    fun observeBetween(start: LocalDate, end: LocalDate): Flow<List<ScholarshipEntity>>
    fun observeById(id: String): Flow<ScholarshipEntity?>
    suspend fun upsertScholarships(scholarships: List<ScholarshipEntity>)
}