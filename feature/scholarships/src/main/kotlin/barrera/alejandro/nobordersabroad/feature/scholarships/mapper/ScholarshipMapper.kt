package barrera.alejandro.nobordersabroad.feature.scholarships.mapper

import barrera.alejandro.nobordersabroad.domain.model.Scholarship
import barrera.alejandro.nobordersabroad.feature.scholarships.model.ScholarshipDetailsUi
import barrera.alejandro.nobordersabroad.feature.scholarships.model.ScholarshipItemUi
import java.util.Locale

fun Scholarship.toScholarshipItemUi(
    displayLocale: Locale = Locale.getDefault()
): ScholarshipItemUi = ScholarshipItemUi(
    id = id,
    title = title,
    countries = countryCodes.map { countryCode ->
        getCountry(countryCode, displayLocale)
    },
    flagRes = countryCodes.toFlagRes(),
    deadline = deadline
)

fun Scholarship.toScholarshipDetailsUi(
    displayLocale: Locale = Locale.getDefault()
): ScholarshipDetailsUi = ScholarshipDetailsUi(
    id = id,
    title = title,
    countries = countryCodes.map { countryCode ->
        getCountry(countryCode, displayLocale)
    },
    flagRes = countryCodes.toFlagRes(),
    deadline = deadline,
    university = university,
    fieldsOfStudy = fieldsOfStudy,
    studyLanguages = studyLanguages,
    funding = funding,
    description = description,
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