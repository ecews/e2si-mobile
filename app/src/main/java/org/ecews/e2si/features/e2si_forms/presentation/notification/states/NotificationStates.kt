package org.ecews.e2si.features.e2si_forms.presentation.notification.states

import org.ecews.e2si.features.e2si_forms.data.remote.dto.AppointmentResponse

data class NotificationStates(
    val appointmentNotifications: List<AppointmentResponse> = listOf()
)
