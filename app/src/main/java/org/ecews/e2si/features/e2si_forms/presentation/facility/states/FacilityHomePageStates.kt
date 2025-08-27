package org.ecews.e2si.features.e2si_forms.presentation.facility.states

import org.ecews.e2si.features.e2si_forms.data.remote.dto.AppointmentResponse
import org.ecews.e2si.features.e2si_forms.data.remote.dto.ExpertAcceptanceDTO

data class FacilityHomePageStates(
    var scheduledAppointments: List<AppointmentResponse> = listOf()
,   var consultationFilter: String = "",
    var pendingAppointments: List<AppointmentResponse> = listOf(),
    var followUpAppointments: List<AppointmentResponse> = listOf(),
    var completedAppointments: List<AppointmentResponse> = listOf(),
    val totalPatientCount: Long = 0,
    val pendingCount: Long = 0,
    val scheduledConsultationCount: Long = 0,
    val showExpertAppointmentDateChanged: Boolean = false,
    val listOfExpertAcceptances: List<ExpertAcceptanceDTO> = listOf(),
    val id : Int = 0,
    var status : String = ""
)
