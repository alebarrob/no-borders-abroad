package barrera.alejandro.nobordersabroad.di

import barrera.alejandro.nobordersabroad.domain.repository.ScholarshipRepository
import barrera.alejandro.nobordersabroad.domain.use_case.GetScholarshipDetails
import barrera.alejandro.nobordersabroad.domain.use_case.GetScholarshipsByDeadlineDay
import barrera.alejandro.nobordersabroad.domain.use_case.GetScholarshipsByDeadlineMonth
import barrera.alejandro.nobordersabroad.domain.use_case.SyncScholarships
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {

    @Provides
    fun provideGetScholarshipDetails(
        repository: ScholarshipRepository
    ): GetScholarshipDetails = GetScholarshipDetails(repository)

    @Provides
    fun provideGetScholarshipsByDeadlineMonth(
        repository: ScholarshipRepository
    ): GetScholarshipsByDeadlineMonth = GetScholarshipsByDeadlineMonth(repository)

    @Provides
    fun provideGetScholarshipsByDeadlineDay(
        repository: ScholarshipRepository
    ): GetScholarshipsByDeadlineDay = GetScholarshipsByDeadlineDay(repository)

    @Provides
    fun provideSyncScholarships(
        repository: ScholarshipRepository
    ): SyncScholarships = SyncScholarships(repository)
}