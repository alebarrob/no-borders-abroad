package barrera.alejandro.nobordersabroad.domain.usecase

import app.cash.turbine.test
import barrera.alejandro.nobordersabroad.testing.TestScholarshipFactory
import barrera.alejandro.nobordersabroad.testing.repository.FakeScholarshipRepository
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDate

class GetScholarshipsByDeadlineMonthTest {
    @Test
    fun invoke_filtersWithinMonth_31days() =
        runTest {
            val inStart = TestScholarshipFactory.create(id = "start", deadline = LocalDate.of(2026, 3, 1))
            val inMiddle = TestScholarshipFactory.create(id = "middle", deadline = LocalDate.of(2026, 3, 15))
            val inEnd = TestScholarshipFactory.create(id = "end", deadline = LocalDate.of(2026, 3, 31))
            val outBefore = TestScholarshipFactory.create(id = "before", deadline = LocalDate.of(2026, 2, 28))
            val outAfter = TestScholarshipFactory.create(id = "after", deadline = LocalDate.of(2026, 4, 1))

            val repo = FakeScholarshipRepository(listOf(outBefore, inStart, inMiddle, inEnd, outAfter))
            val useCase = GetScholarshipsByDeadlineMonth(repo)

            useCase(year = 2026, month = 3).test {
                val result = awaitItem()
                val expected = setOf("start", "middle", "end")
                val actual = result.map { it.id }.toSet()

                assertEquals(expected, actual)
                awaitComplete()
            }
        }

    @Test
    fun invoke_filtersWithinMonth_30days() =
        runTest {
            val inEnd = TestScholarshipFactory.create(id = "end", deadline = LocalDate.of(2026, 4, 30))
            val outAfter = TestScholarshipFactory.create(id = "after", deadline = LocalDate.of(2026, 5, 1))

            val repo = FakeScholarshipRepository(listOf(inEnd, outAfter))
            val useCase = GetScholarshipsByDeadlineMonth(repo)

            useCase(year = 2026, month = 4).test {
                val result = awaitItem()
                val expected = setOf("end")
                val actual = result.map { it.id }.toSet()

                assertEquals(expected, actual)
                awaitComplete()
            }
        }

    @Test
    fun invoke_handlesFebruary_leapYear() =
        runTest {
            val inLeapDay = TestScholarshipFactory.create(id = "leap", deadline = LocalDate.of(2024, 2, 29))
            val outAfter = TestScholarshipFactory.create(id = "after", deadline = LocalDate.of(2024, 3, 1))

            val repo = FakeScholarshipRepository(listOf(inLeapDay, outAfter))
            val useCase = GetScholarshipsByDeadlineMonth(repo)

            useCase(year = 2024, month = 2).test {
                val result = awaitItem()
                val expected = setOf("leap")
                val actual = result.map { it.id }.toSet()

                assertEquals(expected, actual)
                awaitComplete()
            }
        }

    @Test
    fun invoke_handlesFebruary_nonLeapYear() =
        runTest {
            val inLastDay = TestScholarshipFactory.create(id = "lastDay", deadline = LocalDate.of(2026, 2, 28))
            val outAfter = TestScholarshipFactory.create(id = "after", deadline = LocalDate.of(2026, 3, 1))

            val repo = FakeScholarshipRepository(listOf(inLastDay, outAfter))
            val useCase = GetScholarshipsByDeadlineMonth(repo)

            useCase(year = 2026, month = 2).test {
                val result = awaitItem()
                val expected = setOf("lastDay")
                val actual = result.map { it.id }.toSet()

                assertEquals(expected, actual)
                awaitComplete()
            }
        }
}
