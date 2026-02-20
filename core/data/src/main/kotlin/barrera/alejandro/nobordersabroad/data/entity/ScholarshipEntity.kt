package barrera.alejandro.nobordersabroad.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "scholarships")
data class ScholarshipEntity(
    @PrimaryKey(autoGenerate = true) val id: Int,
    val title: String,
    val descriptionEn: String,
    val descriptionEs: String,
    val descriptionRu: String,
    val countryCode: String,
    val deadlineEpochDay: Long,
    val url: String
)
