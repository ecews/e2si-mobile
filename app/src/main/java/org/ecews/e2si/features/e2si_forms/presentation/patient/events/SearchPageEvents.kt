package org.ecews.e2si.features.e2si_forms.presentation.patient.events

sealed class SearchPageEvents {
    data class SearchChanged(var search: String) : SearchPageEvents()
}