package barrera.alejandro.nobordersabroad.feature.scholarships.model

import java.util.Locale

enum class SupportedLanguage(val code: String) {
    EN("en"),
    ES("es"),
    RU("ru");

    companion object {
        fun from(locale: Locale): SupportedLanguage =
            entries.firstOrNull { it.code == locale.language } ?: EN
    }
}