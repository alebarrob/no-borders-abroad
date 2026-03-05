package barrera.alejandro.nobordersabroad.feature.scholarships.day

sealed interface ScholarshipsByDeadlineDayEvent {
    data class ScholarshipSelected(
        val id: String,
        val title: String
    ) : ScholarshipsByDeadlineDayEvent
    data object Retry : ScholarshipsByDeadlineDayEvent
}

sealed interface ScholarshipsByDeadlineDayUiEvent {
    data class NavigateToScholarshipDetailsScreen(
        val id: String,
        val title: String
    ) : ScholarshipsByDeadlineDayUiEvent
}