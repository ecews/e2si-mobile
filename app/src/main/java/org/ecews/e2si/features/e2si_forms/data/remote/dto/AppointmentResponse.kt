package org.ecews.e2si.features.e2si_forms.data.remote.dto

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable
import java.time.LocalDate

data class AppointmentResponse(
    @SerializedName("id") val id: Int,

    @SerializedName("doctorId") val doctorId: String,

    @SerializedName("lgaCode") val lgaCode: String,

    @SerializedName("facilityCode") val facilityCode: String,

    @SerializedName("uniqueId") val uniqueId: String,

    @SerializedName("clientInitials") val clientInitials: String,

    @SerializedName("age") val age: Int,

    @SerializedName("sex") val sex: String,

    @SerializedName("presentingComplaint") val presentingComplaint: String,

    @SerializedName("historyOfPresentingComplaint") val historyOfPresentingComplaint: String,

    @SerializedName("relevantPhysicalExaminationFindings") val relevantPhysicalExaminationFindings: String,

    @SerializedName("relevantInvestigationFindings") val relevantInvestigationFindings: String,

    @SerializedName("relevantPastMedicalHistory") val relevantPastMedicalHistory: String,

    @SerializedName("workingDiagnosis") val workingDiagnosis: String,

    @SerializedName("areaOfSpecialty") val areaOfSpecialty: String,

    @SerializedName("clientsAgreedDateOfVisit") val clientsAgreedDateOfVisit: LocalDate,

    @SerializedName("requestedBy") val requestedBy: String,

    @SerializedName("stateName") val stateName: String,

    @SerializedName("lgaName") val lgaName: String,

    @SerializedName("facilityName") val facilityName: String,

    @SerializedName("personUuid") val personUuid: String,

    @SerializedName("appointmentStatus") val appointmentStatus: String,

    @SerializedName("hospitalNumber") val hospitalNumber: String,

    @SerializedName("expertAcceptances") val expertAcceptances: List<ExpertAcceptanceDTO>,
    @SerializedName("consultationDateChangeRequested") val consultationDateChangeRequested: Boolean,
)

data class ExpertAcceptanceDTO(
    @SerializedName("id") val id: Int,
    @SerializedName("doctorId") val doctorId: String,
    @SerializedName("appointmentId") val appointmentId: Int?,
    @SerializedName("acceptableDate") val acceptableDate: LocalDate?,
    @SerializedName("modeOfVisit") val modeOfVisit: String,
)


