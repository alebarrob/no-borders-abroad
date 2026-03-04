package barrera.alejandro.nobordersabroad.feature.scholarships.details

import app.cash.turbine.test
import barrera.alejandro.nobordersabroad.domain.use_case.GetScholarshipDetails
import barrera.alejandro.nobordersabroad.feature.scholarships.MainDispatcherRule
import barrera.alejandro.nobordersabroad.testing.factory.TestScholarshipFactory
import barrera.alejandro.nobordersabroad.testing.repository.FakeScholarshipRepository
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import java.time.LocalDate

class ScholarshipDetailsViewModelTest {
    @get:Rule
    val mainRule = MainDispatcherRule()

    @Test
    fun initialState_isLoading() = runTest {
        val fakeRepository = FakeScholarshipRepository(fakeScholarships = emptyList())
        val getScholarshipDetails = GetScholarshipDetails(fakeRepository)
        val viewModel = ScholarshipDetailsViewModel(
            getScholarshipDetails = getScholarshipDetails,
            id = "sch_1"
        )

        viewModel.state.test {
            assertTrue(awaitItem() is ScholarshipDetailsState.Loading)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun whenUseCaseEmitsNonNull_thenSuccess() = runTest {
        val scholarshipFactory = TestScholarshipFactory

        val fakeRepository = FakeScholarshipRepository(
            fakeScholarships = listOf(
                scholarshipFactory.create(
                    id = "sch_1",
                    deadline = LocalDate.of(2026, 3, 21)
                )
            )
        )
        val getScholarshipDetails = GetScholarshipDetails(fakeRepository)
        val viewModel = ScholarshipDetailsViewModel(
            getScholarshipDetails = getScholarshipDetails,
            id = "sch_1"
        )

        viewModel.state.test {
            awaitItem()
            val actual = awaitItem()

            assertTrue(actual is ScholarshipDetailsState.Success)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun whenUseCaseEmitsNull_thenFailure() = runTest {
        val fakeRepository = FakeScholarshipRepository(fakeScholarships = emptyList())
        val getScholarshipDetails = GetScholarshipDetails(fakeRepository)
        val viewModel = ScholarshipDetailsViewModel(
            getScholarshipDetails = getScholarshipDetails,
            id = "sch_1"
        )

        viewModel.state.test {
            awaitItem()
            val actual = awaitItem()

            assertTrue(actual is ScholarshipDetailsState.Failure)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun viewApplicationClicked_emitsOpenUrl_withSameUrl() = runTest {
        val fakeRepository = FakeScholarshipRepository(fakeScholarships = emptyList())
        val getScholarshipDetails = GetScholarshipDetails(fakeRepository)
        val viewModel = ScholarshipDetailsViewModel(
            getScholarshipDetails = getScholarshipDetails,
            id = "sch_1"
        )

        viewModel.uiEvent.test {
            viewModel.onEvent(
                ScholarshipDetailsEvent.ViewApplicationClicked(
                    url = "https://example.com"
                )
            )

            val expected = ScholarshipDetailsUiEvent.OpenUrl("https://example.com")
            val actual = awaitItem()

            assertEquals(expected, actual)
            cancelAndIgnoreRemainingEvents()
        }
    }
}