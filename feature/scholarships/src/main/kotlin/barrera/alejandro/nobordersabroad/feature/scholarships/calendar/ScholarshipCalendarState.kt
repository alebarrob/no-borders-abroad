package barrera.alejandro.nobordersabroad.feature.scholarships.calendar

import java.time.LocalDate
import java.time.YearMonth

sealed interface ScholarshipCalendarState {
    data object Loading : ScholarshipCalendarState

    data class Success(
        val yearMonth: YearMonth,
        val scholarshipDeadlines: Set<LocalDate>
    ) : ScholarshipCalendarState

    data object Failure : ScholarshipCalendarState
}