package barrera.alejandro.nobordersabroad.domain.use_case

import barrera.alejandro.nobordersabroad.domain.model.Scholarship
import barrera.alejandro.nobordersabroad.domain.repository.ScholarshipRepository
import kotlinx.coroutines.flow.Flow

class GetScholarshipDetails(
    private val repository: ScholarshipRepository
) {
    operator fun invoke(id: Long): Flow<Scholarship?> = repository.getScholarshipDetails(id)
}