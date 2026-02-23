package barrera.alejandro.nobordersabroad.feature.scholarships.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
data object ScholarshipCalendar : NavKey

@Serializable
data class ScholarshipsByDay(val dateIso: String) : NavKey

@Serializable
data class ScholarshipDetails(
    val scholarshipId: String,
    val scholarshipTitle: String
) : NavKey