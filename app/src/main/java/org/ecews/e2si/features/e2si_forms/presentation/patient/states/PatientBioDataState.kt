package org.ecews.e2si.features.e2si_forms.presentation.patient.states

import org.ecews.e2si.features.e2si_forms.data.remote.dto.PatientResponse

data class PatientBioDataState(
    val openAndClose: Boolean = false,
    var patient: PatientResponse? = null,
)