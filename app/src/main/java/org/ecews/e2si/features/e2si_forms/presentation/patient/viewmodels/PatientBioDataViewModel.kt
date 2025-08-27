package org.ecews.e2si.features.e2si_forms.presentation.patient.viewmodels

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import androidx.compose.runtime.State
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import org.ecews.e2si.features.e2si_forms.data.remote.dto.PatientResponse
import org.ecews.e2si.features.e2si_forms.data.source.PatientService
import org.ecews.e2si.features.e2si_forms.presentation.patient.events.PatientBioDataEvents
import org.ecews.e2si.features.e2si_forms.presentation.patient.states.PatientBioDataState
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

@HiltViewModel
class PatientBioDataViewModel @Inject constructor(
    private val patientService: PatientService
) : ViewModel() {
    private val _patientBDState = mutableStateOf<PatientBioDataState>(PatientBioDataState())
    val patientBDState : State<PatientBioDataState> = _patientBDState
    init {

    }
    fun onEvent (event: PatientBioDataEvents) {
        when(event){
            is PatientBioDataEvents.OpenAndCloseDetail -> {
                _patientBDState.value = patientBDState.value.copy(openAndClose = event.stateValue)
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
                        _patientBDState.value = patient?.let { patientBDState.value.copy(patient = it) }!!
                    }
                }
                override fun onFailure(call: Call<PatientResponse>, t: Throwable) {
                    println("Failed to make request ....$t")
                }

            })
        }
    }
}