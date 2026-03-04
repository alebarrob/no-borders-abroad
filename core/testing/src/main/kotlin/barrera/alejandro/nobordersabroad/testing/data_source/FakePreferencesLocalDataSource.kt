package barrera.alejandro.nobordersabroad.testing.data_source

import barrera.alejandro.nobordersabroad.data.local.data_source.PreferencesLocalDataSource

class FakePreferencesLocalDataSource(
    var lastSyncMs: Long = 0L
) : PreferencesLocalDataSource {

    var throwOnGet: Throwable? = null
    var throwOnSet: Throwable? = null

    val setCalls = mutableListOf<Long>()

    override suspend fun getLastSyncMs(): Long {
        throwOnGet?.let { error -> throw error }

        return lastSyncMs
    }

    override suspend fun setLastSyncMs(value: Long) {
        throwOnSet?.let { error -> throw error }

        setCalls += value
        lastSyncMs = value
    }
}