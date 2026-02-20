package barrera.alejandro.nobordersabroad.data.mapper

import barrera.alejandro.nobordersabroad.data.entity.ScholarshipEntity
import barrera.alejandro.nobordersabroad.domain.model.Scholarship
import java.time.LocalDate

fun ScholarshipEntity.toScholarship(): Scholarship =
    Scholarship(
        id = id,
        title = title,
        countryCode = countryCode.uppercase(),
        description = Scholarship.LocalizedText(
            en = descriptionEn,
            es = descriptionEs,
            ru = descriptionRu
        ),
        deadline = LocalDate.ofEpochDay(deadlineEpochDay),
        url = url
    )