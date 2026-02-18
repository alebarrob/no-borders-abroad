package barrera.alejandro.nobordersabroad.feature.scholarships.navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey

fun EntryProviderScope<NavKey>.scholarshipsEntryBuilder() {
    entry<ScholarshipCalendar> {
        // ScholarshipCalendarScreen()
    }

    entry<ScholarshipsByDay> { key ->
        // ScholarshipsByDayScreen(dateIso = key.dateIso)
    }

    entry<ScholarshipDetails> { key ->
        // ScholarshipDetailsScreen(id = key.id)
    }
}