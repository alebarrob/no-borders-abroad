package barrera.alejandro.nobordersabroad.feature.scholarships.details

import barrera.alejandro.nobordersabroad.feature.scholarships.model.ScholarshipDetailsUi

sealed interface ScholarshipDetailsState {
    data object Loading : ScholarshipDetailsState
    data class Success(val scholarship: ScholarshipDetailsUi) : ScholarshipDetailsState
    data object Failure : ScholarshipDetailsState
}