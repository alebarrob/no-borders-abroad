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
                        id = "fullbright_us_2027",
                        title = "Fulbright",
                        description = ScholarshipUi.LocalizedTextUi(
                            en = "Study in the US",
                            es = "Estudia en Estados Unidos",
                            ru = "Учёба в США"
                        ),
                        deadline = LocalDate.of(2027, 4, 17),
                        country = "United States",
                        flagRes = R.drawable.flag_us_ic,
                        url = "https://fulbrightprogram.org/"
                    ),
                    ScholarshipUi(
                        id = "capes_br_2027",
                        title = "CAPES",
                        description = ScholarshipUi.LocalizedTextUi(
                            en = "Scholarships in Brazil",
                            es = "Becas en Brasil",
                            ru = "Стипендии в Бразилии"
                        ),
                        deadline = LocalDate.of(2027, 7, 20),
                        country = "Brazil",
                        flagRes = R.drawable.flag_br_ic,
                        url = "https://www.gov.br/capes/"
                    ),
                    ScholarshipUi(
                        id = "aecid_es_2027",
                        title = "MAEC-AECID",
                        description = ScholarshipUi.LocalizedTextUi(
                            en = "Scholarships in Spain",
                            es = "Becas en España",
                            ru = "Стипендии в Испании"
                        ),
                        deadline = LocalDate.of(2027, 9, 1),
                        country = "Spain",
                        flagRes = R.drawable.flag_es_ic,
                        url = "https://www.aecid.es/"
                    )
                )
            ),
            onEvent = {}
        )
    }
}