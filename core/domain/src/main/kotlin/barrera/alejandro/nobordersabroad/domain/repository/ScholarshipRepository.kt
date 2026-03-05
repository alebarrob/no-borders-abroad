package barrera.alejandro.nobordersabroad.domain.repository

import barrera.alejandro.nobordersabroad.domain.model.Scholarship
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

interface ScholarshipRepository {
    fun getScholarshipsByDeadlineBetween(
        start: LocalDate,
        end: LocalDate,
    ): Flow<List<Scholarship>>

    fun getScholarshipById(id: String): Flow<Scholarship?>

    suspend fun syncScholarships()
}
