package org.ecews.e2si.features.authentication.presentation.login.events

sealed class LoginPageEvent{
    data class UserNameChanged(var username: String) : LoginPageEvent()
    data class PasswordChanged(var password: String) : LoginPageEvent()

    data object LogIntButtonClicked: LoginPageEvent()
    data object RequestAccessClicked: LoginPageEvent()
    data class ShowPasswordClick(var showPassword: Boolean): LoginPageEvent()
    // data object RequestForUserProfile: LoginPageEvent();
}
