package barrera.alejandro.nobordersabroad.di

import barrera.alejandro.nobordersabroad.domain.repository.ScholarshipRepository
import barrera.alejandro.nobordersabroad.testing.data.FakeScholarshipData
import barrera.alejandro.nobordersabroad.testing.repository.FakeScholarshipRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.testing.TestInstallIn
import javax.inject.Singleton
import dagger.hilt.components.SingletonComponent

@Module
@TestInstallIn(
    components = [SingletonComponent::class],
    replaces = [RepositoryModule::class]
)
object TestRepositoryModule {
    @Provides
    @Singleton
    fun provideScholarshipRepository(): ScholarshipRepository {
        return FakeScholarshipRepository(fakeScholarships = FakeScholarshipData.todayList())
    }
}