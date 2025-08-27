package org.ecews.e2si.features.e2si_forms.data.remote.dto

import java.time.LocalDate

data class ChangeAppointmentDateDTO (
    val acceptableDate: LocalDate?,
    val modeOfVisit: String
)