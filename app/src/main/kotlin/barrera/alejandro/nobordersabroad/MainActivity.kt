package barrera.alejandro.nobordersabroad

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.scene.SceneStrategy
import androidx.navigation3.ui.NavDisplay
import barrera.alejandro.nobordersabroad.components.TopBar
import barrera.alejandro.nobordersabroad.extensions.replaceScholarshipDetails
import barrera.alejandro.nobordersabroad.feature.scholarships.navigation.ListDetailSceneStrategy
import barrera.alejandro.nobordersabroad.feature.scholarships.navigation.ScholarshipCalendar
import barrera.alejandro.nobordersabroad.feature.scholarships.navigation.ScholarshipDetails
import barrera.alejandro.nobordersabroad.feature.scholarships.navigation.ScholarshipsByDay
import barrera.alejandro.nobordersabroad.feature.scholarships.navigation.scholarshipsEntryBuilder
import barrera.alejandro.nobordersabroad.ui.theme.NoBordersAbroadTheme
import dagger.hilt.android.AndroidEntryPoint
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NoBordersAbroadTheme {
                NoBordersAbroadApp()
            }
        }
    }
}

@Composable
fun NoBordersAbroadApp() {
    val backStack = rememberNavBackStack(ScholarshipCalendar)
    val sceneStrategy = rememberScholarshipsSceneStrategy()

    fun onBack() {
        backStack.removeLastOrNull()
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            val current = backStack.last()
            TopBar(
                title = when (current) {
                    is ScholarshipCalendar -> stringResource(R.string.scholarships_calendar_title)

                    is ScholarshipsByDay -> {
                        val date = LocalDate.parse(current.dateIso)
                        val formatter = DateTimeFormatter.ofPattern(TOP_BAR_DATE_PATTERN)

                        date.format(formatter)
                    }

                    is ScholarshipDetails -> current.scholarshipTitle

                    else -> ""
                },
                canNavigateBack = backStack.size > 1,
                onNavigateBack = { onBack() }
            )
        }
    ) { innerPadding ->
        NavDisplay(
            backStack = backStack,
            modifier = Modifier
                .padding(paddingValues = innerPadding)
                .consumeWindowInsets(paddingValues = innerPadding),
            onBack = {
                onBack()
            },
            entryDecorators = listOf(
                rememberSaveableStateHolderNavEntryDecorator(),
                rememberViewModelStoreNavEntryDecorator()
            ),
            sceneStrategy = sceneStrategy,
            entryProvider = entryProvider {
                scholarshipsEntryBuilder(
                    onNavigateToScholarshipsByDayScreen = { dateIso ->
                        backStack.add(ScholarshipsByDay(dateIso = dateIso))
                    },
                    onNavigateToScholarshipDetailsScreen = { id, title ->
                        backStack.replaceScholarshipDetails(
                            ScholarshipDetails(scholarshipId = id, scholarshipTitle = title)
                        )
                    }
                )
            }
        )
    }
}

@Composable
fun rememberScholarshipsSceneStrategy(): SceneStrategy<NavKey> {
    val windowSizeClass = currentWindowAdaptiveInfo().windowSizeClass

    return remember(windowSizeClass) {
        ListDetailSceneStrategy(windowSizeClass)
    }
}

private const val TOP_BAR_DATE_PATTERN = "EEE, d MMMM"