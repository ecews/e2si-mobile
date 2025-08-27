package org.ecews.e2si.features.e2si_forms.presentation.specialist.states

import org.ecews.e2si.features.e2si_forms.data.remote.dto.AppointmentResponse
import org.ecews.e2si.features.e2si_forms.data.remote.dto.ConsultationResponse
import org.ecews.e2si.features.e2si_forms.presentation.facility.events.FacilityHomePageEvents

data class SpecialistHomeStates(
    val scheduledConsultations: List<AppointmentResponse> = listOf(),
    val consultationHistory: List<ConsultationResponse> = listOf(),
    val consultationAction: String = "",
    val userName: String = "",
    val totalPatient: Long = 0,
    val pendingForDoctor: Long = 0
)
