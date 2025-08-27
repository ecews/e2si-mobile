package org.ecews.e2si.features.e2si_forms.presentation.patient.viewmodels

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import org.ecews.e2si.features.e2si_forms.data.remote.dto.PatientResponse
import org.ecews.e2si.features.e2si_forms.data.source.PatientService
import org.ecews.e2si.features.e2si_forms.presentation.appointment.states.AppointmentPageState
import org.ecews.e2si.features.e2si_forms.presentation.patient.states.BiographyStates
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import javax.inject.Inject

@HiltViewModel
class BiographyViewModel @Inject constructor(
    private val patientService: PatientService
) : ViewModel(){

    private val _biographyState = mutableStateOf<BiographyStates>(BiographyStates())
    val biographyState: State<BiographyStates> = _biographyState


}