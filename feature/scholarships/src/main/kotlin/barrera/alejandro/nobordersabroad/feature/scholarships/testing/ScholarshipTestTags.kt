package barrera.alejandro.nobordersabroad.feature.scholarships.testing

object ScholarshipTestTags {
    const val CALENDAR_SCREEN = "calendar_screen"
    const val SCHOLARSHIPS_BY_DAY_SCREEN = "scholarships_by_day_screen"
    const val SCHOLARSHIP_DETAILS_SCREEN = "scholarship_details_screen"

    fun calendarDay(dateIso: String) = "calendar_day_$dateIso"
    fun scholarshipItem(id: String) = "scholarship_item_$id"
}