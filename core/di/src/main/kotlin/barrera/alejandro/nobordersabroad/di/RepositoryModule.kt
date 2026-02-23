package barrera.alejandro.nobordersabroad.di

import barrera.alejandro.nobordersabroad.data.repository.DefaultScholarshipRepository
import barrera.alejandro.nobordersabroad.domain.repository.ScholarshipRepository
import barrera.alejandro.nobordersabroad.IoDispatcher
import barrera.alejandro.nobordersabroad.data.local.data_source.PreferencesLocalDataSource
import barrera.alejandro.nobordersabroad.data.local.data_source.ScholarshipLocalDataSource
import barrera.alejandro.nobordersabroad.data.remote.data_source.ScholarshipRemoteDataSource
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
        local: ScholarshipLocalDataSource,
        remote: ScholarshipRemoteDataSource,
        preferences: PreferencesLocalDataSource,
        @IoDispatcher
        dispatcher: CoroutineDispatcher
    ): ScholarshipRepository = DefaultScholarshipRepository(
        local = local,
        remote = remote,
        preferences = preferences,
        dispatcher = dispatcher
    )
}