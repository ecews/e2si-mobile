package org.ecews.e2si.features.e2si_forms.presentation.medical_notes.events

import java.time.LocalDate

sealed class CreateConsultationEvents {
    data class UpdateActualConsultationDate(val date: LocalDate?) : CreateConsultationEvents()
    data class UpdateDateOfNextScheduledConsultation(val date: LocalDate?) : CreateConsultationEvents()
    data class UpdateDiagnosis(val diagnosis: String) : CreateConsultationEvents()
    data class UpdateTreatmentGiven(val treatmentGiven: String) : CreateConsultationEvents()
    data class UpdateRocOutcomeImmediate(val rocOutcomeImmediate: String) : CreateConsultationEvents()
    data class UpdateRocOutcomeOneMonth(val rocOutcomeOneMonth: String) : CreateConsultationEvents()
    data class UpdateRocOutcomeSixMonths(val rocOutcomeSixMonths: String) : CreateConsultationEvents()
    data class UpdateRocIntendedTreatmentDuration(val rocIntendedTreatmentDuration: String) : CreateConsultationEvents()
    data class UpdateDoctorName(val doctorName: String) : CreateConsultationEvents()
    data class UpdateConsultationRequestId(val consultationRequestId: Int) : CreateConsultationEvents()
    data class UpdatePrescription(val prescription: String) : CreateConsultationEvents()
    data class UpdateMedicalNote(val medicalNote: String) : CreateConsultationEvents()
    data class UpdateNextConsultationRequired(val followupRequired: String) : CreateConsultationEvents()
    data class UpdateReferralRequired(val referralRequired: String) : CreateConsultationEvents()
    data class UpdateReferral(val referral: String) : CreateConsultationEvents()
    data object SaveConsultation : CreateConsultationEvents()
}