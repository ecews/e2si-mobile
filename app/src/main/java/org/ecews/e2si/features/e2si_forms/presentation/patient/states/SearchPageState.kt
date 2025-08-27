package org.ecews.e2si.features.e2si_forms.presentation.patient.states

import org.ecews.e2si.features.e2si_forms.data.remote.dto.PatientResponse

data class SearchPageState (
    var search: String = "",
    var patients: List<PatientResponse> = listOf(),
    var loading: Boolean = false
)