package barrera.alejandro.nobordersabroad.data.remote.dto

import com.google.firebase.Timestamp

object TestScholarshipDtoFactory {

    fun create(
        id: String = "sch_1",
        title: String = "Test title",
        countryCodes: List<String> = listOf("ES"),
        deadlineIso: String = "2026-03-21",
        url: String = "https://example.com",
        isActive: Boolean = true,
        updatedAtMs: Long = 1000L,
        university: String = "Test University",
        fieldsOfStudy: String = "Computer Science",
        studyLanguages: String = "English",
        funding: String = "Full scholarship",
        description: String = "Test description",
    ): ScholarshipDto {

        return ScholarshipDto(
            id = id,
            title = title,
            countryCodes = countryCodes,
            deadlineIso = deadlineIso,
            url = url,

            university = localized(university),
            fieldsOfStudy = localized(fieldsOfStudy),
            studyLanguages = localized(studyLanguages),
            funding = localized(funding),
            description = localized(description),

            isActive = isActive,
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