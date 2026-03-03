package barrera.alejandro.nobordersabroad.feature.scholarships.details

import android.content.Intent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.net.toUri
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import barrera.alejandro.nobordersabroad.feature.scholarships.R
import barrera.alejandro.nobordersabroad.feature.scholarships.components.FailureScreen
import barrera.alejandro.nobordersabroad.feature.scholarships.components.LoadingScreen
import barrera.alejandro.nobordersabroad.feature.scholarships.extensions.joinWithConjunction
import barrera.alejandro.nobordersabroad.feature.scholarships.model.ScholarshipDetailsUi
import barrera.alejandro.nobordersabroad.feature.scholarships.testing.ScholarshipTestTags
import barrera.alejandro.nobordersabroad.ui.theme.LocalDimensions
import barrera.alejandro.nobordersabroad.ui.theme.NoBordersAbroadTheme
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

@Composable
fun ScholarshipDetailsScreen(
    viewModel: ScholarshipDetailsViewModel
) {
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        viewModel.uiEvent.collect { event ->
            when (event) {
                is ScholarshipDetailsUiEvent.OpenUrl -> {
                    val intent = Intent(Intent.ACTION_VIEW, event.url.toUri())
                    context.startActivity(intent)
                }
            }
        }
    }

    val state by viewModel.state.collectAsStateWithLifecycle()

    ScholarshipDetailsScreen(
        state = state,
        onEvent = viewModel::onEvent
    )
}

@Composable
fun ScholarshipDetailsScreen(
    state: ScholarshipDetailsState,
    onEvent: (ScholarshipDetailsEvent) -> Unit
) {
    val dimensions = LocalDimensions.current

    Box(
        modifier = Modifier
            .fillMaxSize()
            .testTag(ScholarshipTestTags.SCHOLARSHIP_DETAILS_SCREEN)
    ) {
        when (state) {
            ScholarshipDetailsState.Loading -> LoadingScreen()

            ScholarshipDetailsState.Failure -> {
                FailureScreen(onRetry = { onEvent(ScholarshipDetailsEvent.Retry) })
            }

            is ScholarshipDetailsState.Success -> {
                ScholarshipDetailsContent(
                    scholarship = state.scholarship,
                    onEvent = onEvent,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(all = dimensions.medium)
                )
            }
        }
    }
}

@Composable
private fun ScholarshipDetailsContent(
    scholarship: ScholarshipDetailsUi,
    onEvent: (ScholarshipDetailsEvent) -> Unit,
    modifier: Modifier = Modifier,
    locale: Locale = Locale.getDefault()
) {
    val dimensions = LocalDimensions.current
    val colors = MaterialTheme.colorScheme

    val sections = listOf(
        stringResource(R.string.description_title) to scholarship.description,
        stringResource(R.string.university) to scholarship.university,
        stringResource(R.string.fields_of_study) to scholarship.fieldsOfStudy,
        stringResource(R.string.study_languages) to scholarship.studyLanguages,
        stringResource(R.string.funding) to scholarship.funding
    )
    val deadlineFormatter = DateTimeFormatter.ofPattern(DEADLINE_PATTERN, locale)

    Column(modifier = modifier) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(dimensions.large)
        ) {
            ScholarshipHeader(
                title = scholarship.title,
                country = scholarship.countries.joinWithConjunction(stringResource(R.string.and)),
                deadline = scholarship.deadline.format(deadlineFormatter)
            )

            Column(verticalArrangement = Arrangement.spacedBy(dimensions.medium)) {
                sections.forEachIndexed { index, (title, body) ->
                    ScholarshipSection(title = title, body = body)

                    if (index < sections.lastIndex) {
                        HorizontalDivider(
                            color = colors.outlineVariant,
                            thickness = dimensions.divider
                        )
                    }
                }
            }
        }

        Spacer(Modifier.height(dimensions.medium))

        ActionButton(
            text = stringResource(R.string.view_application_details),
            modifier = Modifier
                .fillMaxWidth()
                .height(dimensions.extraLarge),
            enabled = scholarship.url.isNotBlank(),
            trailingIconPainter = painterResource(R.drawable.external_url_ic),
            onClick = { onEvent(ScholarshipDetailsEvent.ViewApplicationClicked(scholarship.url)) }
        )
    }
}

@Composable
fun ScholarshipHeader(
    title: String,
    country: String,
    deadline: String,
    modifier: Modifier = Modifier,
) {
    val dimensions = LocalDimensions.current
    val typography = MaterialTheme.typography
    val colors = MaterialTheme.colorScheme

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(dimensions.medium)
    ) {
        Text(
            text = stringResource(
                R.string.scholarship_title_with_country,
                title,
                country
            ),
            style = typography.headlineSmall,
            color = colors.onBackground
        )
        Row(horizontalArrangement = Arrangement.spacedBy(dimensions.small)) {
            Icon(
                painter = painterResource(R.drawable.calendar_ic),
                contentDescription = null
            )
            Text(
                text = stringResource(
                    R.string.deadline_until,
                    deadline
                ),
                style = typography.titleMedium,
                color = colors.onBackground
            )
        }
    }
}

@Composable
fun ScholarshipSection(
    title: String,
    body: String,
    modifier: Modifier = Modifier
) {
    val dimensions = LocalDimensions.current
    val typography = MaterialTheme.typography
    val colors = MaterialTheme.colorScheme

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(dimensions.small)
    ) {
        Text(
            text = title,
            style = typography.labelLarge,
            color = colors.onBackground
        )
        Text(
            text = body,
            style = typography.bodyMedium,
            color = colors.onBackground
        )
    }
}

@Composable
fun ActionButton(
    text: String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    trailingIconPainter: Painter? = null,
    onClick: () -> Unit
) {
    val typography = MaterialTheme.typography
    val shapes = MaterialTheme.shapes

    Button(
        onClick = onClick,
        modifier = modifier,
        shape = shapes.medium,
        enabled = enabled
    ) {
        Text(
            text = text,
            style = typography.labelLarge,
            modifier = Modifier.weight(1f),
            textAlign = TextAlign.Center
        )
        trailingIconPainter?.let { painter ->
            Icon(
                painter = painter,
                contentDescription = null
            )
        }
    }
}

private const val DEADLINE_PATTERN = "MMM d"

@Preview(showBackground = true)
@Composable
fun ScholarshipDetailsScreenPreview() {
    NoBordersAbroadTheme {
        ScholarshipDetailsScreen(
            state = ScholarshipDetailsState.Success(
                scholarship = ScholarshipDetailsUi(
                    id = "fullbright_us_2027",
                    title = "Fulbright",
                    countries = listOf("United States"),
                    flagRes = R.drawable.flag_us_ic,
                    deadline = LocalDate.of(2027, 4, 17),
                    url = "https://fulbrightprogram.org/",
                    university = "Any",
                    fieldsOfStudy = "Any",
                    studyLanguages = "English, Spanish",
                    funding = "Full funding (tuition + monthly stipend)",
                    description = "Study in the US"
                )
            ),
            onEvent = {}
        )
    }
}
