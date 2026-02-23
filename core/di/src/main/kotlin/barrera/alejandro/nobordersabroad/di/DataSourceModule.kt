package barrera.alejandro.nobordersabroad.di

import android.content.Context
import barrera.alejandro.nobordersabroad.data.local.dao.ScholarshipDao
import barrera.alejandro.nobordersabroad.data.local.data_source.DataStorePreferencesLocalDataSource
import barrera.alejandro.nobordersabroad.data.local.data_source.PreferencesLocalDataSource
import barrera.alejandro.nobordersabroad.data.local.data_source.RoomScholarshipLocalDataSource
import barrera.alejandro.nobordersabroad.data.local.data_source.ScholarshipLocalDataSource
import barrera.alejandro.nobordersabroad.data.remote.data_source.FirestoreScholarshipRemoteDataSource
import barrera.alejandro.nobordersabroad.data.remote.data_source.ScholarshipRemoteDataSource
import com.google.firebase.firestore.FirebaseFirestore
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataSourceModule {
    @Provides
    @Singleton
    fun provideScholarshipLocalDataSource(
        dao: ScholarshipDao
    ): ScholarshipLocalDataSource = RoomScholarshipLocalDataSource(dao)

    @Provides
    @Singleton
    fun providePreferencesLocalDataSource(
        @ApplicationContext context: Context
    ): PreferencesLocalDataSource = DataStorePreferencesLocalDataSource(context)

    @Provides
    @Singleton
    fun provideScholarshipsRemoteDataSource(
        firestore: FirebaseFirestore
    ): ScholarshipRemoteDataSource = FirestoreScholarshipRemoteDataSource(firestore)
}