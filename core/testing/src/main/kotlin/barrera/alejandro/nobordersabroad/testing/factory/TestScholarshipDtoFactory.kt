package barrera.alejandro.nobordersabroad.testing.factory

import barrera.alejandro.nobordersabroad.data.remote.dto.ScholarshipDto
import com.google.firebase.Timestamp

object TestScholarshipDtoFactory {
    fun create(
        id: String = "sch_1",
        updatedAtMs: Long = 1000L
    ): ScholarshipDto {

        return ScholarshipDto(
            id = id,
            title = "Test title",
            countryCodes = listOf("ES"),
            deadlineIso = "2026-03-21",
            url = "https://example.com",

            university = localized("Test University"),
            fieldsOfStudy = localized("Computer Science"),
            studyLanguages = localized("English"),
            funding = localized("Full scholarship"),
            description = localized("Test description"),

            isActive = true,
            updatedAt = Timestamp(
                updatedAtMs / 1000,
                ((updatedAtMs % 1000) * 1_000_000).toInt()
            )
        )
    }

    private fun localized(value: String) =
        ScholarshipDto.LocalizedTextDto(
            en = value,
            es = value,
            ru = value
        )
}