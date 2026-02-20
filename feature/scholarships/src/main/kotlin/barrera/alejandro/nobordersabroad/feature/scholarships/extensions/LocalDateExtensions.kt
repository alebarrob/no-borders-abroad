package barrera.alejandro.nobordersabroad.feature.scholarships.extensions

import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import java.util.Locale

fun LocalDate.formatForDisplay(
    locale: Locale = Locale.getDefault(),
    style: FormatStyle = FormatStyle.MEDIUM
): String = DateTimeFormatter
    .ofLocalizedDate(style)
    .withLocale(locale)
    .format(this)