package barrera.alejandro.nobordersabroad.feature.scholarships.model

import androidx.annotation.DrawableRes
import java.time.LocalDate

data class ScholarshipUi(
    val id: Long,
    val title: String,
    val description: String,
    val deadline: LocalDate,
    val country: String,
    @field:DrawableRes val flagRes: Int
)