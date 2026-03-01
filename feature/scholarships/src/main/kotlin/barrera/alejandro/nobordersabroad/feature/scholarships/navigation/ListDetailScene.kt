package barrera.alejandro.nobordersabroad.feature.scholarships.navigation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.scene.Scene
import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavKey

class ListDetailScene(
    override val key: Any,
    override val previousEntries: List<NavEntry<NavKey>>,
    val listEntry: NavEntry<NavKey>,
    val detailEntry: NavEntry<NavKey>,
) : Scene<NavKey> {
    override val entries: List<NavEntry<NavKey>> = listOf(listEntry, detailEntry)
    override val content: @Composable (() -> Unit) = {
        Row(modifier = Modifier.fillMaxSize()) {
            Column(modifier = Modifier.weight(0.4f)) {
                listEntry.Content()
            }
            Column(modifier = Modifier.weight(0.6f)) {
                detailEntry.Content()
            }
        }
    }
}