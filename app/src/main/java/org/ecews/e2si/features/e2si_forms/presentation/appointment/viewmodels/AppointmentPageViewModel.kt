package org.ecews.e2si.features.e2si_forms.presentation.appointment.viewmodels

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import org.ecews.e2si.features.e2si_forms.data.remote.dto.PatientResponse
import org.ecews.e2si.features.e2si_forms.data.source.PatientService
import org.ecews.e2si.features.e2si_forms.presentation.appointment.states.AppointmentPageState
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import javax.inject.Inject
import androidx.compose.runtime.State
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import org.ecews.e2si.core.utils.convertToOptions
import org.ecews.e2si.features.e2si_forms.data.remote.dto.AppointmentDTO
import org.ecews.e2si.features.e2si_forms.data.remote.dto.AppointmentResponse
import org.ecews.e2si.features.e2si_forms.data.remote.dto.AreaOfSpecializationResponse
import org.ecews.e2si.features.e2si_forms.domain.repositories.AppointmentRepository
import org.ecews.e2si.features.e2si_forms.presentation.appointment.events.AppointmentPageEvent
import org.ecews.e2si.features.e2si_forms.presentation.appointment.events.FollowUpEvents
import org.ecews.e2si.features.e2si_forms.presentation.notification.viewmodels.NotificationViewModel.NotificationUIEvents

@HiltViewModel
class AppointmentPageViewModel @Inject constructor(
    private val patientService: PatientService,
    private val appointmentRepository: AppointmentRepository
) : ViewModel (){
    private val _appointmentState = mutableStateOf<AppointmentPageState>(AppointmentPageState())
    val appointmentPageState: State<AppointmentPageState> = _appointmentState

    private val createAppointmentEventChannel = Channel<CreateAppointmentUIEvents>()
    val createAppointmentEvents = createAppointmentEventChannel.receiveAsFlow()

    init {
        getSpecializations()
    }

    fun onEvent(event: AppointmentPageEvent){
        when(event){
            is AppointmentPageEvent.UpdatePresentingComplaint -> {
                _appointmentState.value = appointmentPageState.value.copy(presentingComplaint = event.presentingComplaint)
            }
            is AppointmentPageEvent.UpdateHistoryOfPresentingComplaint -> {
                _appointmentState.value = appointmentPageState.value.copy(historyOfPresentingComplaint = event.history)
            }
            is AppointmentPageEvent.UpdatePhysicalExaminationFindings -> {
                _appointmentState.value = appointmentPageState.value.copy(relevantPhysicalExaminationFindings = event.findings)
            }
            is AppointmentPageEvent.UpdateInvestigationFindings -> {
                _appointmentState.value = appointmentPageState.value.copy(relevantInvestigationFindings = event.findings)
            }
            is AppointmentPageEvent.UpdatePastMedicalHistory -> {
                _appointmentState.value = appointmentPageState.value.copy(relevantPastMedicalHistory = event.history)
            }
            is AppointmentPageEvent.UpdateWorkingDiagnosis -> {
                _appointmentState.value = appointmentPageState.value.copy(workingDiagnosis = event.diagnosis)
            }
            is AppointmentPageEvent.UpdateAreaOfSpecialty -> {
                _appointmentState.value = appointmentPageState.value.copy(areaOfSpecialty = event.specialty)
            }
            is AppointmentPageEvent.UpdateClientsAgreedDateOfVisit -> {
                _appointmentState.value = appointmentPageState.value.copy(clientsAgreedDateOfVisit = event.date)
            }
            is AppointmentPageEvent.UpdateRequestedBy -> {
                _appointmentState.value = appointmentPageState.value.copy(requestedBy = event.requestedBy)
            }
            is AppointmentPageEvent.UpdateStateName -> {
                _appointmentState.value = appointmentPageState.value.copy(stateName = event.stateName)
            }
            is AppointmentPageEvent.UpdateLgaName -> {
                _appointmentState.value = appointmentPageState.value.copy(lgaName = event.lgaName)
            }
            is AppointmentPageEvent.SaveAppointment -> {
                _appointmentState.value = appointmentPageState.value.copy(isSaveButtonClicked = true)
                viewModelScope.launch {
                    val appointment = AppointmentDTO(
                        id = appointmentPageState.value.id,
                        lgaCode = _appointmentState.value.lgaName,
                        facilityCode = _appointmentState.value.facilityName,
                        uniqueId = _appointmentState.value.uniqueId ?: "",
                        clientInitials = "",
                        age = _appointmentState.value.age!!,
                        sex = _appointmentState.value.sex,
                        presentingComplaint = _appointmentState.value.presentingComplaint,
                        historyOfPresentingComplaint = _appointmentState.value.historyOfPresentingComplaint,
                        relevantPhysicalExaminationFindings = _appointmentState.value.relevantPhysicalExaminationFindings,
                        relevantInvestigationFindings = _appointmentState.value.relevantInvestigationFindings,
                        relevantPastMedicalHistory = _appointmentState.value.relevantPastMedicalHistory,
                        workingDiagnosis = _appointmentState.value.workingDiagnosis,
                        areaOfSpecialty = _appointmentState.value.areaOfSpecialty,
                        clientsAgreedDateOfVisit = _appointmentState.value.clientsAgreedDateOfVisit!!,
                        requestedBy = _appointmentState.value.requestedBy,
                        stateName = _appointmentState.value.stateName,
                        lgaName = _appointmentState.value.lgaName,
                        facilityName = _appointmentState.value.facilityName,
                        personUuid =  _appointmentState.value.personUuid,
                        hospitalNumber = _appointmentState.value.hospitalNumber
                    )
                    println("Appointment sent is $appointment")
                    if (appointment.id == null){
                        createAppointment(appointment)
                    }else {
                        updateAppointment(appointment.id, appointment)
                    }
                }
            }

        }
    }

    fun createAppointment(appointmentDTO: AppointmentDTO) {
        CoroutineScope(Dispatchers.IO).launch {
            val call = appointmentRepository.createAppointment(appointmentDTO)
            val response = call.execute()
            if (response.isSuccessful){
                createAppointmentEventChannel.send(CreateAppointmentUIEvents.AppointmentCreated)

            }else{
                println("******** Error creating appointment ********")
            }
        }
    }

    fun updateAppointment(appointmentId: Int, appointmentDTO: AppointmentDTO){
        CoroutineScope(Dispatchers.IO).launch {
            val call = appointmentRepository.updateAppointment(appointmentId, appointmentDTO)
            val response = call.execute()
            if(response.isSuccessful){
                createAppointmentEventChannel.send(CreateAppointmentUIEvents.AppointmentUpdated)
            }else {
                println("******** Error updating appointment ********")
            }
        }
    }

    fun getPatientProfile(patientId: String) {
        viewModelScope.launch {
            val call: Call<PatientResponse> = patientService.getPatientProfile(patientId)
            call.enqueue(object : Callback<PatientResponse> {
                override fun onResponse(
                    call: Call<PatientResponse>,
                    response: Response<PatientResponse>
                ) {
                    if(response.isSuccessful){
                        val patient: PatientResponse? = response.body()
                        _appointmentState.value = patient?.let { appointmentPageState.value.copy(patient = it) }!!
                        _appointmentState.value = appointmentPageState.value.copy(lgaName = patient.lgaName)
                        _appointmentState.value = appointmentPageState.value.copy(stateName = patient.stateName)
                        _appointmentState.value = appointmentPageState.value.copy(hospitalNumber = patient.hospitalNumber)
                        _appointmentState.value = appointmentPageState.value.copy(uniqueId = patient.uniqueId)
                        _appointmentState.value = appointmentPageState.value.copy(facilityName = patient.facilityName)
                        _appointmentState.value = appointmentPageState.value.copy(sex = patient.gender)
                        _appointmentState.value = appointmentPageState.value.copy(age = patient.age)
                        _appointmentState.value = appointmentPageState.value.copy(personUuid = patient.personUuid)

                        // println("Patient size ****** $patient")
                    }
                }
                override fun onFailure(call: Call<PatientResponse>, t: Throwable) {
                    println("Failed to make request ....$t")
                }

            })
        }
    }

    private fun getSpecializations(){
        viewModelScope.launch {
            val call: Call<List<AreaOfSpecializationResponse>> = appointmentRepository.getAreaOfSpecialization()
            call.enqueue(object : Callback<List<AreaOfSpecializationResponse>>{
                override fun onResponse(
                    call: Call<List<AreaOfSpecializationResponse>>,
                    response: Response<List<AreaOfSpecializationResponse>>
                ) {
                    if (response.isSuccessful){
                        val specializations : List<AreaOfSpecializationResponse>? = response.body()
                        if (specializations != null){
                            val options = convertToOptions(specializations)
                            _appointmentState.value = appointmentPageState.value.copy(specializations = options)
                            println("Specializations *********** ${_appointmentState.value.specializations}")
                        }else{
                            println("Specializations response body is null")
                        }
                    }else{
                        println("Error in response: ${response.errorBody()?.string()}")
                    }
                }

                override fun onFailure(call: Call<List<AreaOfSpecializationResponse>>, t: Throwable) {
                    println("Error retrieving result ***** ${t.message}")
                }

            })
        }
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
                            _appointmentState.value = appointmentPageState.value.copy(presentingComplaint = appointment.presentingComplaint)
                            _appointmentState.value = appointmentPageState.value.copy(historyOfPresentingComplaint = appointment.historyOfPresentingComplaint)
                            _appointmentState.value = appointmentPageState.value.copy(relevantPhysicalExaminationFindings = appointment.relevantPhysicalExaminationFindings)
                            _appointmentState.value = appointmentPageState.value.copy(relevantInvestigationFindings = appointment.relevantInvestigationFindings)
                            _appointmentState.value = appointmentPageState.value.copy(relevantPastMedicalHistory = appointment.relevantPastMedicalHistory)
                            _appointmentState.value = appointmentPageState.value.copy(workingDiagnosis = appointment.workingDiagnosis)
                            _appointmentState.value = appointmentPageState.value.copy(areaOfSpecialty = appointment.areaOfSpecialty)
                            _appointmentState.value = appointmentPageState.value.copy(clientsAgreedDateOfVisit = appointment.clientsAgreedDateOfVisit)
                            _appointmentState.value = appointmentPageState.value.copy(requestedBy = appointment.requestedBy)
                            _appointmentState.value = appointmentPageState.value.copy(stateName = appointment.stateName)
                            _appointmentState.value = appointmentPageState.value.copy(lgaName = appointment.lgaName)
                            _appointmentState.value = appointmentPageState.value.copy(id = appointment.id)
                            _appointmentState.value = appointmentPageState.value.copy(id = appointment.id)
                        }
                        println("Appointment updated is ****** ${appointmentPageState.value}")
                    }
                }
                override fun onFailure(call: Call<AppointmentResponse>, t: Throwable) {
                    TODO("Not yet implemented")
                }
            })
        }
    }

    sealed class CreateAppointmentUIEvents {
        data object AppointmentCreated: CreateAppointmentUIEvents()
        data object AppointmentUpdated: CreateAppointmentUIEvents()
    }
}
