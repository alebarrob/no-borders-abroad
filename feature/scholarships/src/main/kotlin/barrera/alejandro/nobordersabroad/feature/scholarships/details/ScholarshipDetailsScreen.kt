package barrera.alejandro.nobordersabroad.feature.scholarships.details

import android.content.Intent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.net.toUri
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import barrera.alejandro.nobordersabroad.feature.scholarships.R
import barrera.alejandro.nobordersabroad.feature.scholarships.components.FailureScreen
import barrera.alejandro.nobordersabroad.feature.scholarships.components.LoadingScreen
import barrera.alejandro.nobordersabroad.feature.scholarships.extensions.resolve
import barrera.alejandro.nobordersabroad.feature.scholarships.model.ScholarshipUi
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

@Composable
private fun ScholarshipDetailsContent(
    scholarship: ScholarshipUi,
    onEvent: (ScholarshipDetailsEvent) -> Unit,
    modifier: Modifier = Modifier,
    locale: Locale = Locale.getDefault()
) {
    val dimensions = LocalDimensions.current
    val typography = MaterialTheme.typography
    val colors = MaterialTheme.colorScheme
    val shapes = MaterialTheme.shapes

    val deadlineFormatter = DateTimeFormatter.ofPattern(DEADLINE_PATTERN, locale)

    Column(
        modifier = modifier.verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(dimensions.medium)) {
            Text(
                text = stringResource(
                    R.string.scholarship_title_with_country,
                    scholarship.title,
                    scholarship.country
                ),
                style = typography.headlineSmall,
                color = colors.onBackground
            )

            Text(
                text = stringResource(
                    R.string.deadline_until,
                    scholarship.deadline.format(deadlineFormatter)
                ),
                style = typography.titleMedium,
                color = colors.onBackground
            )

            Spacer(Modifier.height(dimensions.small))

            Text(
                text = stringResource(R.string.description_title),
                style = typography.labelLarge,
                color = colors.onBackground
            )

            Text(
                text = scholarship.description.resolve(locale),
                style = typography.bodyMedium,
                color = colors.onBackground
            )
        }

        Button(
            onClick = { onEvent(ScholarshipDetailsEvent.ViewApplicationClicked(scholarship.url)) },
            modifier = Modifier
                .fillMaxWidth()
                .height(dimensions.extraLarge),
            shape = shapes.medium,
            enabled = scholarship.url.isNotBlank()
        ) {
            Text(
                text = stringResource(R.string.view_application_details),
                style = typography.labelLarge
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
                scholarship = ScholarshipUi(
                    id = "fullbright_us_2027",
                    title = "Fulbright",
                    description = ScholarshipUi.LocalizedTextUi(
                        en = "Study in the US",
                        es = "Estudia en Estados Unidos",
                        ru = "Учёба в США"
                    ),
                    deadline = LocalDate.of(2027, 4, 17),
                    country = "United States",
                    flagRes = R.drawable.flag_us_ic,
                    url = "https://fulbrightprogram.org/"
                )
            ),
            onEvent = {}
        )
    }
}
