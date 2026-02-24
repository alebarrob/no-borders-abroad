package barrera.alejandro.nobordersabroad.data.remote.mapper

import barrera.alejandro.nobordersabroad.data.local.entity.ScholarshipEntity
import barrera.alejandro.nobordersabroad.data.remote.dto.ScholarshipDto
import java.time.LocalDate

fun ScholarshipDto.toScholarshipEntity(): ScholarshipEntity = ScholarshipEntity(
    id = id,
    title = title,

    universityEn = university.en,
    universityEs = university.es,
    universityRu = university.ru,

    fieldsOfStudyEn = fieldsOfStudy.en,
    fieldsOfStudyEs = fieldsOfStudy.es,
    fieldsOfStudyRu = fieldsOfStudy.ru,

    studyLanguagesEn = studyLanguages.en,
    studyLanguagesEs = studyLanguages.es,
    studyLanguagesRu = studyLanguages.ru,

    fundingEn = funding.en,
    fundingEs = funding.es,
    fundingRu = funding.ru,

    descriptionEn = description.en,
    descriptionEs = description.es,
    descriptionRu = description.ru,

    countryCodes = countryCodes
        .map { code ->
            code.trim().uppercase()
        }
        .distinct()
        .sorted()
        .joinToString(","),
    deadlineEpochDay = LocalDate.parse(deadlineIso).toEpochDay(),
    url = url,
    isActive = isActive,
    updatedAtEpochMillis = updatedAt.toDate().time
)