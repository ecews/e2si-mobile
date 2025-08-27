package org.ecews.e2si.features.e2si_forms.presentation.password_change.viewmodels

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.ecews.e2si.features.authentication.data.source.AccountRepository
import org.ecews.e2si.features.authentication.data.source.KeycloakApiService
import org.ecews.e2si.features.e2si_forms.presentation.password_change.states.ChangePasswordState
import org.ecews.e2si.features.e2si_forms.presentation.password_change.events.ChangePasswordEvent
import javax.inject.Inject

@HiltViewModel
class ChangePasswordVM @Inject constructor(
    private val accountRepository: AccountRepository
): ViewModel() {

    private val _changePasswordVMState = mutableStateOf(ChangePasswordState())
    val changePasswordVMState: State<ChangePasswordState> = _changePasswordVMState

    private val changePasswordChannel = Channel<ChangePasswordUIEvent>()
    val changePasswordEvents = changePasswordChannel.receiveAsFlow()

    fun onEvent(event: ChangePasswordEvent){
        when(event){
            is ChangePasswordEvent.ClickChangePassword -> {
                val newPassword = _changePasswordVMState.value.newPassword
                changePassword(newPassword=newPassword)
            }
            is ChangePasswordEvent.UpdateNewPassword -> {
                _changePasswordVMState.value = _changePasswordVMState.value.copy(newPassword = event.newPassword)
            }
            is ChangePasswordEvent.ShowPasswordClick -> {
                _changePasswordVMState.value = changePasswordVMState.value.copy(showPassword = !changePasswordVMState.value.showPassword)
            }
        }
    }

    private fun changePassword (newPassword: String){
        CoroutineScope(Dispatchers.IO).launch {
            val call = accountRepository.passwordChange(newPassword)
            val response = call.execute()
            if(response.isSuccessful){
                withContext(Dispatchers.Main) {
                    changePasswordChannel.send(ChangePasswordUIEvent.PasswordChange)
                }
            }else {
                println("Error changing password !!")
            }
        }
    }

    sealed class ChangePasswordUIEvent{
        data object PasswordChange: ChangePasswordUIEvent()
    }
}

