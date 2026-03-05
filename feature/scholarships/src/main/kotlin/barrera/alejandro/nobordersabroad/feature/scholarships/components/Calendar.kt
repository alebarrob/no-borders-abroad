package barrera.alejandro.nobordersabroad.feature.scholarships.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.disabled
import androidx.compose.ui.semantics.role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import barrera.alejandro.nobordersabroad.feature.scholarships.R
import barrera.alejandro.nobordersabroad.feature.scholarships.testing.ScholarshipTestTags
import barrera.alejandro.nobordersabroad.ui.theme.LocalDimensions
import barrera.alejandro.nobordersabroad.ui.theme.LocalOpacity
import barrera.alejandro.nobordersabroad.ui.theme.NoBordersAbroadTheme
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import java.time.format.TextStyle
import java.time.temporal.ChronoUnit
import java.time.temporal.WeekFields
import java.util.Locale

@Composable
fun Calendar(
    yearMonth: YearMonth,
    markedDays: Set<LocalDate>,
    onPreviousMonthClicked: () -> Unit,
    onNextMonthClicked: () -> Unit,
    onDaySelected: (LocalDate) -> Unit,
    modifier: Modifier = Modifier,
    today: LocalDate = LocalDate.now(),
    locale: Locale = Locale.getDefault(),
) {
    val dimensions = LocalDimensions.current

    val weekStartsOn = remember(locale) {
        WeekFields.of(locale).firstDayOfWeek
    }
    val dayCells = remember(yearMonth, weekStartsOn) {
        createDayCells(yearMonth, weekStartsOn)
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(all = dimensions.medium)
    ) {
        CalendarMonthHeader(
            yearMonth = yearMonth,
            onPreviousMonthClicked = onPreviousMonthClicked,
            onNextMonthClicked = onNextMonthClicked,
            locale = locale,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(dimensions.medium))

        WeekdayRow(
            weekStartsOn = weekStartsOn,
            locale = locale,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(dimensions.medium))

        CalendarDaysGrid(
            dayCells = dayCells,
            markedDays = markedDays,
            today = today,
            onDaySelected = onDaySelected,
            locale = locale
        )
    }
}

@Composable
private fun CalendarMonthHeader(
    yearMonth: YearMonth,
    onPreviousMonthClicked: () -> Unit,
    onNextMonthClicked: () -> Unit,
    locale: Locale,
    modifier: Modifier = Modifier
) {
    val colors = MaterialTheme.colorScheme
    val typography = MaterialTheme.typography

    val monthLabel = remember(yearMonth, locale) {
        val formatter = DateTimeFormatter.ofPattern(MONTH_YEAR_PATTERN, locale)

        yearMonth.format(formatter)
    }

    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onPreviousMonthClicked) {
            Icon(
                painter = painterResource(id = R.drawable.chevron_left_ic),
                contentDescription = stringResource(id = R.string.calendar_previous_month_description),
                tint = colors.onBackground
            )
        }

        Text(
            text = monthLabel,
            style = typography.titleMedium,
            modifier = Modifier.weight(1f),
            textAlign = TextAlign.Center
        )

        IconButton(onClick = onNextMonthClicked) {
            Icon(
                painter = painterResource(id = R.drawable.chevron_right_ic),
                contentDescription = stringResource(id = R.string.calendar_next_month_description),
                tint = colors.onBackground
            )
        }
    }
}

@Composable
private fun WeekdayRow(
    weekStartsOn: DayOfWeek,
    locale: Locale,
    modifier: Modifier = Modifier
) {
    val dimensions = LocalDimensions.current
    val typography = MaterialTheme.typography

    val days = orderedWeekdays(weekStartsOn)

    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        days.forEach { day ->
            Text(
                text = day.getDisplayName(TextStyle.SHORT, locale),
                style = typography.labelMedium,
                modifier = Modifier.width(dimensions.large),
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun CalendarDaysGrid(
    dayCells: List<DayCell>,
    markedDays: Set<LocalDate>,
    today: LocalDate,
    onDaySelected: (LocalDate) -> Unit,
    locale: Locale,
    modifier: Modifier = Modifier
) {
    val dimensions = LocalDimensions.current

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(dimensions.medium)
    ) {
        dayCells.chunked(DAYS_OF_WEEK).forEach { week ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                week.forEach { cell ->
                    val hasScholarships = cell.enabled && cell.date in markedDays

                    DayCell(
                        cell = cell,
                        isToday = cell.enabled && cell.date == today,
                        hasDot = hasScholarships,
                        isClickable = hasScholarships,
                        onClick = { onDaySelected(cell.date) },
                        locale = locale
                    )
                }
            }
        }
    }
}

@Composable
private fun DayCell(
    cell: DayCell,
    isToday: Boolean,
    hasDot: Boolean,
    isClickable: Boolean,
    onClick: () -> Unit,
    locale: Locale,
    modifier: Modifier = Modifier
) {
    val dimensions = LocalDimensions.current
    val colors = MaterialTheme.colorScheme
    val typography = MaterialTheme.typography
    val opacity = LocalOpacity.current

    val formatter = remember(locale) {
        DateTimeFormatter.ofLocalizedDate(FormatStyle.FULL).withLocale(locale)
    }
    val todayText = if (isToday) stringResource(R.string.calendar_today) else null
    val scholarshipsText = if (hasDot) stringResource(R.string.calendar_has_scholarships) else null
    val contentDescription = remember(cell.date, todayText, scholarshipsText) {
        listOfNotNull(
            cell.date.format(formatter),
            todayText,
            scholarshipsText
        ).joinToString(CONTENT_DESCRIPTION_SEPARATOR)
    }

    val dayTestTag = remember(cell.date, isClickable) {
        if (isClickable) ScholarshipTestTags.calendarDay(dateIso = cell.date.toString()) else null
    }

    Box(
        modifier = modifier.then(
            if (dayTestTag != null) Modifier.testTag(dayTestTag) else Modifier
        )
    ) {
        Column(
            modifier = modifier
                .width(dimensions.large)
                .wrapContentHeight()
                .clearAndSetSemantics {
                    this.contentDescription = contentDescription
                    if (isClickable) role = Role.Button else disabled()
                }
                .clickable(
                    enabled = isClickable,
                    onClick = onClick
                ),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(dimensions.large)
                    .clip(CircleShape)
                    .background(if (isToday) colors.secondary else Color.Transparent),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = cell.date.dayOfMonth.toString(),
                    style = typography.bodyLarge,
                    color = when {
                        isToday -> colors.onSecondary
                        cell.enabled -> colors.onBackground
                        else -> colors.onBackground.copy(alpha = opacity.disabled)
                    },
                    textAlign = TextAlign.Center
                )
            }

            Spacer(Modifier.height(dimensions.small))

            Box(
                modifier = Modifier
                    .size(dimensions.small)
                    .clip(CircleShape)
                    .background(color = if (hasDot) colors.tertiary else Color.Transparent)
            )
        }
    }
}

private fun createDayCells(
    yearMonth: YearMonth,
    weekStartsOn: DayOfWeek
): List<DayCell> {
    val firstOfMonth = yearMonth.atDay(1)
    val lastOfMonth = yearMonth.atEndOfMonth()

    val firstDayOfWeekIndex = dayOfWeekIndex(firstOfMonth.dayOfWeek, weekStartsOn)
    val startDate = firstOfMonth.minusDays(firstDayOfWeekIndex.toLong())

    val lastDayOfWeekIndex = dayOfWeekIndex(lastOfMonth.dayOfWeek, weekStartsOn)
    val daysToAdd = DAYS_OF_WEEK - lastDayOfWeekIndex - 1
    val endDate = lastOfMonth.plusDays(daysToAdd.toLong())

    val totalDaysInclusive =
        ChronoUnit.DAYS.between(startDate, endDate).toInt() + 1

    return (0 until totalDaysInclusive).map { offset ->
        val date = startDate.plusDays(offset.toLong())

        DayCell(
            date = date,
            enabled = YearMonth.from(date) == yearMonth
        )
    }
}

private fun dayOfWeekIndex(day: DayOfWeek, weekStartsOn: DayOfWeek): Int =
    (day.ordinal - weekStartsOn.ordinal + DAYS_OF_WEEK) % DAYS_OF_WEEK

private fun orderedWeekdays(weekStartsOn: DayOfWeek): List<DayOfWeek> =
    List(size = DAYS_OF_WEEK) { offset ->
        DayOfWeek.of((weekStartsOn.ordinal + offset) % DAYS_OF_WEEK + 1)
    }

private data class DayCell(
    val date: LocalDate,
    val enabled: Boolean
)

private const val DAYS_OF_WEEK = 7
private const val CONTENT_DESCRIPTION_SEPARATOR = ", "
private const val MONTH_YEAR_PATTERN = "LLLL yyyy"

@Preview(showBackground = true)
@Composable
private fun CalendarPreview() {
    val today = LocalDate.of(2026, 2, 11)
    val markedDays = setOf(
        LocalDate.of(2026, 2, 8),
        LocalDate.of(2026, 2, 10),
        LocalDate.of(2026, 2, 11)
    )

    NoBordersAbroadTheme {
        Calendar(
            yearMonth = YearMonth.of(2026, 2),
            markedDays = markedDays,
            onPreviousMonthClicked = {},
            onNextMonthClicked = {},
            onDaySelected = {},
            today = today
        )
    }
}