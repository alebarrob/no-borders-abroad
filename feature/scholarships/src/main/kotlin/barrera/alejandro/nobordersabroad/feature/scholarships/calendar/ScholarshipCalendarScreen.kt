package barrera.alejandro.nobordersabroad.feature.scholarships.calendar

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import barrera.alejandro.nobordersabroad.feature.scholarships.R
import barrera.alejandro.nobordersabroad.feature.scholarships.components.Calendar
import barrera.alejandro.nobordersabroad.feature.scholarships.components.FailureScreen
import barrera.alejandro.nobordersabroad.feature.scholarships.components.LoadingScreen
import barrera.alejandro.nobordersabroad.feature.scholarships.model.ScholarshipUi
import barrera.alejandro.nobordersabroad.ui.theme.NoBordersAbroadTheme
import java.time.LocalDate
import java.time.YearMonth

@Composable
fun ScholarshipCalendarScreen(
    viewModel: ScholarshipCalendarViewModel = hiltViewModel(),
    onNavigateToScholarshipsByDayScreen: (String) -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.uiEvent.collect { event ->
            when (event) {
                is ScholarshipCalendarUiEvent.NavigateToScholarshipsByDayScreen -> {
                    onNavigateToScholarshipsByDayScreen(event.dateIso)
                }
            }
        }
    }

    ScholarshipCalendarScreen(
        state = state,
        onEvent = viewModel::onEvent
    )
}

@Composable
fun ScholarshipCalendarScreen(
    state: ScholarshipCalendarState,
    onEvent: (ScholarshipCalendarEvent) -> Unit
) {
    when (state) {
        ScholarshipCalendarState.Loading -> LoadingScreen()

        ScholarshipCalendarState.Failure -> {
            FailureScreen(
                onRetry = { onEvent(ScholarshipCalendarEvent.Retry) }
            )
        }

        is ScholarshipCalendarState.Success -> {
            val daysWithScholarships = state.scholarships
                .asSequence()
                .map { scholarship -> scholarship.deadline }
                .toSet()

            Calendar(
                yearMonth = state.yearMonth,
                markedDays = daysWithScholarships,
                onPreviousMonthClicked = { onEvent(ScholarshipCalendarEvent.PreviousMonthClicked) },
                onNextMonthClicked = { onEvent(ScholarshipCalendarEvent.NextMonthClicked) },
                onDaySelected = { date -> onEvent(ScholarshipCalendarEvent.DaySelected(date)) },
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CalendarScreenPreview() {
    NoBordersAbroadTheme {
        ScholarshipCalendarScreen(
            state = ScholarshipCalendarState.Success(
                yearMonth = YearMonth.of(2026, 7),
                scholarships = listOf(
                    ScholarshipUi(
                        id = 1,
                        title = "Fulbright",
                        description = "Study in the US",
                        deadline = LocalDate.of(2027, 7, 20),
                        country = "United States",
                        flagRes = R.drawable.flag_us_ic
                    ),
                    ScholarshipUi(
                        id = 2,
                        title = "DAAD EPOS Scholarship",
                        description = "Postgraduate courses in Germany for professionals from developing countries.",
                        deadline = LocalDate.of(2027, 1, 15),
                        country = "Germany",
                        flagRes = R.drawable.flag_de_ic
                    )
                )
            ),
            onEvent = {}
        )
    }
}