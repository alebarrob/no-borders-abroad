package barrera.alejandro.nobordersabroad.feature.scholarships.calendar

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import barrera.alejandro.nobordersabroad.feature.scholarships.components.Calendar
import barrera.alejandro.nobordersabroad.feature.scholarships.components.FailureScreen
import barrera.alejandro.nobordersabroad.feature.scholarships.components.LoadingScreen
import barrera.alejandro.nobordersabroad.feature.scholarships.testing.ScholarshipTestTags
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
    Box(
        modifier = Modifier
            .fillMaxSize()
            .testTag(ScholarshipTestTags.CALENDAR_SCREEN)
    ) {
        when (state) {
            ScholarshipCalendarState.Loading -> LoadingScreen()

            ScholarshipCalendarState.Failure -> {
                FailureScreen(
                    onRetry = { onEvent(ScholarshipCalendarEvent.Retry) }
                )
            }

            is ScholarshipCalendarState.Success -> {
                Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                    Calendar(
                        yearMonth = state.yearMonth,
                        markedDays = state.scholarshipDeadlines,
                        onPreviousMonthClicked = { onEvent(ScholarshipCalendarEvent.PreviousMonthClicked) },
                        onNextMonthClicked = { onEvent(ScholarshipCalendarEvent.NextMonthClicked) },
                        onDaySelected = { date -> onEvent(ScholarshipCalendarEvent.DaySelected(date)) },
                    )
                }
            }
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
                scholarshipDeadlines = setOf(
                    LocalDate.of(2027, 4, 17),
                    LocalDate.of(2027, 7, 20),
                    LocalDate.of(2027, 9, 1)
                )
            ),
            onEvent = {}
        )
    }
}