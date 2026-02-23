package barrera.alejandro.nobordersabroad.feature.scholarships.model

import androidx.annotation.DrawableRes
import java.time.LocalDate

data class ScholarshipUi(
    val id: String,
    val title: String,
    val description: LocalizedTextUi,
    val deadline: LocalDate,
    val country: String,
    @field:DrawableRes val flagRes: Int,
    val url: String
) {
    data class LocalizedTextUi(
        val en: String,
        val es: String,
        val ru: String
    )
}