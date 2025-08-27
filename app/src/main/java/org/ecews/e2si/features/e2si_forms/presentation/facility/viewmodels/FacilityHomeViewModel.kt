package org.ecews.e2si.features.e2si_forms.presentation.facility.viewmodels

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
import org.ecews.e2si.core.utils.ApplicationConfigs
import org.ecews.e2si.core.utils.PaginatedResponse
import org.ecews.e2si.core.utils.SharedPrefHelper
import org.ecews.e2si.features.e2si_forms.data.remote.dto.AppointmentResponse
import org.ecews.e2si.features.e2si_forms.domain.repositories.AppointmentRepository
import org.ecews.e2si.features.e2si_forms.domain.repositories.StatisticalRepository
import org.ecews.e2si.features.e2si_forms.presentation.facility.events.FacilityHomePageEvents
import org.ecews.e2si.features.e2si_forms.presentation.facility.states.FacilityHomePageStates
import org.ecews.e2si.features.e2si_forms.presentation.medical_notes.viewmodels.CreateConsultationVM.CreateConsultationUIEvents
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.Locale
import javax.inject.Inject

@HiltViewModel
class FacilityHomePageViewModel @Inject constructor(
    private val appointmentService: AppointmentRepository,
    private val sharedPrefHelper: SharedPrefHelper,
    private val statisticalRepository: StatisticalRepository,
    private val appointmentRepository: AppointmentRepository
) : ViewModel() {

    private var currentPagePending = 0
    private var totalPagesPending = 1

    private var currentPageFollowUp = 0
    private var totalPagesFollowUp = 1

    private var currentPageCompleted = 0
    private var totalPagesCompleted = 1
    private val pageSize = 10

    init {
        //getPendingAppointment()
        getTotalPatient()
        getTotalAppointmentPending()
        getTotalAppointmentScheduled()
    }

    private val _facilityHomePageState = mutableStateOf<FacilityHomePageStates>(FacilityHomePageStates())
    val facilityHomePageState: State<FacilityHomePageStates> = _facilityHomePageState

    private val facilityHomeViewUIEventChannel = Channel<FacilityHomeViewUIEvent>()
    val facilityHomeViewUIEvents = facilityHomeViewUIEventChannel.receiveAsFlow()

    fun onEvent(event: FacilityHomePageEvents){
        when(event){
            FacilityHomePageEvents.ClickAdd -> TODO()
            FacilityHomePageEvents.OpenSearch -> TODO()
            FacilityHomePageEvents.OpenSideMenu -> TODO()
            is FacilityHomePageEvents.FilterConsultation -> {
                _facilityHomePageState.value = facilityHomePageState.value.copy(consultationFilter = event.type)
                when (event.type) {
                    "Pending" -> {
                        currentPagePending = 0
                        totalPagesPending = 1
                        getPendingAppointment()
                    }
                    "Follow up" -> {
                        currentPageFollowUp = 0
                        totalPagesFollowUp = 1
                        getFollowUpAppointment()
                    }
                    "Completed" -> {
                        currentPageCompleted = 0
                        totalPagesCompleted = 1
                        getCompletedAppointment()
                    }
                }
            }

            is FacilityHomePageEvents.ShowExpertAppointmentDateChange -> {
                _facilityHomePageState.value = _facilityHomePageState.value.copy(showExpertAppointmentDateChanged = event.showExpertAppointmentDateChanged)
            }

            is FacilityHomePageEvents.UpdateExpertAcceptance -> {
                _facilityHomePageState.value = _facilityHomePageState.value.copy(listOfExpertAcceptances = event.expertAcceptanceList)
            }

            is FacilityHomePageEvents.AcceptAppointment -> {
                _facilityHomePageState.value = _facilityHomePageState.value.copy(id = event.id)
                val id = facilityHomePageState.value.id
                val statues = facilityHomePageState.value.status
                println("Status is ****** $statues")
                appointmentStatus(id, statues)
            }

            is FacilityHomePageEvents.UpdateStatus -> {
                _facilityHomePageState.value = _facilityHomePageState.value.copy(status = event.status)
            }
        }
    }

    private fun getPendingAppointment(){
        if (currentPagePending >= totalPagesPending) return
        CoroutineScope(Dispatchers.IO).launch {
            val call: Call<PaginatedResponse<AppointmentResponse>> = appointmentService
                .getPendingAppointments(currentPagePending, pageSize)
            val response = call.execute()
            if (response.isSuccessful){
                val body = response.body()
                val pendingAppointments = body?.content!!

                _facilityHomePageState.value = facilityHomePageState.value.copy(pendingAppointments = pendingAppointments)
                currentPagePending = body.number + 1
                totalPagesPending = body.totalPages
            }
        }
    }

    private fun getFollowUpAppointment(){
        if (currentPageFollowUp >= totalPagesFollowUp) return
        CoroutineScope(Dispatchers.IO).launch {
            val call: Call<PaginatedResponse<AppointmentResponse>> = appointmentService
                .getFollowUpAppointments(currentPageFollowUp, pageSize)
            val response = call.execute()
            if (response.isSuccessful){
                val body = response.body()
                val followUpAppointments = body?.content
                _facilityHomePageState.value = facilityHomePageState.value.copy(followUpAppointments = followUpAppointments!!)
                currentPageFollowUp = body.number + 1
                totalPagesFollowUp = body.totalPages
            }
        }
    }

    private fun getCompletedAppointment(){
        if (currentPageCompleted >= totalPagesCompleted) return
        CoroutineScope(Dispatchers.IO).launch {
            val call: Call<PaginatedResponse<AppointmentResponse>> = appointmentService
                .getFollowUpAppointments(currentPageCompleted, pageSize)
            val response = call.execute()
            if (response.isSuccessful){
                val body = response.body()
                val completedAppointments = body?.content
                _facilityHomePageState.value = facilityHomePageState.value.copy(completedAppointments = completedAppointments!!)
                currentPageCompleted = body.number + 1
                totalPagesCompleted = body.totalPages
            }
        }
    }

    private fun getTotalAppointmentScheduled(){
        val datimCode = sharedPrefHelper.getDatimCode()
        CoroutineScope(Dispatchers.IO).launch {
            val call = statisticalRepository.getTotalAppointmentScheduled(datimCode)
            val response = call.execute()
            if (response.isSuccessful){
                val count = response.body()
                _facilityHomePageState.value = facilityHomePageState.value.copy(
                    scheduledConsultationCount = count!!
                )
            } else {
                println("Error loading data ...")
            }
        }
    }

    private fun getTotalPatient(){
        val datimCode = sharedPrefHelper.getDatimCode()
        CoroutineScope(Dispatchers.IO).launch {
            val call = statisticalRepository.getTotalAppointmentScheduled(datimCode)
            val response = call.execute()
            if (response.isSuccessful){
                val count = response.body()
                _facilityHomePageState.value = facilityHomePageState.value.copy(
                    totalPatientCount = count!!
                )
            } else {
                println("Error loading data ...")
            }
        }
    }

    private fun getTotalAppointmentPending(){
        val datimCode = sharedPrefHelper.getDatimCode()
        CoroutineScope(Dispatchers.IO).launch {
            val call = statisticalRepository.getTotalAppointmentsPending(datimCode)
            val response = call.execute()
            if (response.isSuccessful){
                val count = response.body()
                _facilityHomePageState.value = facilityHomePageState.value.copy(
                    pendingCount = count!!
                )
            } else {
                println("Error loading data ...")
            }
        }
    }

    private fun appointmentStatus(id: Int, status: String) {
        CoroutineScope(Dispatchers.IO).launch {
            val call = appointmentRepository.appointmentStatus(id, status);
            val response = call.execute()
            if (response.isSuccessful){
                _facilityHomePageState.value = facilityHomePageState.value.copy(showExpertAppointmentDateChanged = false)
                facilityHomeViewUIEventChannel.send(FacilityHomeViewUIEvent.AppointmentAccepted)
                getPendingAppointment()

            }else {
                println("Error loading data ...")
            }
        }
    }

    sealed class FacilityHomeViewUIEvent(){
        data object AppointmentAccepted: FacilityHomeViewUIEvent()
    }

}