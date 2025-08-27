package org.ecews.e2si.features.e2si_forms.presentation.specialist.viewmodels

import android.content.Context
import android.content.SharedPreferences
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.ecews.e2si.core.utils.ApplicationConfigs
import org.ecews.e2si.core.utils.SharedPrefHelper
import org.ecews.e2si.features.e2si_forms.data.remote.dto.ConsultationResponse
import org.ecews.e2si.features.e2si_forms.domain.repositories.AppointmentRepository
import org.ecews.e2si.features.e2si_forms.domain.repositories.ConsultationRepository
import org.ecews.e2si.features.e2si_forms.domain.repositories.StatisticalRepository
import org.ecews.e2si.features.e2si_forms.presentation.specialist.events.SpecialistHomeEvents
import org.ecews.e2si.features.e2si_forms.presentation.specialist.states.SpecialistHomeStates
import java.util.Locale
import javax.inject.Inject

@HiltViewModel
class SpecialHomeViewModel @Inject constructor(
    private val appointmentRepository: AppointmentRepository,
    private val consultationRepository: ConsultationRepository,
    private val sharedPrefHelper: SharedPrefHelper,
    private val statisticalRepository: StatisticalRepository
) : ViewModel() {

    //val sharedPreferences: SharedPreferences = context.getSharedPreferences(ApplicationConfigs.PREF_NAME, Context.MODE_PRIVATE)

    private var currentPage = 0
    private var totalPages = 1
    private val pageSize = 10

    private val _specialistHomeVMState = mutableStateOf(SpecialistHomeStates())
    val specialistHomeVMState: State<SpecialistHomeStates> = _specialistHomeVMState

    init {
        getTotalPatient()
        getTotalAppointmentPendingForDoctor()
    }

    fun onEvent(event: SpecialistHomeEvents){
        when(event){
            is SpecialistHomeEvents.ChangeConsultationAction -> {
                _specialistHomeVMState.value = specialistHomeVMState.value.copy(
                    consultationAction = event.action
                )
            }
        }
    }

    fun getSpecialistScheduleConsultations(){
        val call = appointmentRepository.getScheduledSpecialistConsultation()
        CoroutineScope(Dispatchers.IO).launch {
            val response = call.execute()
            if (response.isSuccessful) {
                val consultations = response.body()
                _specialistHomeVMState.value = specialistHomeVMState.value.copy(
                    scheduledConsultations = consultations!!
                )
                println("Size of consultations ******** ${consultations.size}")
            }else{
                println("<<<<<<<<<< Could not get data >>>>>>>>>>>>>")
            }
        }
    }

    fun getExpertsPassedConsultations(){
        CoroutineScope(Dispatchers.IO).launch {
            val call = consultationRepository.getExpertsPassedConsultation(currentPage, pageSize)
            val response = call.execute()
            if (response.isSuccessful){
                val body = response.body()
                val consultationHistory: List<ConsultationResponse> = body?.content ?: listOf()
                _specialistHomeVMState.value = specialistHomeVMState.value.copy(
                    consultationHistory = consultationHistory
                )
            }
        }
    }

    private fun getTotalPatient(){
        CoroutineScope(Dispatchers.IO).launch{
            val call = statisticalRepository.getTotalPatients(null)
            val response = call.execute()
            if (response.isSuccessful){
                val count = response.body()
                _specialistHomeVMState.value = specialistHomeVMState.value.copy(
                    totalPatient = count!!
                )
            } else{
                println("Error in fetching data")
            }
        }
    }

    private fun getTotalAppointmentPendingForDoctor(){
        CoroutineScope(Dispatchers.IO).launch {
            val call = statisticalRepository.getTotalAppointmentsPendingForDoctor(null)
            val response = call.execute()
            if (response.isSuccessful){
                val count = response.body()
                _specialistHomeVMState.value = specialistHomeVMState.value.copy(
                    pendingForDoctor = count!!
                )
            }else{
                println("Error in fetching data")
            }
        }
    }
}