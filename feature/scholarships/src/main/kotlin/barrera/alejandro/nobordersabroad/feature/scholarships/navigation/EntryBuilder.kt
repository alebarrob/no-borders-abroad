package barrera.alejandro.nobordersabroad.feature.scholarships.navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import barrera.alejandro.nobordersabroad.feature.scholarships.calendar.ScholarshipCalendarScreen

fun EntryProviderScope<NavKey>.scholarshipsEntryBuilder(
    onNavigateToScholarshipsByDayScreen: (String) -> Unit
) {
    entry<ScholarshipCalendar> {
        ScholarshipCalendarScreen(
            onNavigateToScholarshipsByDayScreen = onNavigateToScholarshipsByDayScreen
        )
    }

    entry<ScholarshipsByDay> { key ->
        // ScholarshipsByDayScreen(dateIso = key.dateIso)
    }

    entry<ScholarshipDetails> { key ->
        // ScholarshipDetailsScreen(id = key.id)
    }
}