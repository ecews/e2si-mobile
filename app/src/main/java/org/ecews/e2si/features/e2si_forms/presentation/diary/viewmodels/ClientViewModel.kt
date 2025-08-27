package org.ecews.e2si.features.e2si_forms.presentation.diary.viewmodels

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import org.ecews.e2si.features.e2si_forms.domain.use_cases.client.ClientUseCases
import org.ecews.e2si.features.e2si_forms.presentation.diary.events.ClientEvents
import org.ecews.e2si.features.e2si_forms.presentation.diary.states.ClientState
import javax.inject.Inject

@HiltViewModel
class ClientViewModel @Inject constructor(
    private val clientUseCases: ClientUseCases,
    private val savedStateHandle: SavedStateHandle,
) : ViewModel() {

    private val _clientState = mutableStateOf<ClientState>(ClientState())
    val clientState : State<ClientState> = _clientState

    private var getStocksJob: Job? = null

    init {

    }

    fun onEvent (event: ClientEvents) {
        when(event) {
            is ClientEvents.GetClients -> {
                getClients()
            }
            is ClientEvents.CloseAddClient -> {
                _clientState.value = clientState.value.copy(openClient = false)
                savedStateHandle["openAddClient"] = clientState.value.openClient
            }
            is ClientEvents.CloseValidateClosingStock -> TODO()
            is ClientEvents.OpenAddClient -> {
                _clientState.value = clientState.value.copy(openClient = true)
                savedStateHandle["openAddClient"] = clientState.value.openClient
            }
            is ClientEvents.ValidateClosingClient -> TODO()
        }
    }

    private fun getClients() {
        getStocksJob?.cancel()
        getStocksJob = clientUseCases.getClients()
            .onEach { clients ->
                _clientState.value = clientState.value.copy(
                    clients = clients
                )
            }.launchIn(viewModelScope)
    }
}