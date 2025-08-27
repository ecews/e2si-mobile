package org.ecews.e2si.features.e2si_forms.presentation.specialist.events

sealed class SpecialistHomeEvents {
    data class ChangeConsultationAction(val action: String): SpecialistHomeEvents()
}
