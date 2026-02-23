package barrera.alejandro.nobordersabroad.data.local.data_source

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "preferences")

class DataStorePreferencesLocalDataSource(
    private val context: Context
) : PreferencesLocalDataSource {

    override suspend fun getLastSyncMs(): Long =
        context.dataStore.data
            .map { prefs -> prefs[KEY_LAST_SYNC] ?: DEFAULT_LAST_SYNC }
            .first()

    override suspend fun setLastSyncMs(value: Long) {
        context.dataStore.edit { prefs ->
            prefs[KEY_LAST_SYNC] = value
        }
    }

    private companion object {
        val KEY_LAST_SYNC = longPreferencesKey("scholarships_last_sync_ms")
        const val DEFAULT_LAST_SYNC = 0L
    }
}