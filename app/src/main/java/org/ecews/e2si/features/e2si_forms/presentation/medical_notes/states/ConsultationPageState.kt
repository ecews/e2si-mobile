package org.ecews.e2si.features.e2si_forms.presentation.medical_notes.states

import org.ecews.e2si.core.utils.Option
import org.ecews.e2si.features.e2si_forms.data.remote.dto.ConsultationDTO

data class ConsultationPageState(
    var consultationDTO: ConsultationDTO? = ConsultationDTO(
        actualConsultationDate = null,
        dateOfNextScheduledConsultation = null,
        diagnosis = "",
        treatmentGiven = "",
        rocOutcomeImmediate = "",
        rocOutcomeOneMonth = "",
        rocOutcomeSixMonths = "",
        rocIntendedTreatmentDuration = null,
        doctorName = "",
        consultationRequestId = null,
        prescription = "",
        medicalNote = "",
        nextConsultationRequired = false,
        referralRequired = false,
        referral = "",
        id = null,
    ),
    var appointmentId: Int? = null,
    var specializations: List<Option> = listOf(),
)