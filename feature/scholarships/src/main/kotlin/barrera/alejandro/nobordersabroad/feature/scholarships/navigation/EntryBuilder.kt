package barrera.alejandro.nobordersabroad.feature.scholarships.navigation

import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import barrera.alejandro.nobordersabroad.feature.scholarships.by_deadline_day.ScholarshipsByDeadlineDayScreen
import barrera.alejandro.nobordersabroad.feature.scholarships.by_deadline_day.ScholarshipsByDeadlineDayViewModel
import barrera.alejandro.nobordersabroad.feature.scholarships.calendar.ScholarshipCalendarScreen

fun EntryProviderScope<NavKey>.scholarshipsEntryBuilder(
    onNavigateToScholarshipsByDayScreen: (String) -> Unit,
    onNavigateToScholarshipDetailsScreen: (Int) -> Unit
) {
    entry<ScholarshipCalendar> {
        ScholarshipCalendarScreen(
            onNavigateToScholarshipsByDayScreen = onNavigateToScholarshipsByDayScreen
        )
    }

    entry<ScholarshipsByDay> { key ->
        val viewModel = hiltViewModel<ScholarshipsByDeadlineDayViewModel, ScholarshipsByDeadlineDayViewModel.Factory> { factory ->
            factory.create(key.dateIso)
        }

        ScholarshipsByDeadlineDayScreen(
            viewModel = viewModel,
            onNavigateToScholarshipDetailsScreen = onNavigateToScholarshipDetailsScreen
        )
    }

    entry<ScholarshipDetails> { key ->
        // ScholarshipDetailsScreen(id = key.id)
    }
}