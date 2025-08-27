package org.ecews.e2si.features.e2si_forms.presentation.appointment.states

import org.ecews.e2si.core.utils.Option
import org.ecews.e2si.features.e2si_forms.data.remote.dto.AppointmentDTO
import org.ecews.e2si.features.e2si_forms.data.remote.dto.AreaOfSpecializationResponse
import org.ecews.e2si.features.e2si_forms.data.remote.dto.PatientResponse
import java.time.LocalDate

data class AppointmentPageState(
    var patient: PatientResponse? = null,
    var specializations: List<Option>? = null,
    var appointmentDTO: AppointmentDTO? = null,
    val presentingComplaint: String = "",
    var historyOfPresentingComplaint: String = "",
    val relevantPhysicalExaminationFindings: String = "",
    val relevantInvestigationFindings: String = "",
    val relevantPastMedicalHistory: String = "",
    val workingDiagnosis: String = "",
    val areaOfSpecialty: String = "",
    val clientsAgreedDateOfVisit: LocalDate? = null,
    val requestedBy: String = "",
    val stateName: String = "",
    val lgaName: String = "",
    val uniqueId: String? = "",
    val hospitalNumber: String = "",
    val personUuid: String = "",
    val facilityName: String = "",
    val sex: String = "",
    val age: Int? = null,
    val id: Int? = null,
    val isSaveButtonClicked: Boolean = false,
    val savingSuccessful: Boolean = false
)

data class AppointmentState(
    var appointmentDTO: AppointmentDTO? = null,
)