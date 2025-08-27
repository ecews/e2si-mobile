package org.ecews.e2si.features.e2si_forms.presentation.patient.viewmodels

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.ecews.e2si.core.utils.ApplicationConfigs
import org.ecews.e2si.core.utils.PaginatedResponse
import org.ecews.e2si.core.utils.SharedPrefHelper
import org.ecews.e2si.features.e2si_forms.data.remote.dto.AppointmentResponse
import org.ecews.e2si.features.e2si_forms.data.remote.dto.PatientResponse
import org.ecews.e2si.features.e2si_forms.data.source.PatientService
import org.ecews.e2si.features.e2si_forms.presentation.patient.events.SearchPageEvents
import org.ecews.e2si.features.e2si_forms.presentation.patient.states.SearchPageState
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import javax.inject.Inject

@HiltViewModel
class SearchPageViewModel @Inject constructor(
    private val patientService: PatientService,
    private val sharedPrefHelper: SharedPrefHelper
): ViewModel(){
    private val _searchPageState = mutableStateOf<SearchPageState>(SearchPageState())
    val searchPageState : State<SearchPageState> = _searchPageState

    private var currentPageCompleted = 0
    private var totalPagesCompleted = 1
    private val pageSize = 10
    val datimCode = sharedPrefHelper.getDatimCode()!!

    init {
        searchForPatient(datimCode, "")
    }

    fun onEvent(event: SearchPageEvents){
        when(event){
            is SearchPageEvents.SearchChanged -> {
                _searchPageState.value = _searchPageState.value.copy(search = event.search,)
                searchForPatient(datimCode, _searchPageState.value.search)
            }
        }
    }

    private fun searchForPatient(datimCode: String, searchQuery: String){
        CoroutineScope(Dispatchers.IO).launch {
            _searchPageState.value = searchPageState.value.copy(loading = true)
            val call: Call<List<PatientResponse>> = patientService
                .getPatients(datimCode, searchQuery)
            val response = call.execute()
            if (response.isSuccessful){
                val patients: List<PatientResponse> = response.body() ?: emptyList()
                _searchPageState.value = searchPageState.value.copy(patients = patients)
                _searchPageState.value = searchPageState.value.copy(loading = false)
            } else {
                println("********* Error connecting to the server *********")
            }
        }
    }

}