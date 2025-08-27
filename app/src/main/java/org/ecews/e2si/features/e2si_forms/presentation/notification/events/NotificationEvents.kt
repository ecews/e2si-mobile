package org.ecews.e2si.features.e2si_forms.presentation.notification.events

sealed class NotificationEvents {
    data class AcceptAppointment(val appointmentId: Int): NotificationEvents()
}