package barrera.alejandro.nobordersabroad.feature.scholarships.extensions

import barrera.alejandro.nobordersabroad.feature.scholarships.model.ScholarshipUi
import barrera.alejandro.nobordersabroad.feature.scholarships.model.SupportedLanguage
import java.util.Locale

fun ScholarshipUi.LocalizedTextUi.resolve(locale: Locale): String =
    when (SupportedLanguage.from(locale)) {
        SupportedLanguage.ES -> es
        SupportedLanguage.RU -> ru
        SupportedLanguage.EN -> en
    }