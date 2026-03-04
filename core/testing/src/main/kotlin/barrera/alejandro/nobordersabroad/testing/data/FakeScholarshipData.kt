package barrera.alejandro.nobordersabroad.testing.data

import barrera.alejandro.nobordersabroad.domain.model.Scholarship
import java.time.LocalDate

object FakeScholarshipData {
    fun todayList(): List<Scholarship> {
        val today = LocalDate.now()
        return listOf(
            Scholarship(
                id = "sch_1",
                title = "Test Scholarship 1",
                countryCodes = listOf("ES"),
                deadline = today,
                url = "https://example.com/1",
                university = "Uni 1",
                fieldsOfStudy = "CS",
                studyLanguages = "English",
                funding = "Full",
                description = "Desc 1"
            ),
            Scholarship(
                id = "sch_2",
                title = "Test Scholarship 2",
                countryCodes = listOf("FR"),
                deadline = today,
                url = "https://example.com/2",
                university = "Uni 2",
                fieldsOfStudy = "Math",
                studyLanguages = "French",
                funding = "Partial",
                description = "Desc 2"
            )
        )
    }
}