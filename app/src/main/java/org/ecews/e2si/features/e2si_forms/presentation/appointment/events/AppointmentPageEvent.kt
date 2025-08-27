package org.ecews.e2si.features.e2si_forms.presentation.appointment.events

import java.time.LocalDate

sealed class AppointmentPageEvent {
    data class UpdatePresentingComplaint(val presentingComplaint: String) : AppointmentPageEvent()
    data class UpdateHistoryOfPresentingComplaint(val history: String) : AppointmentPageEvent()
    data class UpdatePhysicalExaminationFindings(val findings: String) : AppointmentPageEvent()
    data class UpdateInvestigationFindings(val findings: String) : AppointmentPageEvent()
    data class UpdatePastMedicalHistory(val history: String) : AppointmentPageEvent()
    data class UpdateWorkingDiagnosis(val diagnosis: String) : AppointmentPageEvent()
    data class UpdateAreaOfSpecialty(val specialty: String) : AppointmentPageEvent()
    data class UpdateClientsAgreedDateOfVisit(val date: LocalDate?) : AppointmentPageEvent()
    data class UpdateRequestedBy(val requestedBy: String) : AppointmentPageEvent()
    data class UpdateStateName(val stateName: String) : AppointmentPageEvent()
    data class UpdateLgaName(val lgaName: String) : AppointmentPageEvent()
    data object SaveAppointment: AppointmentPageEvent()
}