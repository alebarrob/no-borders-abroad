package barrera.alejandro.nobordersabroad.di

import barrera.alejandro.nobordersabroad.domain.repository.ScholarshipRepository
import barrera.alejandro.nobordersabroad.domain.use_case.GetScholarshipDetails
import barrera.alejandro.nobordersabroad.domain.use_case.GetScholarshipsByDeadlineDay
import barrera.alejandro.nobordersabroad.domain.use_case.GetScholarshipsByDeadlineMonth
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import dagger.hilt.android.scopes.ViewModelScoped

@Module
@InstallIn(ViewModelComponent::class)
object UseCaseModule {
    @Provides
    @ViewModelScoped
    fun provideGetScholarshipDetails(
        repository: ScholarshipRepository
    ): GetScholarshipDetails = GetScholarshipDetails(repository = repository)

    @Provides
    @ViewModelScoped
    fun provideGetScholarshipsByDeadlineMonth(
        repository: ScholarshipRepository
    ): GetScholarshipsByDeadlineMonth = GetScholarshipsByDeadlineMonth(repository = repository)

    @Provides
    @ViewModelScoped
    fun provideGetScholarshipsByDeadlineDay(
        repository: ScholarshipRepository
    ): GetScholarshipsByDeadlineDay = GetScholarshipsByDeadlineDay(repository = repository)
}