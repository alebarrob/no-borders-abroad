package barrera.alejandro.nobordersabroad.feature.scholarships.calendar

import barrera.alejandro.nobordersabroad.feature.scholarships.model.ScholarshipUi
import java.time.YearMonth

sealed interface ScholarshipCalendarState {
    data object Loading : ScholarshipCalendarState

    data class Success(
        val yearMonth: YearMonth,
        val scholarships: List<ScholarshipUi>
    ) : ScholarshipCalendarState

    data object Failure : ScholarshipCalendarState
}