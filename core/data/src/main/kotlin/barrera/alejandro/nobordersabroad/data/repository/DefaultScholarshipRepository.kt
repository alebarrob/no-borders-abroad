package barrera.alejandro.nobordersabroad.data.repository

import barrera.alejandro.nobordersabroad.data.dao.ScholarshipDao
import barrera.alejandro.nobordersabroad.data.mapper.toScholarship
import barrera.alejandro.nobordersabroad.domain.repository.ScholarshipRepository
import barrera.alejandro.nobordersabroad.domain.model.Scholarship
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.datetime.LocalDate

class DefaultScholarshipRepository(
    private val dao: ScholarshipDao,
    private val dispatcher: CoroutineDispatcher
) : ScholarshipRepository {

    override fun getScholarshipsByDeadlineBetween(
        start: LocalDate,
        end: LocalDate
    ): Flow<List<Scholarship>> {
        val startEpoch = start.toEpochDays()
        val endEpoch = end.toEpochDays()

        return dao.getScholarshipsByDeadlineBetween(startEpoch, endEpoch)
            .map { scholarshipEntities ->
                scholarshipEntities.map { scholarshipEntity ->
                    scholarshipEntity.toScholarship()
                }
            }
            .flowOn(context = dispatcher)
    }

    override fun getScholarshipById(id: Long): Flow<Scholarship?> = dao.getScholarshipById(id)
        .map { scholarshipEntity ->
            scholarshipEntity?.toScholarship()
        }
        .flowOn(context = dispatcher)
}