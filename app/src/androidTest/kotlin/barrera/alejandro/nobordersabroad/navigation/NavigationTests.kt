package barrera.alejandro.nobordersabroad.navigation

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import barrera.alejandro.nobordersabroad.MainActivity
import barrera.alejandro.nobordersabroad.feature.scholarships.testing.ScholarshipTestTags
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import org.junit.Rule
import org.junit.Test
import java.time.LocalDate

@HiltAndroidTest
class ScholarshipsNavigationTest {
    @get:Rule(order = 0)
    val hiltRule = HiltAndroidRule(this)

    @get:Rule(order = 1)
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun calendarDay_toList_toDetails() {
        hiltRule.inject()

        val dateIso = LocalDate.now().toString()
        val id = "sch_1"

        composeRule.onNodeWithTag(ScholarshipTestTags.CALENDAR_SCREEN).assertIsDisplayed()

        composeRule.onNodeWithTag(ScholarshipTestTags.calendarDay(dateIso)).performClick()

        composeRule.onNodeWithTag(ScholarshipTestTags.SCHOLARSHIPS_BY_DAY_SCREEN).assertIsDisplayed()

        composeRule.onNodeWithTag(ScholarshipTestTags.scholarshipItem(id)).performClick()

        composeRule.onNodeWithTag(ScholarshipTestTags.SCHOLARSHIP_DETAILS_SCREEN).assertIsDisplayed()
    }
}