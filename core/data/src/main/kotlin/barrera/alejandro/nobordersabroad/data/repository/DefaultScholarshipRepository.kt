package barrera.alejandro.nobordersabroad.data.repository

import barrera.alejandro.nobordersabroad.data.local.data_source.PreferencesLocalDataSource
import barrera.alejandro.nobordersabroad.data.local.data_source.ScholarshipLocalDataSource
import barrera.alejandro.nobordersabroad.data.local.mapper.toScholarship
import barrera.alejandro.nobordersabroad.data.remote.data_source.ScholarshipRemoteDataSource
import barrera.alejandro.nobordersabroad.data.remote.mapper.toScholarshipEntity
import barrera.alejandro.nobordersabroad.domain.model.Scholarship
import barrera.alejandro.nobordersabroad.domain.repository.ScholarshipRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import java.time.LocalDate

class DefaultScholarshipRepository(
    private val local: ScholarshipLocalDataSource,
    private val remote: ScholarshipRemoteDataSource,
    private val preferences: PreferencesLocalDataSource,
    private val dispatcher: CoroutineDispatcher
) : ScholarshipRepository {
    override fun getScholarshipsByDeadlineBetween(
        start: LocalDate,
        end: LocalDate
    ): Flow<List<Scholarship>> = local.getScholarshipsByDeadlineBetween(start, end)
        .map { entities ->
            entities.map { entity ->
                entity.toScholarship()
            }
        }
        .flowOn(dispatcher)

    override fun getScholarshipById(id: String): Flow<Scholarship?> = local.getScholarshipById(id)
        .map { entity ->
            entity?.toScholarship()
        }
        .flowOn(dispatcher)

    override suspend fun syncScholarships() = withContext(dispatcher) {
        val lastSyncMs = preferences.getLastSyncMs()
        val dtos = remote.fetchUpdatedScholarshipsSince(lastSyncMs)

        if (dtos.isEmpty()) return@withContext

        val entities = dtos.map { dto ->
            dto.toScholarshipEntity()
        }

        local.upsertScholarships(entities)

        val newLastSync = entities.maxOf { entity ->
            entity.updatedAtEpochMillis
        }

        preferences.setLastSyncMs(newLastSync)
    }
}