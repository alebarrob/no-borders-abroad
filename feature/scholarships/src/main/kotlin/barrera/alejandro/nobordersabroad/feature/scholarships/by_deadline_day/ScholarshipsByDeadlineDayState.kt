package barrera.alejandro.nobordersabroad.feature.scholarships.by_deadline_day

import barrera.alejandro.nobordersabroad.feature.scholarships.model.ScholarshipUi
import java.time.YearMonth

sealed interface ScholarshipsByDeadlineDayState {
    data object Loading : ScholarshipsByDeadlineDayState
    data class Success(val scholarships: List<ScholarshipUi>) : ScholarshipsByDeadlineDayState
    data object Failure : ScholarshipsByDeadlineDayState
}