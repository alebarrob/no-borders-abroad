package barrera.alejandro.nobordersabroad.feature.scholarships.day

import barrera.alejandro.nobordersabroad.feature.scholarships.model.ScholarshipItemUi

sealed interface ScholarshipsByDeadlineDayState {
    data object Loading : ScholarshipsByDeadlineDayState
    data class Success(val scholarships: List<ScholarshipItemUi>) : ScholarshipsByDeadlineDayState
    data object Failure : ScholarshipsByDeadlineDayState
}