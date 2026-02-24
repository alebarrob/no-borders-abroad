package barrera.alejandro.nobordersabroad.data.remote.mapper

import barrera.alejandro.nobordersabroad.data.remote.dto.ScholarshipDto
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentSnapshot

fun DocumentSnapshot.toScholarshipDto(): ScholarshipDto {
    val docId = id

    fun reqString(field: String): String =
        requireNotNull(getString(field)) {
            "Scholarship($docId) missing/invalid '$field' (expected String)"
        }.also { value ->
            require(value.isNotBlank()) { "Scholarship($docId) '$field' is blank" }
        }

    fun reqBool(field: String): Boolean =
        requireNotNull(getBoolean(field)) {
            "Scholarship($docId) missing/invalid '$field' (expected Boolean)"
        }

    fun reqStringList(field: String): List<String> {
        val raw = requireNotNull(get(field)) {
            "Scholarship($docId) missing '$field' (expected List<String>)"
        }

        val list = raw as? List<*>
            ?: error("Scholarship($docId) '$field' invalid (expected List, got ${raw::class.java.simpleName})")

        require(list.isNotEmpty()) {
            "Scholarship($docId) '$field' is empty"
        }

        return list.mapIndexed { index, item ->
            require(item is String) {
                "Scholarship($docId) '$field[$index]' invalid (expected String)"
            }
            require(item.isNotBlank()) {
                "Scholarship($docId) '$field[$index]' is blank"
            }
            item
        }
    }

    fun reqTimestamp(field: String): Timestamp =
        requireNotNull(getTimestamp(field)) {
            "Scholarship($docId) missing/invalid '$field' (expected Timestamp)"
        }

    fun reqLocalized(field: String): ScholarshipDto.LocalizedTextDto {
        val raw = requireNotNull(get(field)) {
            "Scholarship($docId) missing '$field' (expected object with en/es/ru)"
        }

        val map = raw as? Map<*, *>
            ?: error("Scholarship($docId) '$field' invalid (expected Map, got ${raw::class.java.simpleName})")

        fun reqLang(lang: String): String {
            val v = map[lang]

            require(v is String) {
                "Scholarship($docId) '$field.$lang' missing/invalid (expected String)"
            }
            require(v.isNotBlank()) {
                "Scholarship($docId) '$field.$lang' is blank"
            }

            return v
        }

        return ScholarshipDto.LocalizedTextDto(
            en = reqLang("en"),
            es = reqLang("es"),
            ru = reqLang("ru")
        )
    }

    return ScholarshipDto(
        id = docId,
        title = reqString("title"),
        countryCodes = reqStringList("countryCodes"),
        deadlineIso = reqString("deadlineIso"),
        url = reqString("url"),
        university = reqLocalized("university"),
        fieldsOfStudy = reqLocalized("fieldsOfStudy"),
        studyLanguages = reqLocalized("studyLanguages"),
        funding = reqLocalized("funding"),
        description = reqLocalized("description"),
        isActive = reqBool("isActive"),
        updatedAt = reqTimestamp("updatedAt")
    )
}