package org.ecews.e2si.features.e2si_forms.presentation.facility.events

import org.ecews.e2si.features.e2si_forms.data.remote.dto.ExpertAcceptanceDTO

sealed class FacilityHomePageEvents {
    data object OpenSearch: FacilityHomePageEvents()
    data object OpenSideMenu: FacilityHomePageEvents()
    data object ClickAdd: FacilityHomePageEvents()
    data class FilterConsultation(val type: String): FacilityHomePageEvents()
    data class ShowExpertAppointmentDateChange(val showExpertAppointmentDateChanged: Boolean) : FacilityHomePageEvents()
    data class UpdateExpertAcceptance(val expertAcceptanceList: List<ExpertAcceptanceDTO>) : FacilityHomePageEvents()
    data class AcceptAppointment (val id: Int) : FacilityHomePageEvents()
    data class UpdateStatus(val status: String) : FacilityHomePageEvents()
}