package org.ecews.e2si.features.e2si_forms.presentation.appointment.events

import org.ecews.e2si.features.e2si_forms.data.remote.dto.ExpertAcceptanceDTO
import java.time.LocalDate

sealed class AppointmentDetailEvents {
    data class SpecialistContent(val content: String) : AppointmentDetailEvents()
    data class ShowFollowUpBottomSheet(val showFollowUp: Boolean) : AppointmentDetailEvents()
    data class AcceptAppointment(val appointmentId: Int): AppointmentDetailEvents()
    data class ShowChangeAppointmentDate(val showChangeAppointmentDate: Boolean) : AppointmentDetailEvents()
    data class IsAccepted(val isAccepted: Boolean) : AppointmentDetailEvents()
    data class ShowViewAppointmentDateChanged(val showViewAppointmentDateChanged: Boolean) : AppointmentDetailEvents()
}

sealed class FollowUpEvents {
    data class UpdateWellnessStatus(val wellnessStatus: String): FollowUpEvents()
    data class UpdateMedicationStatus(val medicationStatus: String): FollowUpEvents()
    data class UpdateFollowUpDate(val followUpDate: LocalDate?): FollowUpEvents()
    data object SaveFollowUp: FollowUpEvents()
}

sealed class ChangeAppointmentDateEvents {
    data class UpdateAcceptanceDate(val acceptanceDate: LocalDate?): ChangeAppointmentDateEvents()
    data class UpdateModeOfVisit(val modeOfVisit: String): ChangeAppointmentDateEvents()
    data object SubmitRequest: ChangeAppointmentDateEvents()
}