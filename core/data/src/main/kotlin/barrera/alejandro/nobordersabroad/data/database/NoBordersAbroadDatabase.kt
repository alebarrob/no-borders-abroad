package barrera.alejandro.nobordersabroad.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import barrera.alejandro.nobordersabroad.data.dao.ScholarshipDao
import barrera.alejandro.nobordersabroad.data.entity.ScholarshipEntity

@Database(
    entities = [ScholarshipEntity::class],
    version = 1,
    exportSchema = true
)
abstract class NoBordersAbroadDatabase : RoomDatabase() {
    abstract fun scholarshipDao(): ScholarshipDao

    companion object {
        const val NAME = "no_borders_abroad_database"
    }
}