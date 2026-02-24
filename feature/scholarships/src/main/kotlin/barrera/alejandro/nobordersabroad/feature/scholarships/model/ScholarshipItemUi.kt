package barrera.alejandro.nobordersabroad.feature.scholarships.model

import androidx.annotation.DrawableRes
import java.time.LocalDate

data class ScholarshipItemUi(
    val id: String,
    val title: String,
    val countries: List<String>,
    @field:DrawableRes val flagRes: Int,
    val deadline: LocalDate
)
