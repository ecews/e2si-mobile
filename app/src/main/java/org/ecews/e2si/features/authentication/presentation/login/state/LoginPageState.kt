package org.ecews.e2si.features.authentication.presentation.login.state

data class LoginPageState(
    var username : String = "",
    var usernameError : String? = null,
    var password : String = "",
    var passwordError: String? = null,
    var showPassword: Boolean = false,
    var loading: Boolean = false,
    var roles: List<String> = listOf()

)
