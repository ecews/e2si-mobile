package org.ecews.e2si.features.e2si_forms.presentation.patient.events

sealed class PatientBioDataEvents(){
    data class OpenAndCloseDetail(var stateValue: Boolean): PatientBioDataEvents()
}