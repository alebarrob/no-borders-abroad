package barrera.alejandro.nobordersabroad.feature.scholarships.by_deadline_day

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import barrera.alejandro.nobordersabroad.feature.scholarships.R
import barrera.alejandro.nobordersabroad.feature.scholarships.components.FailureScreen
import barrera.alejandro.nobordersabroad.feature.scholarships.components.LoadingScreen
import barrera.alejandro.nobordersabroad.feature.scholarships.components.ScholarshipCard
import barrera.alejandro.nobordersabroad.feature.scholarships.model.ScholarshipUi
import barrera.alejandro.nobordersabroad.ui.theme.LocalDimensions
import barrera.alejandro.nobordersabroad.ui.theme.NoBordersAbroadTheme
import java.time.LocalDate


@Composable
fun ScholarshipsByDeadlineDayScreen(
    viewModel: ScholarshipsByDeadlineDayViewModel,
    onNavigateToScholarshipDetailsScreen: (Int) -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.uiEvent.collect { event ->
            when (event) {
                is ScholarshipsByDeadlineDayUiEvent.NavigateToScholarshipDetailsScreen -> {
                    onNavigateToScholarshipDetailsScreen(event.id)
                }
            }
        }
    }

    ScholarshipsByDeadlineDayScreen(
        state = state,
        onEvent = viewModel::onEvent
    )
}

@Composable
fun ScholarshipsByDeadlineDayScreen(
    state: ScholarshipsByDeadlineDayState,
    onEvent: (ScholarshipsByDeadlineDayEvent) -> Unit
) {
    val dimensions = LocalDimensions.current

    when (state) {
        ScholarshipsByDeadlineDayState.Loading -> LoadingScreen()

        ScholarshipsByDeadlineDayState.Failure -> {
            FailureScreen(
                onRetry = { onEvent(ScholarshipsByDeadlineDayEvent.Retry) }
            )
        }

        is ScholarshipsByDeadlineDayState.Success -> {
            ScholarshipsByDeadlineDayList(
                scholarships = state.scholarships,
                onScholarshipClick = { id ->
                    onEvent(ScholarshipsByDeadlineDayEvent.ScholarshipSelected(id))
                },
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = dimensions.medium),
            )
        }
    }
}

@Composable
private fun ScholarshipsByDeadlineDayList(
    scholarships: List<ScholarshipUi>,
    onScholarshipClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val dimensions = LocalDimensions.current

    LazyColumn(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(dimensions.small),
        contentPadding = PaddingValues(vertical = dimensions.small)
    ) {
        items(
            items = scholarships,
            key = { it.id }
        ) { scholarship ->
            ScholarshipCard(
                scholarship = scholarship,
                onClick = { onScholarshipClick(scholarship.id) },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ScholarshipsByDeadlineDayScreenPreview() {
    NoBordersAbroadTheme {
        ScholarshipsByDeadlineDayScreen(
            state = ScholarshipsByDeadlineDayState.Success(
                scholarships = listOf(
                    ScholarshipUi(
                        id = 1,
                        title = "Fulbright",
                        description = "Study in the US",
                        deadline = LocalDate.of(2027, 4, 17),
                        country = "United States",
                        flagRes = R.drawable.flag_us_ic
                    ),
                    ScholarshipUi(
                        id = 2,
                        title = "CAPES",
                        description = "Brazil scholarships",
                        deadline = LocalDate.of(2027, 7, 20),
                        country = "Brazil",
                        flagRes = R.drawable.flag_br_ic
                    ),
                    ScholarshipUi(
                        id = 3,
                        title = "MAEC-AECID",
                        description = "Spain scholarships",
                        deadline = LocalDate.of(2027, 9, 1),
                        country = "Spain",
                        flagRes = R.drawable.flag_es_ic
                    )
                )
            ),
            onEvent = {}
        )
    }
}
