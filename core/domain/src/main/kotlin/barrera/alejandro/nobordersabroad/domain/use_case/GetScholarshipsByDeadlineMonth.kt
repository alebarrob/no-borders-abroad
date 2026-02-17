package barrera.alejandro.nobordersabroad.domain.use_case

import barrera.alejandro.nobordersabroad.domain.model.Scholarship
import barrera.alejandro.nobordersabroad.domain.repository.ScholarshipRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.datetime.DateTimeUnit
import kotlinx.datetime.LocalDate
import kotlinx.datetime.minus
import kotlinx.datetime.plus

class GetScholarshipsByDeadlineMonth(
    private val repository: ScholarshipRepository
) {
    operator fun invoke(year: Int, month: Int): Flow<List<Scholarship>> {
        val start = LocalDate(year = year, monthNumber = month, dayOfMonth = 1)
        val end = start
            .plus(value = 1, unit = DateTimeUnit.MONTH)
            .minus(value = 1, unit = DateTimeUnit.DAY)

        return repository.getScholarshipsByDeadlineBetween(start = start, end = end)
    }
}