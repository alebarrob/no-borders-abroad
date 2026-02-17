package barrera.alejandro.nobordersabroad.data.dao

import androidx.room.Dao
import androidx.room.Query
import barrera.alejandro.nobordersabroad.data.entity.ScholarshipEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ScholarshipDao {

    @Query("""
        SELECT * FROM scholarships
        WHERE deadlineEpochDay BETWEEN :startEpochDay AND :endEpochDay
        ORDER BY deadlineEpochDay ASC
    """)
    fun getScholarshipsByDeadlineBetween(
        startEpochDay: Long,
        endEpochDay: Long
    ): Flow<List<ScholarshipEntity>>

    @Query("SELECT * FROM scholarships WHERE id = :id LIMIT 1")
    fun getScholarshipById(id: Long): Flow<ScholarshipEntity?>
}