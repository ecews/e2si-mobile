package org.ecews.e2si.features.e2si_forms.data.remote.dto

import java.time.LocalDate

data class ConsultationDTO(
    val id: Int?,
    val actualConsultationDate: LocalDate?,
    val dateOfNextScheduledConsultation: LocalDate?,
    val diagnosis: String,
    val treatmentGiven: String,
    val rocOutcomeImmediate: String,
    val rocOutcomeOneMonth: String,
    val rocOutcomeSixMonths: String,
    val rocIntendedTreatmentDuration: Int?,
    val doctorName: String,
    val consultationRequestId: Int?,
    val prescription: String,
    val medicalNote: String,
    val nextConsultationRequired: Boolean,
    val referralRequired: Boolean,
    val referral: String,
)

fun convertCCDToCD(consultationCompletionDTO: ConsultationCompletionDTO): ConsultationDTO {
    return ConsultationDTO(
        id = consultationCompletionDTO.id,
        actualConsultationDate = consultationCompletionDTO.actualConsultationDate,
        dateOfNextScheduledConsultation = consultationCompletionDTO.dateOfNextScheduledConsultation,
        diagnosis = consultationCompletionDTO.diagnosis,
        treatmentGiven = consultationCompletionDTO.treatmentGiven,
        rocOutcomeImmediate = consultationCompletionDTO.rocOutcomeImmediate,
        rocOutcomeOneMonth = consultationCompletionDTO.rocOutcomeOneMonth,
        rocOutcomeSixMonths = consultationCompletionDTO.rocOutcomeSixMonths,
        rocIntendedTreatmentDuration = consultationCompletionDTO.rocIntendedTreatmentDuration,
        doctorName = consultationCompletionDTO.doctorName,
        consultationRequestId = consultationCompletionDTO.consultationRequestId,
        prescription = consultationCompletionDTO.prescription,
        medicalNote = consultationCompletionDTO.medicalNote,
        nextConsultationRequired = consultationCompletionDTO.nextConsultationRequired,
        referralRequired = consultationCompletionDTO.referralRequired,
        referral = consultationCompletionDTO.referral,
    )
}