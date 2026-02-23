package barrera.alejandro.nobordersabroad.domain.model

import java.time.LocalDate

data class Scholarship(
    val id: String,
    val title: String,
    val countryCode: String,
    val description: LocalizedText,
    val deadline: LocalDate,
    val url: String
) {
    data class LocalizedText(
        val en: String,
        val es: String,
        val ru: String
    )
}
