package barrera.alejandro.nobordersabroad.data.local.mapper

import barrera.alejandro.nobordersabroad.data.local.entity.ScholarshipEntity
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