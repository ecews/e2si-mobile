package org.ecews.e2si.core.utils

import org.ecews.e2si.features.e2si_forms.data.remote.dto.AreaOfSpecializationResponse


data class Option(val key: String, val value: String)
data class VisitMode(val key: String, val value: String)

val vaccines = listOf(
    Option(key = "as", value = "AstraZeneca"),
    Option(key = "moderna", value = "Moderna"),
    Option(key = "johnson", value = "Johnson & Johnson"),
    Option(key = "biontechpfizer", value = "Pfizer-BioNTech"),
)

val statesN = listOf(
    Option(key = "Abia", value = "Abia"),
    Option(key = "Adamawa", value = "Adamawa"),
    Option(key = "Akwa Ibom", value = "Akwa Ibom"),
    Option(key = "Anambra", value = "Anambra"),
)

val lgas = listOf(
    Option(key = "Uyo", value = "Uyo"),
    Option(key = "Ibeno", value = "Ibeno"),
    Option(key = "Eket", value = "Eket"),
    Option(key = "Ikot Ekpene", value = "Ikot Ekpene"),
)

val facilities = listOf(
    Option(key = "Uyo Base", value = "Uyo Base"),
    Option(key = "St Lukes", value = "St Lukes"),
    Option(key = "Ibeno Cottage", value = "Ibeno Cottage"),
    Option(key = "UUTH", value = "UUTH"),
)

val yesNoOptions = listOf("Yes", "No")

val referrals = listOf(
    Option(key = "Internal Medicine", value = "Internal Medicine"),
    Option(key = "Paediatrics", value = "Paediatrics"),
    Option(key = "Obstetrics and Gynecology", value = "Obstetrics and Gynecology"),
    Option(key = "Psychology/Psychiatry", value = "Psychology/Psychiatry"),
    Option(key = "Public Health", value = "Public Health"),
    Option(key = "Endocrinology", value = "Endocrinology"),
    Option(key = "Nephrology", value = "Nephrology"),
    Option(key = "Cardiology", value = "Cardiology"),
    Option(key = "Urology", value = "Urology"),
)

val visitModes = listOf(
    Option(key = "VIRTUAL", value = "Virtual"),
    Option(key = "PHYSICAL", value = "Physical"),
)

val status = listOf(
    Option(key = "ACCEPTED", value = "Accepted"),
    Option(key = "REJECTED", value = "Rejected"),
)

fun convertToOptions(areaList: List<AreaOfSpecializationResponse>): List<Option> {
    return areaList.map { area ->
        Option(key = area.name, value = area.description)
    }
}

object PageDetailsBehaviour{
    const val SPECIALIST_PAGE_ACTIVE = "specialist_page_active"
    const val SPECIALIST_PAGE_HISTORY = "specialist_page_history"
    const val FACILITY_PAGE_PENDING = "facility_page_pending"
    const val FACILITY_PAGE_FOLLOW_UP = "facility_page_follow_up"
    const val FACILITY_PAGE_COMPLETED = "facility_page_completed"
    const val NOTIFICATION_PAGE = "notification_page"
}

object PageCall {
    const val FACILITY = "FACILITY"
    const val SPECIALIST = "SPECIALIST"
}