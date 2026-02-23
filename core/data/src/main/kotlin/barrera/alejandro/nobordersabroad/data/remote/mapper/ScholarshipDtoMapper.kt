package barrera.alejandro.nobordersabroad.data.remote.mapper

import barrera.alejandro.nobordersabroad.data.local.entity.ScholarshipEntity
import barrera.alejandro.nobordersabroad.data.remote.dto.ScholarshipDto
import java.time.LocalDate

fun ScholarshipDto.toScholarshipEntity(): ScholarshipEntity = ScholarshipEntity(
    id = id,
    title = title,
    descriptionEn = descriptionEn,
    descriptionEs = descriptionEs,
    descriptionRu = descriptionRu,
    countryCode = countryCode,
    deadlineEpochDay = LocalDate.parse(deadlineIso).toEpochDay(),
    url = url,
    isActive = isActive,
    updatedAtEpochMillis = updatedAt.toDate().time
)