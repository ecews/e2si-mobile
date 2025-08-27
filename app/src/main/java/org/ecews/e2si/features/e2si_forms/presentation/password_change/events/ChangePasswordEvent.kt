package org.ecews.e2si.features.e2si_forms.presentation.password_change.events

sealed class ChangePasswordEvent {
    data class UpdateNewPassword(val newPassword: String): ChangePasswordEvent()
    data object ClickChangePassword: ChangePasswordEvent()
    data class ShowPasswordClick(var showPassword: Boolean): ChangePasswordEvent()
}