package barrera.alejandro.nobordersabroad.data.local.data_source

import barrera.alejandro.nobordersabroad.data.local.dao.ScholarshipDao
import barrera.alejandro.nobordersabroad.data.local.entity.ScholarshipEntity
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

class RoomScholarshipLocalDataSource(
    private val dao: ScholarshipDao
) : ScholarshipLocalDataSource {
    override fun getScholarshipsByDeadlineBetween(start: LocalDate, end: LocalDate): Flow<List<ScholarshipEntity>> =
        dao.getScholarshipsByDeadlineBetween(start.toEpochDay(), end.toEpochDay())

    override fun getScholarshipById(id: String): Flow<ScholarshipEntity?> = dao.getScholarshipById(id)

    override suspend fun upsertScholarships(scholarships: List<ScholarshipEntity>) =
        dao.upsertScholarships(scholarships)
}