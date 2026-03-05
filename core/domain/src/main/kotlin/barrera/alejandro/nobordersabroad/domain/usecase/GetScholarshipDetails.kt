package barrera.alejandro.nobordersabroad.domain.usecase

import barrera.alejandro.nobordersabroad.domain.model.Scholarship
import barrera.alejandro.nobordersabroad.domain.repository.ScholarshipRepository
import kotlinx.coroutines.flow.Flow

class GetScholarshipDetails(
    private val repository: ScholarshipRepository,
) {
    operator fun invoke(id: String): Flow<Scholarship?> = repository.getScholarshipById(id)
}
