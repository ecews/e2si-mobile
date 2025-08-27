package org.ecews.e2si.features.e2si_forms.data.remote.dto

import java.time.LocalDate
import com.google.gson.annotations.SerializedName

data class AppointmentDTO(
    val id: Int? = null,

    val lgaCode: String,

    val facilityCode: String,

    val uniqueId: String,

    val clientInitials: String,

    val age: Int,

    val sex: String,

    val presentingComplaint: String,

    val historyOfPresentingComplaint: String,

    val relevantPhysicalExaminationFindings: String,

    val relevantInvestigationFindings: String,

    val relevantPastMedicalHistory: String,

    val workingDiagnosis: String,

    val areaOfSpecialty: String,

    val clientsAgreedDateOfVisit: LocalDate,

    val requestedBy: String,

    val stateName: String,

    val lgaName: String,

    val facilityName: String,

    val personUuid: String,

    val hospitalNumber: String

)
