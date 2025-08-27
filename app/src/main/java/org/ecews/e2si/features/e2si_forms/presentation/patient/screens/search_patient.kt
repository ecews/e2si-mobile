package org.ecews.e2si.features.e2si_forms.presentation.patient.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import org.ecews.e2si.core.navigations.AppScreen
import org.ecews.e2si.core.presentation.components.composables.AppCircularIcon
import org.ecews.e2si.core.presentation.components.composables.AppTextField
import org.ecews.e2si.core.presentation.components.composables.E2SIAppBar
import org.ecews.e2si.core.presentation.components.composables.SearchResultListItemView
import org.ecews.e2si.features.e2si_forms.data.remote.dto.PatientResponse
import org.ecews.e2si.features.e2si_forms.presentation.patient.events.SearchPageEvents
import org.ecews.e2si.features.e2si_forms.presentation.patient.states.SearchPageState
import org.ecews.e2si.features.e2si_forms.presentation.patient.viewmodels.SearchPageViewModel
import org.ecews.e2si.ui.theme.E2SITheme

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter", "StateFlowValueCalledInComposition")
@Composable
fun SearchPatient (navController: NavController) {
    val searchPageViewModel: SearchPageViewModel = hiltViewModel()
    val state = searchPageViewModel.searchPageState.value
    Column (
        modifier = Modifier
            .fillMaxSize()
            .background(
                color = MaterialTheme.colorScheme.surface
            )
            .padding(start = 20.dp, end = 20.dp)
    ) {
        SearchPatientHeader(navController, state, searchPageViewModel)
        Spacer(modifier = Modifier.padding(top = 8.dp))

        if (state.loading){
            Box(
                modifier = Modifier
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(
                    color = MaterialTheme.colorScheme.onPrimary,
                    trackColor = MaterialTheme.colorScheme.onSurface,
                    strokeWidth = 3.dp,
                    modifier = Modifier.size(24.dp) // Adjust size as needed
                )
            }
        }else {
            LazyColumn {
                val patients: List<PatientResponse> = state.patients
                items(patients) {patient ->
                    SearchResultListItemView(patient){
                        println("Patient uuid ******* " + patient.personUuid)
                        navController.navigate(
                            AppScreen.Facility.CreateAppointment(
                                appointmentId = 0,
                                patientId = patient.personUuid
                            ))
                    }
                }
            }
        }

    }

}

@Composable
fun SearchPatientHeader (
    navController: NavController,
    state: SearchPageState,
    searchPageViewModel: SearchPageViewModel,
    ){
    Column {
        E2SIAppBar(
            navigationIcon = {
                AppCircularIcon(onClick = {
                    navController.popBackStack()
                }, icon = Icons.AutoMirrored.Filled.ArrowBack)
            },
            actions = {
            },
            appBarText = "Patients",
        )
        Box (
            modifier = Modifier
                .fillMaxWidth()
                .height(75.dp)
        ) {
            AppTextField(
                value = state.search,
                label = "",
                placeholder = "search",
                onValueChange = {
                   searchPageViewModel.onEvent(SearchPageEvents.SearchChanged(it))
                },
                trailingIcon = {
                    Icon(imageVector = Icons.Outlined.Search, contentDescription = null)
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text, imeAction = ImeAction.Next),
                errorStatus = false
            )
        }
        Box(
            modifier = Modifier.padding(top = 20.dp)
        ){
            Text(
                text = "All Patients",
                style = TextStyle(
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
            )
        }
    }
}


@Preview
@Composable
private fun PreviewSearchPatient() {
    val navController = rememberNavController()
    E2SITheme {
        SearchPatient(navController)
    }
}