package barrera.alejandro.nobordersabroad.feature.scholarships.navigation

import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import barrera.alejandro.nobordersabroad.feature.scholarships.by_deadline_day.ScholarshipsByDeadlineDayScreen
import barrera.alejandro.nobordersabroad.feature.scholarships.by_deadline_day.ScholarshipsByDeadlineDayViewModel
import barrera.alejandro.nobordersabroad.feature.scholarships.calendar.ScholarshipCalendarScreen
import barrera.alejandro.nobordersabroad.feature.scholarships.details.ScholarshipDetailsScreen
import barrera.alejandro.nobordersabroad.feature.scholarships.details.ScholarshipDetailsViewModel

fun EntryProviderScope<NavKey>.scholarshipsEntryBuilder(
    onNavigateToScholarshipsByDayScreen: (String) -> Unit,
    onNavigateToScholarshipDetailsScreen: (String, String) -> Unit
) {
    entry<ScholarshipCalendar> {
        ScholarshipCalendarScreen(
            onNavigateToScholarshipsByDayScreen = onNavigateToScholarshipsByDayScreen
        )
    }

    entry<ScholarshipsByDay>(
        metadata = ListDetailSceneStrategy.listPane()
    ) { key ->
        val viewModel = hiltViewModel<ScholarshipsByDeadlineDayViewModel, ScholarshipsByDeadlineDayViewModel.Factory> { factory ->
            factory.create(key.dateIso)
        }

        ScholarshipsByDeadlineDayScreen(
            viewModel = viewModel,
            onNavigateToScholarshipDetailsScreen = onNavigateToScholarshipDetailsScreen
        )
    }

    entry<ScholarshipDetails>(
        metadata = ListDetailSceneStrategy.detailPane()
    ) { key ->
        val viewModel = hiltViewModel<ScholarshipDetailsViewModel, ScholarshipDetailsViewModel.Factory> { factory ->
            factory.create(key.scholarshipId)
        }

        ScholarshipDetailsScreen(viewModel = viewModel)
    }
}