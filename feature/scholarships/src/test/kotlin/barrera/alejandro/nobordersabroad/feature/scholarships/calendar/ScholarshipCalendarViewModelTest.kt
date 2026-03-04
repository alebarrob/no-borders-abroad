package barrera.alejandro.nobordersabroad.feature.scholarships.calendar

import app.cash.turbine.test
import barrera.alejandro.nobordersabroad.domain.use_case.GetScholarshipsByDeadlineMonth
import barrera.alejandro.nobordersabroad.feature.scholarships.MainDispatcherRule
import barrera.alejandro.nobordersabroad.testing.factory.TestScholarshipFactory
import barrera.alejandro.nobordersabroad.testing.repository.FakeScholarshipRepository
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import java.time.LocalDate
import java.time.YearMonth

class ScholarshipCalendarViewModelTest {
    @get:Rule
    val mainRule = MainDispatcherRule()

    @Test
    fun initialState_isLoading() = runTest {
        val fakeRepository = FakeScholarshipRepository(fakeScholarships = emptyList())
        val getScholarshipsByDeadlineMonth = GetScholarshipsByDeadlineMonth(fakeRepository)
        val viewModel = ScholarshipCalendarViewModel(getScholarshipsByDeadlineMonth)

        viewModel.state.test {
            assertTrue(awaitItem() is ScholarshipCalendarState.Loading)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun whenUseCaseEmits_thenSuccessContainsUniqueDeadlines() = runTest {
        val scholarshipFactory = TestScholarshipFactory
        val now = YearMonth.now()
        val d1 = now.atDay(10)
        val d2 = now.atDay(21)

        val fakeRepository = FakeScholarshipRepository(
            fakeScholarships = listOf(
                scholarshipFactory.create(id = "a", deadline = d1),
                scholarshipFactory.create(id = "b", deadline = d1),
                scholarshipFactory.create(id = "c", deadline = d2)
            )
        )
        val getScholarshipsByDeadlineMonth = GetScholarshipsByDeadlineMonth(fakeRepository)
        val viewModel = ScholarshipCalendarViewModel(getScholarshipsByDeadlineMonth)

        viewModel.state.test {
            awaitItem()

            val success = awaitItem() as ScholarshipCalendarState.Success
            val expected = setOf(d1, d2)
            val actual = success.scholarshipDeadlines

            assertEquals(expected, actual)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun daySelected_emitsNavigateEvent_withIsoDate() = runTest {
        val fakeRepository = FakeScholarshipRepository(fakeScholarships = emptyList())
        val getScholarshipsByDeadlineMonth = GetScholarshipsByDeadlineMonth(fakeRepository)
        val viewModel = ScholarshipCalendarViewModel(getScholarshipsByDeadlineMonth)

        viewModel.uiEvent.test {
            viewModel.onEvent(ScholarshipCalendarEvent.DaySelected(
                date = LocalDate.of(2026, 3, 21))
            )

            val expected = ScholarshipCalendarUiEvent.NavigateToScholarshipsByDayScreen("2026-03-21")
            val actual = awaitItem()

            assertEquals(expected, actual)
            cancelAndIgnoreRemainingEvents()
        }
    }
}