package barrera.alejandro.nobordersabroad.testing.factory

import barrera.alejandro.nobordersabroad.domain.model.Scholarship
import java.time.LocalDate

object TestScholarshipFactory {
    fun create(
        id: String = "sch_1",
        deadline: LocalDate = LocalDate.of(2026, 3, 21)
    ) = Scholarship(
        id = id,
        title = "Test title",
        countryCodes = listOf("ES"),
        deadline = deadline,
        url = "https://example.com",
        university = "Test University",
        fieldsOfStudy = "CS",
        studyLanguages = "English",
        funding = "Full",
        description = "Test description"
    )
}