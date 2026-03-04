package barrera.alejandro.nobordersabroad.data.repository

import barrera.alejandro.nobordersabroad.data.local.data_source.FakePreferencesLocalDataSource
import barrera.alejandro.nobordersabroad.data.local.data_source.FakeScholarshipLocalDataSource
import barrera.alejandro.nobordersabroad.data.remote.data_source.FakeScholarshipRemoteDataSource
import barrera.alejandro.nobordersabroad.data.remote.dto.TestScholarshipDtoFactory
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DefaultScholarshipRepositoryTest {
    private val dispatcher = StandardTestDispatcher()
    private val fakeScholarshipLocalDataSource = FakeScholarshipLocalDataSource()
    private val fakeScholarshipRemoteDataSource = FakeScholarshipRemoteDataSource()
    private val fakePreferencesLocalDataSource = FakePreferencesLocalDataSource()

    private val defaultScholarshipRepository = DefaultScholarshipRepository(
        local = fakeScholarshipLocalDataSource,
        remote = fakeScholarshipRemoteDataSource,
        preferences = fakePreferencesLocalDataSource,
        dispatcher = dispatcher
    )

    @Test
    fun syncScholarships_callsRemoteWithLastSyncFromPreferences() = runTest(dispatcher) {
        fakePreferencesLocalDataSource.lastSyncMs = 123L
        fakeScholarshipRemoteDataSource.nextResult = emptyList()

        defaultScholarshipRepository.syncScholarships()

        val expected = 123L
        val actual = fakeScholarshipRemoteDataSource.lastSyncMsReceived

        assertEquals(expected, actual)
    }

    @Test
    fun syncScholarships_whenRemoteReturnsEmpty_doesNotUpsertAndDoesNotUpdateLastSync() = runTest(dispatcher) {
        fakePreferencesLocalDataSource.lastSyncMs = 123L
        fakeScholarshipRemoteDataSource.nextResult = emptyList()

        defaultScholarshipRepository.syncScholarships()

        val expected = 0
        val actual = fakeScholarshipLocalDataSource.upsertCalls

        assertEquals(expected, actual)
        assertTrue(fakePreferencesLocalDataSource.setCalls.isEmpty())
    }

    @Test
    fun syncScholarships_upsertsMappedEntities_andUpdatesLastSync_withMaxUpdatedAt() = runTest(dispatcher) {
        fakePreferencesLocalDataSource.lastSyncMs = 0L
        fakeScholarshipRemoteDataSource.nextResult = listOf(
            TestScholarshipDtoFactory.create(id = "a", updatedAtMs = 1_000L),
            TestScholarshipDtoFactory.create(id = "b", updatedAtMs = 5_000L),
        )

        defaultScholarshipRepository.syncScholarships()

        val expectedUpsertCalls = 1
        val actualUpsertCalls = fakeScholarshipLocalDataSource.upsertCalls

        val expectedUpsertedEntitiesCount = 2
        val actualUpsertedEntitiesCount = fakeScholarshipLocalDataSource.lastUpserted.size

        val expectedLastSyncMs = 5_000L
        val actualLastSyncMs = fakePreferencesLocalDataSource.setCalls.single()

        assertEquals(expectedUpsertCalls, actualUpsertCalls)
        assertEquals(expectedUpsertedEntitiesCount, actualUpsertedEntitiesCount)
        assertEquals(expectedLastSyncMs, actualLastSyncMs)
    }

    @Test
    fun syncScholarships_remoteThrows_propagatesException_andDoesNotWriteLocalOrPrefs() = runTest(dispatcher) {
        fakeScholarshipRemoteDataSource.nextError = IllegalStateException("Illegal State!")

        val result = runCatching {
            defaultScholarshipRepository.syncScholarships()
        }

        assertTrue(result.exceptionOrNull() is IllegalStateException)

        val expected = 0
        val actual = fakeScholarshipLocalDataSource.upsertCalls

        assertEquals(expected, actual)
        assertTrue(fakePreferencesLocalDataSource.setCalls.isEmpty())
    }

    @Test
    fun syncScholarships_localUpsertThrows_propagatesException_andDoesNotUpdatePrefs() = runTest(dispatcher) {
        fakeScholarshipRemoteDataSource.nextResult = listOf(
            TestScholarshipDtoFactory.create(id = "a", updatedAtMs = 1_000L),
        )
        fakeScholarshipLocalDataSource.upsertError = RuntimeException("Database down!")

        val result = runCatching {
            defaultScholarshipRepository.syncScholarships()
        }

        assertTrue(result.exceptionOrNull() is RuntimeException)
        assertTrue(fakePreferencesLocalDataSource.setCalls.isEmpty())
    }
}