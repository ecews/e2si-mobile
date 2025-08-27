package org.ecews.e2si.features.e2si_forms.presentation.sidebar.viewmodels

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
import org.ecews.e2si.core.utils.ApplicationConfigs
import org.ecews.e2si.core.utils.SharedPrefHelper
import org.ecews.e2si.features.authentication.data.source.AccountRepository
import org.ecews.e2si.features.authentication.data.source.KeycloakApiService
import org.ecews.e2si.features.e2si_forms.presentation.sidebar.events.SideDrawerEvent
import org.ecews.e2si.features.e2si_forms.presentation.sidebar.states.SideDrawerState
import java.util.Locale
import javax.inject.Inject

@HiltViewModel
class SideDrawerVM @Inject constructor(
    private val sharedPrefHelper: SharedPrefHelper,
    private val accountRepository: AccountRepository
): ViewModel() {

    private val _sideDrawerVMState = mutableStateOf(SideDrawerState())
    val sideDrawerVMState: State<SideDrawerState> = _sideDrawerVMState

    private val sideDrawerChannel = Channel<SideDrawerUIEvent>()
    val sideDrawerEvents = sideDrawerChannel.receiveAsFlow()

    init {
        getUserNames()
    }

    fun onEvent(event: SideDrawerEvent){
        when(event){
            SideDrawerEvent.Logout -> logout()
        }
    }

    private fun getUserNames(){
        val names = sharedPrefHelper.getUsername()
        val capitalizedString = names?.split(" ")?.joinToString(" ") { it ->
            it.replaceFirstChar {
                if (it.isLowerCase()) it.titlecase(
                    Locale.ROOT
                ) else it.toString()
            }
        }
        _sideDrawerVMState.value = capitalizedString?.let {
            _sideDrawerVMState.value.copy(
                userName = it
            )
        }!!
    }

    private fun logout(){
        CoroutineScope(Dispatchers.IO).launch {
            val call = accountRepository.logout()
            val response = call.execute()
            if(response.isSuccessful){
                sharedPrefHelper.removeSessionData()
                // Switch to the Main thread before notifying the UI
                withContext(Dispatchers.Main) {
                    sideDrawerChannel.send(SideDrawerUIEvent.LogoutSuccessful)
                }
            }
        }
    }

    sealed class SideDrawerUIEvent {
        data object LogoutSuccessful: SideDrawerUIEvent()
    }
}