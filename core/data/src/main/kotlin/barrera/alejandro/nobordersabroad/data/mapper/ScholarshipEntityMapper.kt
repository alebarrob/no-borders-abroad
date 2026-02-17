package barrera.alejandro.nobordersabroad.data.mapper

import barrera.alejandro.nobordersabroad.data.entity.ScholarshipEntity
import barrera.alejandro.nobordersabroad.domain.model.Scholarship
import kotlinx.datetime.LocalDate

fun ScholarshipEntity.toScholarship(): Scholarship =
    Scholarship(
        id = id,
        title = title,
        countryCode = countryCode,
        description = description,
        deadline = LocalDate.fromEpochDays(deadlineEpochDay.toInt())
    )