package barrera.alejandro.nobordersabroad.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "scholarships")
data class ScholarshipEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val title: String,
    val description: String,
    val countryCode: String,
    val deadlineEpochDay: Long
)
