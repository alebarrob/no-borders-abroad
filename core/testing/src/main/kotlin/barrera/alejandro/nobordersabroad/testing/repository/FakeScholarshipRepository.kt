package barrera.alejandro.nobordersabroad.testing.repository

import barrera.alejandro.nobordersabroad.domain.model.Scholarship
import barrera.alejandro.nobordersabroad.domain.repository.ScholarshipRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import java.time.LocalDate

class FakeScholarshipRepository(
    private val fakeScholarships: List<Scholarship>,
) : ScholarshipRepository {
    override fun getScholarshipsByDeadlineBetween(
        start: LocalDate,
        end: LocalDate,
    ): Flow<List<Scholarship>> {
        val filtered =
            fakeScholarships.filter { scholarship ->
                scholarship.deadline in start..end
            }

        return flowOf(filtered)
    }

    override fun getScholarshipById(id: String): Flow<Scholarship?> =
        flowOf(
            fakeScholarships.firstOrNull { scholarship ->
                scholarship.id == id
            },
        )

    override suspend fun syncScholarships() = Unit
}
