package org.ecews.e2si.features.e2si_forms.data.remote.dto

import com.google.gson.annotations.SerializedName
import java.time.LocalDate
data class ConsultationResponse (
    @SerializedName("consultationCompletion") val consultationCompletion: ConsultationCompletionDTO,
    @SerializedName("patientDetailDto") val patientDetailDto : PatientDetailsDTO
)

data class ConsultationCompletionDTO(
    @SerializedName("id") val id: Int,

    @SerializedName("actualConsultationDate") val actualConsultationDate: LocalDate,

    @SerializedName("dateOfNextScheduledConsultation") val dateOfNextScheduledConsultation: LocalDate,

    @SerializedName("diagnosis") val diagnosis: String,

    @SerializedName("treatmentGiven") val treatmentGiven: String,

    @SerializedName("rocOutcomeImmediate") val rocOutcomeImmediate: String,

    @SerializedName("rocOutcomeOneMonth") val rocOutcomeOneMonth: String,

    @SerializedName("rocOutcomeSixMonths") val rocOutcomeSixMonths: String,

    @SerializedName("rocIntendedTreatmentDuration") val rocIntendedTreatmentDuration: Int,

    @SerializedName("doctorName") val doctorName: String,

    @SerializedName("consultationRequestId") val consultationRequestId: Int,

    @SerializedName("prescription") val prescription: String,

    @SerializedName("medicalNote") val medicalNote: String,

    @SerializedName("nextConsultationRequired") val nextConsultationRequired: Boolean,

    @SerializedName("referralRequired") val referralRequired: Boolean,

    @SerializedName("referral") val referral: String
)

data class PatientDetailsDTO(
    @SerializedName("personUuid") val personUuid: String,
    @SerializedName("hospitalNumber") val hospitalNumber: String,
    @SerializedName("uniqueId") val uniqueId: String,
    @SerializedName("sex") val sex: String
)