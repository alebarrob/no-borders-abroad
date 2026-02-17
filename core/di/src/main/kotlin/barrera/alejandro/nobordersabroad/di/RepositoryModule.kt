package barrera.alejandro.nobordersabroad.di

import barrera.alejandro.nobordersabroad.data.dao.ScholarshipDao
import barrera.alejandro.nobordersabroad.data.repository.DefaultScholarshipRepository
import barrera.alejandro.nobordersabroad.domain.repository.ScholarshipRepository
import barrera.alejandro.nobordersabroad.utils.IoDispatcher
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineDispatcher
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {
    @Provides
    @Singleton
    fun provideScholarshipRepository(
        dao: ScholarshipDao,
        @IoDispatcher
        dispatcher: CoroutineDispatcher
    ): ScholarshipRepository = DefaultScholarshipRepository(dao, dispatcher)
}