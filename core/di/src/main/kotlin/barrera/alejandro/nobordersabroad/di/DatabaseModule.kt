package barrera.alejandro.nobordersabroad.di

import android.content.Context
import androidx.room.Room
import barrera.alejandro.nobordersabroad.data.database.NoBordersAbroadDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context
    ): NoBordersAbroadDatabase = Room.databaseBuilder(
        context,
        NoBordersAbroadDatabase::class.java,
        NoBordersAbroadDatabase.NAME
    ).createFromAsset(databaseFilePath = "true_love_challenge_database.db")
        .fallbackToDestructiveMigration(dropAllTables = true)
        .build()
}