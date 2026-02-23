package barrera.alejandro.nobordersabroad.feature.scholarships.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import barrera.alejandro.nobordersabroad.feature.scholarships.R
import barrera.alejandro.nobordersabroad.feature.scholarships.model.ScholarshipUi
import barrera.alejandro.nobordersabroad.ui.theme.LocalDimensions
import barrera.alejandro.nobordersabroad.ui.theme.NoBordersAbroadTheme
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@Composable
fun ScholarshipCard(
    scholarship: ScholarshipUi,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val dimensions = LocalDimensions.current
    val typography = MaterialTheme.typography
    val colors = MaterialTheme.colorScheme

    val deadlineFormatter = DateTimeFormatter.ofPattern(DEADLINE_DATE_PATTERN)

    Card(
        modifier = modifier.clickable(onClick = onClick),
        shape = RoundedCornerShape(size = dimensions.small),
        colors = CardDefaults.cardColors(
            containerColor = colors.surfaceContainer
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(all = dimensions.medium),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = scholarship.flagRes),
                contentDescription = null
            )

            Spacer(Modifier.size(dimensions.medium))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = stringResource(
                        R.string.scholarship_title_with_country,
                        scholarship.title,
                        scholarship.country
                    ),
                    style = typography.titleMedium,
                    color = colors.onSurface
                )

                Spacer(Modifier.height(dimensions.extraSmall))

                Text(
                    text = stringResource(
                        R.string.deadline_until,
                        scholarship.deadline.format(deadlineFormatter)
                    ),
                    style = typography.bodySmall,
                    color = colors.onSurfaceVariant
                )
            }
        }
    }
}

private const val DEADLINE_DATE_PATTERN = "MMMM d"

@Preview(showBackground = true)
@Composable
private fun ScholarshipCardPreview() {
    NoBordersAbroadTheme {
        ScholarshipCard(
            scholarship = ScholarshipUi(
                id = "aecid_es_2027",
                title = "MAEC-AECID",
                description = ScholarshipUi.LocalizedTextUi(
                    en = "Scholarships in Spain",
                    es = "Becas en España",
                    ru = "Стипендии в Испании"
                ),
                deadline = LocalDate.of(2027, 9, 1),
                country = "Spain",
                flagRes = R.drawable.flag_es_ic,
                url = "https://www.aecid.es/"
            ),
            onClick = {}
        )
    }
}