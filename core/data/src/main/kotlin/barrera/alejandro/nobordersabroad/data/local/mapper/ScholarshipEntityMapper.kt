package barrera.alejandro.nobordersabroad.data.local.mapper

import barrera.alejandro.nobordersabroad.data.local.entity.ScholarshipEntity
import barrera.alejandro.nobordersabroad.domain.model.Scholarship
import java.time.LocalDate
import java.util.Locale

fun ScholarshipEntity.toScholarship(): Scholarship {
    val language = Locale.getDefault().language

    fun resolve(en: String, es: String, ru: String): String =
        when (language) {
            "es" -> es
            "ru" -> ru
            else -> en
        }

    return Scholarship(
        id = id,
        title = title,
        countryCodes = countryCodes
            .split(",")
            .map { code ->
                code.trim()
            }
            .filter { code ->
                code.isNotBlank()
            },
        deadline = LocalDate.ofEpochDay(deadlineEpochDay),
        url = url,
        university = resolve(universityEn, universityEs, universityRu),
        fieldsOfStudy = resolve(fieldsOfStudyEn, fieldsOfStudyEs, fieldsOfStudyRu),
        studyLanguages = resolve(studyLanguagesEn, studyLanguagesEs, studyLanguagesRu),
        funding = resolve(fundingEn, fundingEs, fundingRu),
        description = resolve(descriptionEn, descriptionEs, descriptionRu)
    )
}