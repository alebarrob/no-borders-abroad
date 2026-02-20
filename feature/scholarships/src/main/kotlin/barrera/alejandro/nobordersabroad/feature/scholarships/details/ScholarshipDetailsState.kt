package barrera.alejandro.nobordersabroad.feature.scholarships.details

import barrera.alejandro.nobordersabroad.feature.scholarships.model.ScholarshipUi

sealed interface ScholarshipDetailsState {
    data object Loading : ScholarshipDetailsState
    data class Success(val scholarship: ScholarshipUi) : ScholarshipDetailsState
    data object Failure : ScholarshipDetailsState
}