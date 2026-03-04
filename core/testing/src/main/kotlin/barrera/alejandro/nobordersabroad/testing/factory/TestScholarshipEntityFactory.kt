package barrera.alejandro.nobordersabroad.testing.factory

import barrera.alejandro.nobordersabroad.data.local.entity.ScholarshipEntity
import java.time.LocalDate

object TestScholarshipEntityFactory {
    fun create(
        id: String = "sch_1",
        deadline: LocalDate = LocalDate.of(2026, 3, 21),
        updatedAtMs: Long = 1000L,
        title: String = "Test title",
        countryCodes: String = "ES",
        isActive: Boolean = true,
    ): ScholarshipEntity {
        return ScholarshipEntity(
            id = id,
            title = title,

            universityEn = "Test University",
            universityEs = "Universidad de prueba",
            universityRu = "Тестовый университет",

            fieldsOfStudyEn = "Computer Science",
            fieldsOfStudyEs = "Informática",
            fieldsOfStudyRu = "Информатика",

            studyLanguagesEn = "English",
            studyLanguagesEs = "Inglés",
            studyLanguagesRu = "Английский",

            fundingEn = "Full scholarship",
            fundingEs = "Beca completa",
            fundingRu = "Полная стипендия",

            descriptionEn = "Test description",
            descriptionEs = "Descripción de prueba",
            descriptionRu = "Тестовое описание",

            countryCodes = countryCodes,
            deadlineEpochDay = deadline.toEpochDay(),
            url = "https://example.com",
            isActive = isActive,
            updatedAtEpochMillis = updatedAtMs
        )
    }
}