package barrera.alejandro.nobordersabroad.feature.scholarships.by_deadline_day

sealed interface ScholarshipsByDeadlineDayEvent {
    data class ScholarshipSelected(
        val id: Int,
        val title: String
    ) : ScholarshipsByDeadlineDayEvent
    data object Retry : ScholarshipsByDeadlineDayEvent
}

sealed interface ScholarshipsByDeadlineDayUiEvent {
    data class NavigateToScholarshipDetailsScreen(
        val id: Int,
        val title: String
    ) : ScholarshipsByDeadlineDayUiEvent
}