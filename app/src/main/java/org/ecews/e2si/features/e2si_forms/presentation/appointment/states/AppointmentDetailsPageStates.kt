package org.ecews.e2si.features.e2si_forms.presentation.appointment.states

import org.ecews.e2si.features.e2si_forms.data.remote.dto.AppointmentResponse
import org.ecews.e2si.features.e2si_forms.data.remote.dto.ChangeAppointmentDateDTO
import org.ecews.e2si.features.e2si_forms.data.remote.dto.ConsultationCompletionDTO
import org.ecews.e2si.features.e2si_forms.data.remote.dto.ExpertAcceptanceDTO
import org.ecews.e2si.features.e2si_forms.data.remote.dto.FollowUpDTO
import org.ecews.e2si.features.e2si_forms.data.remote.dto.PatientResponse

data class AppointmentDetailsPageStates(
    var patient: PatientResponse? = null,
    var appointment: AppointmentResponse? = null,
    var specialistContent: String = "",
    val consultationCompleted: ConsultationCompletionDTO? = null,
    val showFollowUpForm: Boolean = false,
    val isAccepted: Boolean = false,
    val followUp: FollowUpDTO? = FollowUpDTO(
        wellnessStatus = "",
        medicationStatus = "",
        followupDate = null,
        consultationCompleteId = 0
    ),
    val changeAppointmentDate: ChangeAppointmentDateDTO? = ChangeAppointmentDateDTO(
        acceptableDate = null,
        modeOfVisit = ""
    ),
    val showChangeAppointmentDate: Boolean = false,
    var loading: Boolean = false,
    val showViewAppointmentDateChanged: Boolean = false,
)
