package org.ecews.e2si.features.e2si_forms.presentation.medical_notes.viewmodels

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.beust.klaxon.Klaxon
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import org.ecews.e2si.core.utils.convertToOptions
import org.ecews.e2si.features.e2si_forms.data.remote.dto.AreaOfSpecializationResponse
import org.ecews.e2si.features.e2si_forms.data.remote.dto.ConsultationDTO
import org.ecews.e2si.features.e2si_forms.data.remote.dto.convertCCDToCD
import org.ecews.e2si.features.e2si_forms.domain.repositories.AppointmentRepository
import org.ecews.e2si.features.e2si_forms.domain.repositories.ConsultationRepository
import org.ecews.e2si.features.e2si_forms.presentation.appointment.viewmodels.AppointmentPageViewModel
import org.ecews.e2si.features.e2si_forms.presentation.medical_notes.events.CreateConsultationEvents
import org.ecews.e2si.features.e2si_forms.presentation.medical_notes.states.ConsultationPageState
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import javax.inject.Inject

@HiltViewModel
class CreateConsultationVM @Inject constructor(
    private val consultationRepository: ConsultationRepository,
    private val appointmentRepository: AppointmentRepository
) : ViewModel() {
    private val _consultationState = mutableStateOf<ConsultationPageState>(ConsultationPageState())
    val consultationState: State<ConsultationPageState> = _consultationState

    private val createConsultationEventChannel = Channel<CreateConsultationUIEvents>()
    val createConsultationEvents = createConsultationEventChannel.receiveAsFlow()

    init {
        getSpecializations()
    }

    fun onEvent(event: CreateConsultationEvents){
        when(event){
            CreateConsultationEvents.SaveConsultation -> {
                CoroutineScope(Dispatchers.IO).launch {
                    if(consultationState.value.consultationDTO?.id == null){
                        saveConsultation(consultationState.value.consultationDTO!!)
                    }else{
                        updateConsultation(consultationState.value.consultationDTO!!)
                    }
                }
            }
            is CreateConsultationEvents.UpdateActualConsultationDate -> {
                _consultationState.value = _consultationState.value.copy(
                    consultationDTO = _consultationState.value.consultationDTO?.copy(
                        actualConsultationDate = event.date!!
                    )
                )
            }
            is CreateConsultationEvents.UpdateConsultationRequestId -> {
                _consultationState.value = _consultationState.value.copy(
                    consultationDTO = _consultationState.value.consultationDTO?.copy(
                        consultationRequestId = event.consultationRequestId
                    )
                )
            }
            is CreateConsultationEvents.UpdateDateOfNextScheduledConsultation -> {
                _consultationState.value = _consultationState.value.copy(
                    consultationDTO = _consultationState.value.consultationDTO?.copy(
                        dateOfNextScheduledConsultation = event.date!!
                    )
                )
            }
            is CreateConsultationEvents.UpdateDiagnosis -> {
                _consultationState.value = _consultationState.value.copy(
                    consultationDTO = _consultationState.value.consultationDTO?.copy(
                        diagnosis = event.diagnosis
                    )
                )
                println("Diagnosis value *************** ${_consultationState.value.consultationDTO?.diagnosis}")
            }
            is CreateConsultationEvents.UpdateDoctorName -> {
                _consultationState.value = _consultationState.value.copy(
                    consultationDTO = _consultationState.value.consultationDTO?.copy(
                        doctorName = event.doctorName
                    )
                )
            }
            is CreateConsultationEvents.UpdateNextConsultationRequired -> {
                _consultationState.value = _consultationState.value.copy(
                    consultationDTO = _consultationState.value.consultationDTO?.copy(
                        nextConsultationRequired = event.followupRequired == "Yes"
                    )
                )
            }
            is CreateConsultationEvents.UpdateMedicalNote -> {
                _consultationState.value = _consultationState.value.copy(
                    consultationDTO = _consultationState.value.consultationDTO?.copy(
                        medicalNote = event.medicalNote
                    )
                )
            }
            is CreateConsultationEvents.UpdatePrescription -> {
                _consultationState.value = _consultationState.value.copy(
                    consultationDTO = _consultationState.value.consultationDTO?.copy(
                        prescription = event.prescription
                    )
                )
            }
            is CreateConsultationEvents.UpdateReferralRequired -> {
                _consultationState.value = _consultationState.value.copy(
                    consultationDTO = _consultationState.value.consultationDTO?.copy(
                        referralRequired = event.referralRequired == "Yes"
                    )
                )
            }
            is CreateConsultationEvents.UpdateRocIntendedTreatmentDuration -> {
                val duration = event.rocIntendedTreatmentDuration.toInt() ?: null;
                _consultationState.value = _consultationState.value.copy(
                    consultationDTO = _consultationState.value.consultationDTO?.copy(
                        rocIntendedTreatmentDuration = duration
                    )
                )
            }
            is CreateConsultationEvents.UpdateRocOutcomeImmediate -> {
                _consultationState.value = _consultationState.value.copy(
                    consultationDTO = _consultationState.value.consultationDTO?.copy(
                        rocOutcomeImmediate = event.rocOutcomeImmediate
                    )
                )
            }
            is CreateConsultationEvents.UpdateRocOutcomeOneMonth -> {
                _consultationState.value = _consultationState.value.copy(
                    consultationDTO = _consultationState.value.consultationDTO?.copy(
                        rocOutcomeOneMonth = event.rocOutcomeOneMonth
                    )
                )
            }
            is CreateConsultationEvents.UpdateRocOutcomeSixMonths -> {
                _consultationState.value = _consultationState.value.copy(
                    consultationDTO = _consultationState.value.consultationDTO?.copy(
                        rocOutcomeSixMonths = event.rocOutcomeSixMonths
                    )
                )
            }
            is CreateConsultationEvents.UpdateTreatmentGiven -> {
                _consultationState.value = _consultationState.value.copy(
                    consultationDTO = _consultationState.value.consultationDTO?.copy(
                        treatmentGiven = event.treatmentGiven
                    )
                )
            }

            is CreateConsultationEvents.UpdateReferral -> {
                _consultationState.value = _consultationState.value.copy(
                    consultationDTO = _consultationState.value.consultationDTO?.copy(
                        referral = event.referral
                    )
                )
            }
        }
    }

    private suspend fun saveConsultation(consultationDTO: ConsultationDTO){
        val appointmentId = _consultationState.value.appointmentId!!
        val call = consultationRepository.saveConsultation(consultationDTO, appointmentId)
        val response = call.execute()
        if (response.isSuccessful){
            createConsultationEventChannel.send(CreateConsultationUIEvents.ConsultationCreated)
        }else{
            println("<<< Error saving consultation >>>>")
        }
    }

    private suspend fun updateConsultation(consultationDTO: ConsultationDTO){
        val call = consultationRepository.updateConsultation(consultationDTO, consultationDTO.id)
        val response = call.execute()
        if (response.isSuccessful){
            createConsultationEventChannel.send(CreateConsultationUIEvents.ConsultationUpdated)
        }else{
            println("<<< Error updating consultation >>>>")
        }
    }

    fun setAppointmentId(appointmentId: Int){
        _consultationState.value = _consultationState.value.copy(
            appointmentId = appointmentId
        )
    }

    fun getConsultationById(id: Int){
        CoroutineScope(Dispatchers.IO).launch {
            val call = consultationRepository.getConsultationById(id)
            val response = call.execute()
            if (response.isSuccessful){
                val consultationCompleted = response.body()
                val consultationDTO = convertCCDToCD(consultationCompleted!!)
                _consultationState.value = _consultationState.value.copy(
                    consultationDTO = consultationDTO
                )
            }
        }
    }

    private fun getSpecializations(){
        CoroutineScope(Dispatchers.IO).launch{
            val call: Call<List<AreaOfSpecializationResponse>> = appointmentRepository.getAreaOfSpecialization()
            val response = call.execute()
            if (response.isSuccessful){
                val specializations = response.body()!!
                val options = convertToOptions(specializations)
                _consultationState.value = _consultationState.value.copy(specializations = options)
                println("Specializations *********** ${_consultationState.value.specializations}")
            }
        }
    }

    sealed class CreateConsultationUIEvents {
        data object ConsultationCreated: CreateConsultationUIEvents()
        data object ConsultationUpdated: CreateConsultationUIEvents()
    }

}