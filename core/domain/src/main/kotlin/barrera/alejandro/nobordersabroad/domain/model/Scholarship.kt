package barrera.alejandro.nobordersabroad.domain.model

import java.time.LocalDate

data class Scholarship(
    val id: String,
    val title: String,
    val countryCodes: List<String>,
    val deadline: LocalDate,
    val url: String,
    val university: String,
    val fieldsOfStudy: String,
    val studyLanguages: String,
    val funding: String,
    val description: String,
)
