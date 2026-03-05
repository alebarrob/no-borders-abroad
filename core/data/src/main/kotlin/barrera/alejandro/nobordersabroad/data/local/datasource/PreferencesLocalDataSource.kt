package barrera.alejandro.nobordersabroad.data.local.datasource

interface PreferencesLocalDataSource {
    suspend fun getLastSyncMs(): Long
    suspend fun setLastSyncMs(value: Long)
}