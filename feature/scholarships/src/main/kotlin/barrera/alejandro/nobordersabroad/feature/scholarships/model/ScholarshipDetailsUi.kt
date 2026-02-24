package barrera.alejandro.nobordersabroad.feature.scholarships.model

import androidx.annotation.DrawableRes
import java.time.LocalDate

data class ScholarshipDetailsUi(
    val id: String,
    val title: String,
    val countries: List<String>,
    @field:DrawableRes val flagRes: Int,
    val deadline: LocalDate,
    val university: String,
    val fieldsOfStudy: String,
    val studyLanguages: String,
    val funding: String,
    val description: String,
    val url: String
)
