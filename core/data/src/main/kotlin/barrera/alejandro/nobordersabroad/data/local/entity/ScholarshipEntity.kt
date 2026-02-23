package barrera.alejandro.nobordersabroad.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "scholarships")
data class ScholarshipEntity(
    @PrimaryKey val id: String,
    val title: String,
    val descriptionEn: String,
    val descriptionEs: String,
    val descriptionRu: String,
    val countryCode: String,
    val deadlineEpochDay: Long,
    val url: String,
    val isActive: Boolean,
    val updatedAtEpochMillis: Long
)
