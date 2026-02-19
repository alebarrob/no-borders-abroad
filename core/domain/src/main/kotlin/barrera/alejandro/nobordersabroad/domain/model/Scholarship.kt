package barrera.alejandro.nobordersabroad.domain.model

import java.time.LocalDate

data class Scholarship(
    val id: Long,
    val title: String,
    val countryCode: String,
    val description: String,
    val deadline: LocalDate
)
