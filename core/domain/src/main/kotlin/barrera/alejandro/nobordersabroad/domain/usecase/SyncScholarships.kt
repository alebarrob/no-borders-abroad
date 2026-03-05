package barrera.alejandro.nobordersabroad.domain.usecase

import barrera.alejandro.nobordersabroad.domain.repository.ScholarshipRepository

class SyncScholarships(
    private val repository: ScholarshipRepository,
) {
    suspend operator fun invoke() = repository.syncScholarships()
}
