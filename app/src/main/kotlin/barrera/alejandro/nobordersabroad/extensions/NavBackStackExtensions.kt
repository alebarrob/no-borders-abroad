package barrera.alejandro.nobordersabroad.extensions

import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import barrera.alejandro.nobordersabroad.feature.scholarships.navigation.ScholarshipDetails

fun NavBackStack<NavKey>.replaceScholarshipDetails(detailsRoute: ScholarshipDetails) {
    removeIf { key -> key is ScholarshipDetails }
    add(detailsRoute)
}