package barrera.alejandro.nobordersabroad.data.remote.mapper

import barrera.alejandro.nobordersabroad.data.remote.dto.ScholarshipDto
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentSnapshot

fun DocumentSnapshot.toScholarshipDto(): ScholarshipDto {
    val docId = id

    fun reqString(field: String): String = requireNotNull(getString(field)) {
        "Scholarship($docId) missing/invalid '$field' (expected String)"
    }.also { value ->
        require(value.isNotBlank()) { "Scholarship($docId) '$field' is blank" }
    }

    fun reqBool(field: String): Boolean = requireNotNull(getBoolean(field)) {
        "Scholarship($docId) missing/invalid '$field' (expected Boolean)"
    }

    fun reqTimestamp(field: String): Timestamp = requireNotNull(getTimestamp(field)) {
        "Scholarship($docId) missing/invalid '$field' (expected Timestamp)"
    }

    return ScholarshipDto(
        id = docId,
        title = reqString("title"),
        countryCode = reqString("countryCode"),
        deadlineIso = reqString("deadlineIso"),
        url = reqString("url"),
        descriptionEn = reqString("descriptionEn"),
        descriptionEs = reqString("descriptionEs"),
        descriptionRu = reqString("descriptionRu"),
        isActive = reqBool("isActive"),
        updatedAt = reqTimestamp("updatedAt")
    )
}