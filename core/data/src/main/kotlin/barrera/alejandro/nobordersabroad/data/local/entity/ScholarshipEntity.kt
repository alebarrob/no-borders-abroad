package barrera.alejandro.nobordersabroad.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "scholarships")
data class ScholarshipEntity(
    @PrimaryKey val id: String,
    val title: String,

    val universityEn: String,
    val universityEs: String,
    val universityRu: String,

    val fieldsOfStudyEn: String,
    val fieldsOfStudyEs: String,
    val fieldsOfStudyRu: String,

    val studyLanguagesEn: String,
    val studyLanguagesEs: String,
    val studyLanguagesRu: String,

    val fundingEn: String,
    val fundingEs: String,
    val fundingRu: String,

    val descriptionEn: String,
    val descriptionEs: String,
    val descriptionRu: String,

    val countryCodes: String,
    val deadlineEpochDay: Long,
    val url: String,
    val isActive: Boolean,
    val updatedAtEpochMillis: Long
)
