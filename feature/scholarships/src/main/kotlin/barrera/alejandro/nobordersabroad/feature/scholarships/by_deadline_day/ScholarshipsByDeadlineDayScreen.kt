package barrera.alejandro.nobordersabroad.feature.scholarships.by_deadline_day

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import barrera.alejandro.nobordersabroad.feature.scholarships.R
import barrera.alejandro.nobordersabroad.feature.scholarships.components.FailureScreen
import barrera.alejandro.nobordersabroad.feature.scholarships.components.LoadingScreen
import barrera.alejandro.nobordersabroad.feature.scholarships.components.ScholarshipCard
import barrera.alejandro.nobordersabroad.feature.scholarships.model.ScholarshipItemUi
import barrera.alejandro.nobordersabroad.feature.scholarships.testing.ScholarshipTestTags
import barrera.alejandro.nobordersabroad.ui.theme.LocalDimensions
import barrera.alejandro.nobordersabroad.ui.theme.NoBordersAbroadTheme
import java.time.LocalDate

@Composable
fun ScholarshipsByDeadlineDayScreen(
    viewModel: ScholarshipsByDeadlineDayViewModel,
    onNavigateToScholarshipDetailsScreen: (String, String) -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.uiEvent.collect { event ->
            when (event) {
                is ScholarshipsByDeadlineDayUiEvent.NavigateToScholarshipDetailsScreen -> {
                    onNavigateToScholarshipDetailsScreen(
                        event.id,
                        event.title
                    )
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

    Box(
        modifier = Modifier
            .fillMaxSize()
            .testTag(ScholarshipTestTags.SCHOLARSHIPS_BY_DAY_SCREEN)
    ) {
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
                    onScholarshipClick = { id, title ->
                        onEvent(
                            ScholarshipsByDeadlineDayEvent.ScholarshipSelected(id, title)
                        )
                    },
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = dimensions.medium),
                )
            }
        }
    }
}

@Composable
private fun ScholarshipsByDeadlineDayList(
    scholarships: List<ScholarshipItemUi>,
    onScholarshipClick: (String, String) -> Unit,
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
                onClick = {
                    onScholarshipClick(
                        scholarship.id,
                        scholarship.title
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag(ScholarshipTestTags.scholarshipItem(scholarship.id))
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
                    ScholarshipItemUi(
                        id = "fullbright_us_2027",
                        title = "Fulbright",
                        countries = listOf("United States"),
                        flagRes = R.drawable.flag_us_ic,
                        deadline = LocalDate.of(2027, 4, 17)
                    ),
                    ScholarshipItemUi(
                        id = "capes_br_2027",
                        title = "CAPES",
                        countries = listOf("United States"),
                        flagRes = R.drawable.flag_us_ic,
                        deadline = LocalDate.of(2027, 7, 20)
                    ),
                    ScholarshipItemUi(
                        id = "aecid_es_2027",
                        title = "MAEC-AECID",
                        countries = listOf("United States"),
                        flagRes = R.drawable.flag_es_ic,
                        deadline = LocalDate.of(2027, 9, 1)
                    )
                )
            ),
            onEvent = {}
        )
    }
}
