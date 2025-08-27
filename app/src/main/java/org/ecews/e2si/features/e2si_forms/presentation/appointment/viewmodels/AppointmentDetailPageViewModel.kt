package org.ecews.e2si.features.e2si_forms.presentation.appointment.viewmodels

import android.annotation.SuppressLint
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
import org.ecews.e2si.core.navigations.ExpertAcceptanceRoute
import org.ecews.e2si.features.e2si_forms.data.remote.dto.AppointmentResponse
import org.ecews.e2si.features.e2si_forms.data.remote.dto.ChangeAppointmentDateDTO
import org.ecews.e2si.features.e2si_forms.data.remote.dto.ConsultationResponse
import org.ecews.e2si.features.e2si_forms.data.remote.dto.ExpertAcceptanceDTO
import org.ecews.e2si.features.e2si_forms.domain.repositories.AppointmentRepository
import org.ecews.e2si.features.e2si_forms.domain.repositories.ConsultationRepository
import org.ecews.e2si.features.e2si_forms.domain.repositories.FollowUpRepository
import org.ecews.e2si.features.e2si_forms.presentation.appointment.events.AppointmentDetailEvents
import org.ecews.e2si.features.e2si_forms.presentation.appointment.events.ChangeAppointmentDateEvents
import org.ecews.e2si.features.e2si_forms.presentation.appointment.events.FollowUpEvents
import org.ecews.e2si.features.e2si_forms.presentation.appointment.states.AppointmentDetailsPageStates
import org.ecews.e2si.features.e2si_forms.presentation.appointment.viewmodels.AppointmentPageViewModel.CreateAppointmentUIEvents
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.time.LocalDate
import javax.inject.Inject

@HiltViewModel
class AppointmentDetailPageViewModel @Inject constructor(
    private val appointmentRepository: AppointmentRepository,
    private val consultationRepository: ConsultationRepository,
    private val followUpRepository: FollowUpRepository
) : ViewModel() {
    private val _appointmentDetailState = mutableStateOf<AppointmentDetailsPageStates>(AppointmentDetailsPageStates())
    val appointmentDetailState: State<AppointmentDetailsPageStates> = _appointmentDetailState

    private val appointmentDetailEventChannel = Channel<AppointmentDetailsUIEvent>()
    val appointmentDetailEvents = appointmentDetailEventChannel.receiveAsFlow()

    init {

    }

    fun onEvent(event: AppointmentDetailEvents){
        when(event){
            is AppointmentDetailEvents.SpecialistContent -> {
                _appointmentDetailState.value = appointmentDetailState
                    .value.copy(specialistContent = event.content)
            }
            is AppointmentDetailEvents.ShowFollowUpBottomSheet -> {
                _appointmentDetailState.value = appointmentDetailState.value.copy(
                    showFollowUpForm = event.showFollowUp
                )
            }
            is AppointmentDetailEvents.AcceptAppointment -> {
                _appointmentDetailState.value = appointmentDetailState.value.copy(loading = true)
                acceptAppointment(event.appointmentId, appointmentDetailState.value.changeAppointmentDate!!)
                _appointmentDetailState.value = appointmentDetailState.value.copy(loading = false)
            }

            is AppointmentDetailEvents.ShowChangeAppointmentDate -> {
                _appointmentDetailState.value = appointmentDetailState.value.copy(
                    showChangeAppointmentDate = event.showChangeAppointmentDate
                )
            }

            is AppointmentDetailEvents.IsAccepted -> {
                _appointmentDetailState.value = appointmentDetailState.value.copy(
                    isAccepted = event.isAccepted
                )
            }

            is AppointmentDetailEvents.ShowViewAppointmentDateChanged -> {
                _appointmentDetailState.value = appointmentDetailState.value
                    .copy(showViewAppointmentDateChanged = event.showViewAppointmentDateChanged)
            }
        }
    }

    fun onFollowUpEvent(event: FollowUpEvents){
        when(event){
            is FollowUpEvents.UpdateFollowUpDate -> {
                _appointmentDetailState.value = _appointmentDetailState.value.copy(
                    followUp = event.followUpDate?.let {
                        _appointmentDetailState.value.followUp?.copy(
                            followupDate = it
                        )
                    }
                )
            }
            is FollowUpEvents.UpdateMedicationStatus -> {
                _appointmentDetailState.value = _appointmentDetailState.value.copy(
                    followUp = _appointmentDetailState.value.followUp?.copy(
                        medicationStatus = event.medicationStatus
                    )
                )
            }
            is FollowUpEvents.UpdateWellnessStatus -> {
                println("Working well ************ ${event.wellnessStatus}")
                _appointmentDetailState.value = _appointmentDetailState.value.copy(
                    followUp = _appointmentDetailState.value.followUp?.copy(
                        wellnessStatus = event.wellnessStatus
                    )
                )
                println("Working well after ************ ${appointmentDetailState.value.followUp?.wellnessStatus}")
            }

            FollowUpEvents.SaveFollowUp -> {
                val consultationId = appointmentDetailState.value.consultationCompleted?.id
                _appointmentDetailState.value = appointmentDetailState.value.copy(
                    followUp = appointmentDetailState.value.followUp?.copy(
                        consultationCompleteId = consultationId!!
                    )
                )

                // Saving follow up
                val followUp = appointmentDetailState.value.followUp
                println("Follow up data is *********** $followUp")
                CoroutineScope(Dispatchers.IO).launch {
                    val call = followUpRepository.saveConsultationFollowUp(consultationCompleteId = consultationId!!, followUpDTO = followUp!!)
                    val response = call.execute()
                    if (response.isSuccessful){
                        _appointmentDetailState.value = appointmentDetailState.value.copy(
                            showFollowUpForm = false
                        )
                    } else {
                        println("Error saving follow up details")
                    }
                }
            }
        }
    }

    fun onChangeAppointmentDate(event: ChangeAppointmentDateEvents) {
        when(event){
            is ChangeAppointmentDateEvents.UpdateAcceptanceDate -> {
                _appointmentDetailState.value = _appointmentDetailState.value.copy(
                    changeAppointmentDate = event.acceptanceDate.let {
                        _appointmentDetailState.value.changeAppointmentDate?.copy(
                            acceptableDate = it
                        )
                    }
                )
            }
            is ChangeAppointmentDateEvents.UpdateModeOfVisit -> {
                _appointmentDetailState.value = _appointmentDetailState.value.copy(
                    changeAppointmentDate = event.modeOfVisit.let {
                        _appointmentDetailState.value.changeAppointmentDate?.copy(
                            modeOfVisit = it
                        )
                    }
                )
            }

            ChangeAppointmentDateEvents.SubmitRequest -> {
                acceptAppointment(
                    appointmentDetailState.value.appointment?.id!!,
                    appointmentDetailState.value.changeAppointmentDate!!
                )
            }
        }
    }

    @SuppressLint("NewApi")
    fun ExpertAcceptanceRoute.toExpertAcceptanceDTO(): ExpertAcceptanceDTO {
        return ExpertAcceptanceDTO(
            doctorId = this.doctorId,
            appointmentId = this.appointmentId,
            acceptableDate = LocalDate.parse(this.acceptableDate), // Parse the date string to LocalDate
            modeOfVisit = this.modeOfVisit,
            id = this.id
        )
    }

    fun getAppointment(id: Int){
        viewModelScope.launch {
            val call = appointmentRepository.getAppointment(id)
            call.enqueue(object: Callback<AppointmentResponse>{
                override fun onResponse(
                    call: Call<AppointmentResponse>,
                    response: Response<AppointmentResponse>
                ) {
                    if(response.isSuccessful){
                        val appointment = response.body()
                        println("Appointment is ****** $appointment")
                        if(appointment != null){
                            _appointmentDetailState.value = appointmentDetailState.value.copy(appointment = appointment)
                        }
                    }
                }
                override fun onFailure(call: Call<AppointmentResponse>, t: Throwable) {
                    TODO("Not yet implemented")
                }

            })
        }
    }

    fun getConsultationById(id: Int){
        CoroutineScope(Dispatchers.IO).launch {
            val call = consultationRepository.getConsultationById(id)
            val response = call.execute()
            if (response.isSuccessful){
                val consultationCompleted = response.body()
                // println("Completed consultation ************ $consultationCompleted")
                _appointmentDetailState.value = appointmentDetailState.value.copy(
                    consultationCompleted = consultationCompleted
                )
            }
        }
    }

    fun getConsultationByAppointmentId(appointmentId: Int){
        CoroutineScope(Dispatchers.IO).launch {
            val call = consultationRepository.getConsultationByAppointmentId(appointmentId)
            val response = call.execute()
            if(response.isSuccessful){
                val body = response.body()
                val consultationCompleted = body?.consultationCompletion
                _appointmentDetailState.value = appointmentDetailState.value.copy(
                    consultationCompleted = consultationCompleted
                )
                println("<<<<<<<<<<<< CC >>>>>>>>>>>>>>>> ${_appointmentDetailState.value.consultationCompleted}")
            } else{
                println("<<<<<<<< Error gettting data >>>>>>>>>>>")
            }
        }
    }

    private fun acceptAppointment(appointmentId: Int, changeAppointmentDateDTO: ChangeAppointmentDateDTO){
        _appointmentDetailState.value = appointmentDetailState.value.copy(loading = true)
        val call = appointmentRepository.acceptAppointment(appointmentId, changeAppointmentDateDTO)
        CoroutineScope(Dispatchers.IO).launch {
            val response = call.execute()
            if (response.isSuccessful){
                _appointmentDetailState.value = appointmentDetailState.value.copy(loading = false)
                appointmentDetailEventChannel.send(AppointmentDetailsUIEvent.ChangeAppointmentDate)

                /* Setting loading state to false */
                _appointmentDetailState.value = appointmentDetailState.value.copy(showChangeAppointmentDate = false)

                // Setting values saved after changing appointment date
                _appointmentDetailState.value = _appointmentDetailState.value
                    .copy(changeAppointmentDate = _appointmentDetailState.value.changeAppointmentDate?.copy(modeOfVisit = ""))
                _appointmentDetailState.value = _appointmentDetailState.value
                    .copy(changeAppointmentDate = _appointmentDetailState.value.changeAppointmentDate?.copy(acceptableDate = null))
            }else{
                _appointmentDetailState.value = appointmentDetailState.value.copy(loading = false)
                println("Error accepting appointment")
                // notificationEventChannel.send(NotificationUIEvents.AppointmentAcceptedError)
            }
        }
    }

    sealed class AppointmentDetailsUIEvent(){
        data object AppointmentAccepted: AppointmentDetailsUIEvent()
        data object ChangeAppointmentDate: AppointmentDetailsUIEvent()
    }
}