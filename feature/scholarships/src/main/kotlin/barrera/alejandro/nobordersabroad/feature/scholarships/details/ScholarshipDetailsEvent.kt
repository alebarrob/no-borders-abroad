package barrera.alejandro.nobordersabroad.feature.scholarships.details

sealed interface ScholarshipDetailsEvent {
    data class ViewApplicationClicked(val url: String) : ScholarshipDetailsEvent
    data object Retry : ScholarshipDetailsEvent
}

sealed interface ScholarshipDetailsUiEvent {
    data class OpenUrl(val url: String) : ScholarshipDetailsUiEvent
}