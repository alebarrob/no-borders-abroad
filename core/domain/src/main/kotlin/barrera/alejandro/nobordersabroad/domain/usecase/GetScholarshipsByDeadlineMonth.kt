package barrera.alejandro.nobordersabroad.domain.usecase

import barrera.alejandro.nobordersabroad.domain.model.Scholarship
import barrera.alejandro.nobordersabroad.domain.repository.ScholarshipRepository
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

class GetScholarshipsByDeadlineMonth(
    private val repository: ScholarshipRepository,
) {
    operator fun invoke(
        year: Int,
        month: Int,
    ): Flow<List<Scholarship>> {
        val start = LocalDate.of(year, month, 1)
        val end = start.plusMonths(1).minusDays(1)

        return repository.getScholarshipsByDeadlineBetween(start, end)
    }
}
