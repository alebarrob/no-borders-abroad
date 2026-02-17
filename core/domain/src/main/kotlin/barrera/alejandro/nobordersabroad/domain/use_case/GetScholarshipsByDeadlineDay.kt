package barrera.alejandro.nobordersabroad.domain.use_case

import barrera.alejandro.nobordersabroad.domain.model.Scholarship
import barrera.alejandro.nobordersabroad.domain.repository.ScholarshipRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.datetime.LocalDate

class GetScholarshipsByDeadlineDay(
    private val repository: ScholarshipRepository
) {
    operator fun invoke(date: LocalDate): Flow<List<Scholarship>> =
        repository.getScholarshipsByDeadlineBetween(start = date, end = date)
}