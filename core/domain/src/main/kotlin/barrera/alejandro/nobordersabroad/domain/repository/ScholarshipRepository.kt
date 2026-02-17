package barrera.alejandro.nobordersabroad.domain.repository

import barrera.alejandro.nobordersabroad.domain.model.Scholarship
import kotlinx.coroutines.flow.Flow
import kotlinx.datetime.LocalDate

interface ScholarshipRepository {
    fun getScholarshipsByDeadlineBetween(
        start: LocalDate,
        end: LocalDate
    ): Flow<List<Scholarship>>

    fun getScholarshipDetails(id: Long): Flow<Scholarship?>
}