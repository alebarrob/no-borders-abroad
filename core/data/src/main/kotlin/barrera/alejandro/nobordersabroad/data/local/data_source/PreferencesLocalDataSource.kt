package barrera.alejandro.nobordersabroad.data.local.data_source

interface PreferencesLocalDataSource {
    suspend fun getLastSyncMs(): Long
    suspend fun setLastSyncMs(value: Long)
}