package org.ecews.e2si.features.authentication.presentation.login.viewmodels

import android.annotation.SuppressLint
import android.content.SharedPreferences
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import org.ecews.e2si.core.utils.ApplicationConfigs
import org.ecews.e2si.core.utils.SharedPrefHelper
import org.ecews.e2si.features.authentication.data.remote.dto.AuthenticationResponse
import org.ecews.e2si.features.authentication.data.source.KeycloakApiService
import org.ecews.e2si.features.authentication.domain.use_cases.AccountUseCases
import org.ecews.e2si.features.authentication.presentation.login.events.LoginPageEvent
import org.ecews.e2si.features.authentication.presentation.login.state.LoginPageState
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import javax.inject.Inject

@HiltViewModel
class LoginPageViewModel @Inject constructor(
    private val accountUseCases: AccountUseCases,
    private val keycloakApiService: KeycloakApiService,
    private val sharedPrefHelper: SharedPrefHelper
) : ViewModel() {

    // private val TAG = LoginPageViewModel::class.simpleName

    private val _loginPageState = mutableStateOf<LoginPageState>(LoginPageState())
    val loginPageState : State<LoginPageState> = _loginPageState

    // You can use ShareFlow instead of Channel if multiple screens are subcribe to this view model
    private val validationEventChannel = Channel<LoginUIEvent>()
    val validationEvents = validationEventChannel.receiveAsFlow()

    init {
        val savedUsername = sharedPrefHelper.getSavedUsername()
        val savedPassword = sharedPrefHelper.getSavedPassword()

        _loginPageState.value = _loginPageState.value.copy(
            username = savedUsername ?: "",
            password = savedPassword ?: ""
        )
    }

    @SuppressLint("CommitPrefEdits")
    fun onEvent(event: LoginPageEvent){
        when(event){
            is LoginPageEvent.UserNameChanged -> {
                _loginPageState.value = loginPageState.value.copy(username = event.username)
            }
            is LoginPageEvent.PasswordChanged -> {
                _loginPageState.value = loginPageState.value.copy(password = event.password)
            }
            is LoginPageEvent.LogIntButtonClicked -> {
                //validator()
                _loginPageState.value = loginPageState.value.copy(loading = true)
                viewModelScope.launch {
                    try {
                        val response = keycloakApiService.login(
                            username = _loginPageState.value.username,
                            password = _loginPageState.value.password
                        )

                        if (response.isSuccessful) {
                            println("RESPONSE ****** " + response.body())
                            _loginPageState.value = loginPageState.value.copy(loading = false)
                            response.body()?.let {
                                // Save sensitive credentials securely
                                sharedPrefHelper.saveCredentials(
                                    username = loginPageState.value.username,
                                    password = loginPageState.value.password
                                )

                                sharedPrefHelper.saveSessionData(it)
                                _loginPageState.value = _loginPageState.value.copy(roles = it.roles)
                            }
                            if (_loginPageState.value.roles.isNotEmpty()) {
                                if (_loginPageState.value.roles.contains("FACILITY_ADMIN")) {
                                    sharedPrefHelper.saveIsSpecialist(false)
                                    validationEventChannel.send(LoginUIEvent.NavigateToFacilityHome)
                                } else {
                                    sharedPrefHelper.saveIsSpecialist(true)
                                    validationEventChannel.send(LoginUIEvent.NavigateToSpecialistHome)
                                }
                            }
                        } else {
                            println("ERROR ***** " + response.body())
                            _loginPageState.value = loginPageState.value.copy(loading = false)
                            validationEventChannel.send(LoginUIEvent.LoginError("Error during login (check username or password)"))
                        }

                    } catch (e: Exception) {
                        // Handle exceptions, such as network errors
                        println("Error ****** ${e.message}")
                    }
                }
            }
            // Final switch
            is LoginPageEvent.RequestAccessClicked -> {

            }
            is LoginPageEvent.ShowPasswordClick -> {
                _loginPageState.value = loginPageState.value.copy(showPassword = !loginPageState.value.showPassword)
            }
        }
    }

    private fun login(){
        validator()
    }

    private fun validator () {
        val usernameResult = accountUseCases.validateUserName
            .execute(username = _loginPageState.value.username)
        val passwordResult = accountUseCases.validatePassword
            .execute(password = _loginPageState.value.password)

        val hasError = listOf(usernameResult, passwordResult)
            .any { !it.successful }

        if(hasError) {
            _loginPageState.value = loginPageState.value.copy(
                usernameError = usernameResult.errorMessage,
                passwordError = passwordResult.errorMessage
            )
            return
        }

    }

    sealed class LoginUIEvent {
        data class LoginError(val errorMessage: String): LoginUIEvent()
        data object NavigateToFacilityHome: LoginUIEvent()
        // data object ValidationError: ValidationEvent()
        data object NavigateToSpecialistHome: LoginUIEvent()
    }
}