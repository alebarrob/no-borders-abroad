package barrera.alejandro.nobordersabroad.feature.scholarships.mapper

import barrera.alejandro.nobordersabroad.domain.model.Scholarship
import barrera.alejandro.nobordersabroad.feature.scholarships.R
import barrera.alejandro.nobordersabroad.feature.scholarships.model.ScholarshipUi
import java.util.Locale

fun Scholarship.toScholarshipUi(
    displayLocale: Locale = Locale.getDefault()
): ScholarshipUi = ScholarshipUi(
    id = id,
    title = title,
    description = ScholarshipUi.LocalizedTextUi(
        en = description.en,
        es = description.es,
        ru = description.ru
    ),
    deadline = deadline,
    country = getCountry(countryCode, displayLocale),
    flagRes = getFlagRes(countryCode),
    url = url
)

private fun getCountry(
    countryCode: String,
    displayLocale: Locale
): String = if (countryCode.length == 2) {
    Locale.Builder()
        .setRegion(countryCode)
        .build()
        .getDisplayCountry(displayLocale)
        .ifBlank { countryCode }
} else {
    countryCode
}

private fun getFlagRes(countryCode: String): Int = when (countryCode) {
    "ES" -> R.drawable.flag_es_ic
    "US" -> R.drawable.flag_us_ic
    "BR" -> R.drawable.flag_br_ic
    "DE" -> R.drawable.flag_de_ic
    "FR" -> R.drawable.flag_fr_ic
    "GB" -> R.drawable.flag_gb_ic
    else -> R.drawable.flag_default_ic
}