package barrera.alejandro.nobordersabroad.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import barrera.alejandro.nobordersabroad.data.local.entity.ScholarshipEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ScholarshipDao {

    @Query("""
        SELECT * FROM scholarships
        WHERE deadlineEpochDay BETWEEN :startEpochDay AND :endEpochDay AND isActive = 1
        ORDER BY deadlineEpochDay ASC
    """)
    fun getScholarshipsByDeadlineBetween(
        startEpochDay: Long,
        endEpochDay: Long
    ): Flow<List<ScholarshipEntity>>

    @Query("SELECT * FROM scholarships WHERE id = :id LIMIT 1")
    fun getScholarshipById(id: String): Flow<ScholarshipEntity?>

    @Upsert
    suspend fun upsertScholarships(scholarships: List<ScholarshipEntity>)
}