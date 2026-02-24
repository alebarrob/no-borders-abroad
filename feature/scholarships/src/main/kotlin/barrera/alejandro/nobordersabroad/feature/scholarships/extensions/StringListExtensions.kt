package barrera.alejandro.nobordersabroad.feature.scholarships.extensions

fun List<String>.joinWithConjunction(conjunction: String): String {
    if (isEmpty()) return ""
    if (size == 1) return first()

    val allButLast = dropLast(1).joinToString(", ")

    return "$allButLast $conjunction ${last()}"
}