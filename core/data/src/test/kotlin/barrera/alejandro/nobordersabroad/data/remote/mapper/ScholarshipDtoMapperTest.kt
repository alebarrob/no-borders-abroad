package barrera.alejandro.nobordersabroad.data.remote.mapper

import barrera.alejandro.nobordersabroad.data.remote.dto.TestScholarshipDtoFactory
import java.time.LocalDate
import org.junit.Assert.assertEquals
import org.junit.Test

class ScholarshipDtoMapperTest {
    @Test
    fun toScholarshipEntity_normalizesCountryCodes_distinctSortedUppercase() {
        val dto = TestScholarshipDtoFactory.create(
            countryCodes = listOf(" gb ", "ES", "es", "FR", "gb")
        )

        val entity = dto.toScholarshipEntity()

        val expected = "ES,FR,GB"
        val actual = entity.countryCodes
        assertEquals(expected, actual)
    }

    @Test
    fun toScholarshipEntity_parsesDeadline_andMapsUpdatedAtMillis() {
        val updatedAtMs = 5_000L

        val dto = TestScholarshipDtoFactory.create(
            deadlineIso = "2026-03-21",
            updatedAtMs = updatedAtMs
        )

        val entity = dto.toScholarshipEntity()

        val expectedDeadlineEpochDay = LocalDate.of(2026, 3, 21).toEpochDay()
        val actualDeadlineEpochDay = entity.deadlineEpochDay
        assertEquals(expectedDeadlineEpochDay, actualDeadlineEpochDay)

        val actualUpdatedAtMs = entity.updatedAtEpochMillis
        assertEquals(updatedAtMs, actualUpdatedAtMs)
    }
}