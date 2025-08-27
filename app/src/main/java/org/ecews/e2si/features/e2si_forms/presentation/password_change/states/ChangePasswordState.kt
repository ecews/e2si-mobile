package org.ecews.e2si.features.e2si_forms.presentation.password_change.states

data class ChangePasswordState(
    val newPassword: String = "",
    var showPassword: Boolean = false,
)
