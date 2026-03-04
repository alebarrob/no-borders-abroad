package barrera.alejandro.nobordersabroad.feature.scholarships.by_deadline_day

import app.cash.turbine.test
import barrera.alejandro.nobordersabroad.domain.use_case.GetScholarshipsByDeadlineDay
import barrera.alejandro.nobordersabroad.feature.scholarships.MainDispatcherRule
import barrera.alejandro.nobordersabroad.testing.factory.TestScholarshipFactory
import barrera.alejandro.nobordersabroad.testing.repository.FakeScholarshipRepository
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import java.time.LocalDate

class ScholarshipsByDeadlineDayViewModelTest {
    @get:Rule
    val mainRule = MainDispatcherRule()

    @Test
    fun initialState_isLoading() = runTest {
        val fakeRepository = FakeScholarshipRepository(fakeScholarships = emptyList())
        val getScholarshipsByDeadlineDay = GetScholarshipsByDeadlineDay(fakeRepository)
        val viewModel = ScholarshipsByDeadlineDayViewModel(
            getScholarshipsByDeadlineDay = getScholarshipsByDeadlineDay,
            dateIso = "2026-03-21"
        )

        viewModel.state.test {
            assertTrue(awaitItem() is ScholarshipsByDeadlineDayState.Loading)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun whenUseCaseEmits_thenSuccessContainsMappedUiItems() = runTest {
        val scholarshipFactory = TestScholarshipFactory
        val date = LocalDate.of(2026, 3, 21)

        val fakeRepository = FakeScholarshipRepository(
            fakeScholarships = listOf(
                scholarshipFactory.create(id = "sch_1", deadline = date),
                scholarshipFactory.create(id = "sch_2", deadline = date),
            )
        )
        val getScholarshipsByDeadlineDay = GetScholarshipsByDeadlineDay(fakeRepository)
        val viewModel = ScholarshipsByDeadlineDayViewModel(
            getScholarshipsByDeadlineDay = getScholarshipsByDeadlineDay,
            dateIso = "2026-03-21"
        )

        viewModel.state.test {
            awaitItem()
            val success = awaitItem() as ScholarshipsByDeadlineDayState.Success

            val expectedSize = 2
            val actualSize = success.scholarships.size

            assertEquals(expectedSize, actualSize)

            val expectedId = "sch_1"
            val actualId = success.scholarships.first().id

            assertEquals(expectedId, actualId)

            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun scholarshipSelected_emitsNavigateEvent_withIdAndTitle() = runTest {
        val fakeRepository = FakeScholarshipRepository(fakeScholarships = emptyList())
        val getScholarshipsByDeadlineDay = GetScholarshipsByDeadlineDay(fakeRepository)
        val viewModel = ScholarshipsByDeadlineDayViewModel(
            getScholarshipsByDeadlineDay = getScholarshipsByDeadlineDay,
            dateIso = "2026-03-21"
        )

        viewModel.uiEvent.test {
            viewModel.onEvent(
                ScholarshipsByDeadlineDayEvent.ScholarshipSelected(
                    id = "sch_1",
                    title = "DAAD"
                )
            )

            val expected = ScholarshipsByDeadlineDayUiEvent.NavigateToScholarshipDetailsScreen(
                id = "sch_1",
                title = "DAAD"
            )
            val actual = awaitItem()

            assertEquals(expected, actual)
            cancelAndIgnoreRemainingEvents()
        }
    }
}