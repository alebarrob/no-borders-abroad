package barrera.alejandro.nobordersabroad.data.remote.dto

import com.google.firebase.Timestamp

data class ScholarshipDto(
    val id: String,
    val title: String,
    val countryCodes: List<String>,
    val deadlineIso: String,
    val url: String,
    val university: LocalizedTextDto,
    val fieldsOfStudy: LocalizedTextDto,
    val studyLanguages: LocalizedTextDto,
    val funding: LocalizedTextDto,
    val description: LocalizedTextDto,
    val isActive: Boolean,
    val updatedAt: Timestamp
) {
    data class LocalizedTextDto(
        val en: String,
        val es: String,
        val ru: String
    )
}