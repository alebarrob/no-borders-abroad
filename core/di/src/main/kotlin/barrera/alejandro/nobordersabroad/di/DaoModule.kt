package barrera.alejandro.nobordersabroad.di

import barrera.alejandro.nobordersabroad.data.local.dao.ScholarshipDao
import barrera.alejandro.nobordersabroad.data.local.database.NoBordersAbroadDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DaoModule {
    @Provides
    @Singleton
    fun provideScholarshipDao(database: NoBordersAbroadDatabase): ScholarshipDao = database.scholarshipDao()
}