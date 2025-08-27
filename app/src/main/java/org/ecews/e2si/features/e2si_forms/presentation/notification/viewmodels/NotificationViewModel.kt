package org.ecews.e2si.features.e2si_forms.presentation.notification.viewmodels

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.ecews.e2si.features.e2si_forms.data.remote.dto.AppointmentResponse
import org.ecews.e2si.features.e2si_forms.domain.repositories.AppointmentRepository
import org.ecews.e2si.features.e2si_forms.presentation.appointment.viewmodels.AppointmentPageViewModel
import org.ecews.e2si.features.e2si_forms.presentation.notification.events.NotificationEvents
import org.ecews.e2si.features.e2si_forms.presentation.notification.states.NotificationStates
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import javax.inject.Inject

@HiltViewModel
class NotificationViewModel @Inject constructor(
    private val appointmentRepository: AppointmentRepository
) : ViewModel() {
    private val _notificationStates = mutableStateOf<NotificationStates> (NotificationStates())
    val notificationStates : State<NotificationStates> = _notificationStates

    private val notificationEventChannel = Channel<NotificationViewModel.NotificationUIEvents>()
    val notificationEvents = notificationEventChannel.receiveAsFlow()

    init {
        getAppointmentNotification()
    }

    fun onEvent(event: NotificationEvents){
        when(event){
            is NotificationEvents.AcceptAppointment -> {
                // acceptAppointment(event.appointmentId)
            }
        }
    }

    private fun getAppointmentNotification(){
        val call = appointmentRepository.getSpecialAppointmentNotifications()
        CoroutineScope(Dispatchers.IO).launch {
            val response = call.execute()
            if (response.isSuccessful){
                val appointments = response.body()
                _notificationStates.value = notificationStates.value.copy(appointmentNotifications = appointments!!)
            } else{
                println("We had network issues make the request ****")
            }
        }
    }

    /*private fun acceptAppointment(appointmentId: Int){
        val call = appointmentRepository.acceptAppointment(appointmentId, )
        CoroutineScope(Dispatchers.IO).launch {
            val response = call.execute()
            if (response.isSuccessful){
                notificationEventChannel.send(NotificationUIEvents.AppointmentAccepted)
                getAppointmentNotification()
            }else{
                notificationEventChannel.send(NotificationUIEvents.AppointmentAcceptedError)
            }
        }
    }*/
    sealed class NotificationUIEvents{
        data object AppointmentAccepted: NotificationUIEvents()
        data object AppointmentAcceptedError: NotificationUIEvents()
    }
}
