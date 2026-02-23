package barrera.alejandro.nobordersabroad.data.remote.dto

import com.google.firebase.Timestamp

data class ScholarshipDto(
    val id: String,
    val title: String,
    val countryCode: String,
    val deadlineIso: String,
    val url: String,
    val descriptionEn: String,
    val descriptionEs: String,
    val descriptionRu: String,
    val isActive: Boolean,
    val updatedAt: Timestamp
)