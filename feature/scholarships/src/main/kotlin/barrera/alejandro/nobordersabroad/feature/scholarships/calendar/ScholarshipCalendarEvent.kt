package barrera.alejandro.nobordersabroad.feature.scholarships.calendar

import java.time.LocalDate

sealed interface ScholarshipCalendarEvent {
    data class DaySelected(val date: LocalDate) : ScholarshipCalendarEvent
    data object NextMonthClicked : ScholarshipCalendarEvent
    data object PreviousMonthClicked : ScholarshipCalendarEvent
    data object Retry : ScholarshipCalendarEvent
}

sealed interface ScholarshipCalendarUiEvent {
    data class NavigateToScholarshipsByDayScreen(val dateIso: String) : ScholarshipCalendarUiEvent
}