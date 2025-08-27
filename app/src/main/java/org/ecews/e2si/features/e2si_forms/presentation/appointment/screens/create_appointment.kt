package org.ecews.e2si.features.e2si_forms.presentation.appointment.screens

import android.os.Build
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import org.ecews.e2si.core.presentation.components.composables.AppDropDown
import org.ecews.e2si.core.presentation.components.composables.AppTextField
import org.ecews.e2si.core.presentation.components.composables.DateField
import org.ecews.e2si.core.presentation.components.composables.E2SIAppBar
import org.ecews.e2si.features.e2si_forms.data.remote.dto.PatientResponse
import org.ecews.e2si.features.e2si_forms.presentation.appointment.events.AppointmentPageEvent
import org.ecews.e2si.features.e2si_forms.presentation.appointment.viewmodels.AppointmentPageViewModel
import org.ecews.e2si.features.e2si_forms.presentation.patient.screens.PatientBioData
import org.ecews.e2si.ui.theme.E2SITheme
import java.time.LocalDate
import androidx.compose.ui.platform.LocalContext
import kotlinx.coroutines.launch
import org.ecews.e2si.core.navigations.Screens
import org.ecews.e2si.core.presentation.components.composables.AppCircularIcon

val maxLines: Int = 10

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun CreateScheduleScreen (
    navController: NavController,
    patientId: String,
    appointmentId: Int
    // patientResponse: PatientResponse
){
    val appointmentViewModel: AppointmentPageViewModel = hiltViewModel()
    val state = appointmentViewModel.appointmentPageState.value
    val lazyColumnState = rememberLazyListState()
    val scope = rememberCoroutineScope()
    val context = LocalContext.current
    LaunchedEffect(patientId, appointmentId, context) {
        appointmentViewModel.getPatientProfile(patientId)
        if (appointmentId != 0){
            appointmentViewModel.getAppointment(appointmentId)
        }
        launch {
            appointmentViewModel.createAppointmentEvents.collect{event->
                when (event) {
                    is AppointmentPageViewModel.CreateAppointmentUIEvents.AppointmentCreated -> {
                        Toast.makeText(
                            context, "Appointment created successfully",
                            Toast.LENGTH_SHORT
                        ).show()
                        navController.navigate(Screens.FacilityHome.route)
                    }

                    is AppointmentPageViewModel.CreateAppointmentUIEvents.AppointmentUpdated -> {
                        Toast.makeText(
                            context, "Appointment updated successfully",
                            Toast.LENGTH_SHORT
                        ).show()
                        navController.navigate(Screens.FacilityHome.route)
                    }
                }
            }
        }
    }
    Column (
        modifier = Modifier
            .fillMaxSize()
            .background(
                color = MaterialTheme.colorScheme.surface
            )
            .padding(start = 20.dp, end = 20.dp)
            // .verticalScroll(rememberScrollState())
    ) {
        val hidePatientProfile by remember {
            derivedStateOf {
                lazyColumnState.firstVisibleItemIndex > 1
            }
        }

        E2SIAppBar(
            navigationIcon = {
                AppCircularIcon(onClick = {
                    navController.popBackStack()
                }, icon = Icons.AutoMirrored.Filled.ArrowBack)
            },
            appBarText = "Create Schedule",
            actions = {}
        )
        Spacer(modifier = Modifier.padding(top = 10.dp))
        AnimatedVisibility(
            visible = !hidePatientProfile,
            enter = fadeIn(initialAlpha = 4f),
            exit = fadeOut()
        ) {
            state.patient?.let { PatientBioData(patientId) }
        }
        /*if (!hidePatientProfile){
            state.patient?.let { PatientBioData(it) }
        }*/
        LazyColumn (
            state = lazyColumnState
        ) {
            item{
                Spacer(modifier = Modifier.padding(top=15.dp))
                PresentingComplaint(appointmentViewModel)
            }
            item{
                Spacer(modifier = Modifier.padding(top=15.dp))
                HistoryOfPresentComplaint(appointmentViewModel)
            }
            item{
                Spacer(modifier = Modifier.padding(top=15.dp))
                RelevantPhysicalExaminationFindings(appointmentViewModel)
            }
            item{
                Spacer(modifier = Modifier.padding(top=15.dp))
                RelevantInvestigationFindings(appointmentViewModel)
            }
            item{
                Spacer(modifier = Modifier.padding(top=15.dp))
                PastMedicalHistory(appointmentViewModel)
            }
            item{
                Spacer(modifier = Modifier.padding(top=15.dp))
                WorkingDiagnosis(appointmentViewModel)
            }
            item{
                Spacer(modifier = Modifier.padding(top=15.dp))
                AreaOfSpecialty(appointmentViewModel)
            }
            item{
                Spacer(modifier = Modifier.padding(top=15.dp))
                ClientAgreedDateOfVisit(appointmentViewModel)
            }
            item{
                Spacer(modifier = Modifier.padding(top=15.dp))
                RequestedBy(appointmentViewModel)
            }
            item{
                Spacer(modifier = Modifier.padding(top=15.dp))
                SaveAppointmentButton(appointmentViewModel)
            }
        }
    }
}


@Composable
fun PresentingComplaint(appointmentPageViewModel: AppointmentPageViewModel) {
    AppTextField(
        value = appointmentPageViewModel.appointmentPageState.value.presentingComplaint,
        label = "Presenting Complaint",
        placeholder = "Your complaint",
        onValueChange = {
            appointmentPageViewModel.onEvent(AppointmentPageEvent.UpdatePresentingComplaint(it))
        },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text, imeAction = ImeAction.Next),
        errorStatus = false,
        maxLines = maxLines
    )
}

@Composable
fun HistoryOfPresentComplaint(appointmentPageViewModel: AppointmentPageViewModel) {
    AppTextField(
        value = appointmentPageViewModel.appointmentPageState.value.historyOfPresentingComplaint,
        label = "History of Presenting Complaint",
        placeholder = "Your complaint",
        onValueChange = {
            appointmentPageViewModel.onEvent(AppointmentPageEvent.UpdateHistoryOfPresentingComplaint(it))
        },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text, imeAction = ImeAction.Next),
        errorStatus = false,
        maxLines = maxLines
    )
}

@Composable
fun RelevantPhysicalExaminationFindings(appointmentPageViewModel: AppointmentPageViewModel) {
    AppTextField(
        value = appointmentPageViewModel.appointmentPageState.value.relevantPhysicalExaminationFindings,
        label = "Relevant Physical Examination Findings",
        placeholder = "Your findings",
        onValueChange = {
            appointmentPageViewModel.onEvent(AppointmentPageEvent.UpdatePhysicalExaminationFindings(it))
        },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text, imeAction = ImeAction.Next),
        errorStatus = false,
        maxLines = maxLines
    )
}

@Composable
fun RelevantInvestigationFindings(appointmentPageViewModel: AppointmentPageViewModel) {
    AppTextField(
        value = appointmentPageViewModel.appointmentPageState.value.relevantInvestigationFindings,
        label = "Relevant Investigation Findings",
        placeholder = "Your findings",
        onValueChange = {
            appointmentPageViewModel.onEvent(AppointmentPageEvent.UpdateInvestigationFindings(it))
        },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text, imeAction = ImeAction.Next),
        errorStatus = false,
        maxLines = maxLines
    )
}

@Composable
fun PastMedicalHistory(appointmentPageViewModel: AppointmentPageViewModel) {
    AppTextField(
        value = appointmentPageViewModel.appointmentPageState.value.relevantPastMedicalHistory,
        label = "Past Medical History (BP, TB, DM, VL ART Regimen and others)",
        placeholder = "Your history",
        onValueChange = {
            appointmentPageViewModel.onEvent(AppointmentPageEvent.UpdatePastMedicalHistory(it))
        },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text, imeAction = ImeAction.Next),
        errorStatus = false,
        maxLines = maxLines
    )
}

@Composable
fun WorkingDiagnosis(appointmentPageViewModel: AppointmentPageViewModel) {
    AppTextField(
        value = appointmentPageViewModel.appointmentPageState.value.workingDiagnosis,
        label = "Working Diagnosis",
        placeholder = "Your diagnosis",
        onValueChange = {
            appointmentPageViewModel.onEvent(AppointmentPageEvent.UpdateWorkingDiagnosis(it))
        },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text, imeAction = ImeAction.Next),
        errorStatus = false,
        maxLines = maxLines
    )
}

@Composable
fun RequestedBy(appointmentPageViewModel: AppointmentPageViewModel) {
    AppTextField(
        value = appointmentPageViewModel.appointmentPageState.value.requestedBy,
        label = "Requested By",
        placeholder = "Who?",
        onValueChange = {
            appointmentPageViewModel.onEvent(AppointmentPageEvent.UpdateRequestedBy(it))
        },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text, imeAction = ImeAction.Next),
        errorStatus = false,
        maxLines = maxLines
    )
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun ClientAgreedDateOfVisit (appointmentPageViewModel: AppointmentPageViewModel) {
    val date = appointmentPageViewModel.appointmentPageState.value.clientsAgreedDateOfVisit
    DateField(
        value = date?.toString() ?: "", //state.vaccineStockDate,
        label = "Clients Agreed Date of Visit by E2SI",
        placeholder = "Choose Agreed Date of Visit",
        dateValidator = {
            it.isEqual(LocalDate.now()) || it.isAfter(LocalDate.now())
        },
        onDateChange = {
            appointmentPageViewModel.onEvent(AppointmentPageEvent.UpdateClientsAgreedDateOfVisit(it))
        },
        onClear = {
            appointmentPageViewModel.onEvent(AppointmentPageEvent.UpdateClientsAgreedDateOfVisit(null))
        }
    )
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AreaOfSpecialty(appointmentPageViewModel: AppointmentPageViewModel){
    val specializations = appointmentPageViewModel.appointmentPageState.value.specializations

    // Safeguard against null specializations
    val items = specializations ?: emptyList()
    AppDropDown(
        selectedKey = appointmentPageViewModel.appointmentPageState.value.areaOfSpecialty,
        label = "Area of Specialty",
        placeholder = "Select area",
        items = items,
        onValueChange = {
            appointmentPageViewModel.onEvent(AppointmentPageEvent.UpdateAreaOfSpecialty(it))
        }
    )
}

@Composable
fun SaveAppointmentButton (
    appointmentPageViewModel: AppointmentPageViewModel,
){
    val isSaveButtonClicked = appointmentPageViewModel.appointmentPageState.value.isSaveButtonClicked
    Box (
        modifier = Modifier
            .padding(bottom = 20.dp)
            .fillMaxWidth()
            .height(60.dp)
    ) {
        OutlinedButton(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.surface),
            shape = RoundedCornerShape(8.dp),
            onClick = {
                appointmentPageViewModel.onEvent(AppointmentPageEvent.SaveAppointment)
            },
            border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary),
            colors = ButtonColors(
                contentColor = MaterialTheme.colorScheme.surface,
                containerColor = MaterialTheme.colorScheme.primary,
                disabledContentColor = MaterialTheme.colorScheme.inverseOnSurface,
                disabledContainerColor = MaterialTheme.colorScheme.onTertiaryContainer
            ),
            enabled = !isSaveButtonClicked
        ) {
            if(!isSaveButtonClicked) Text(text = "SAVE")
            if(isSaveButtonClicked) CircularProgressIndicator()
        }
    }
}

@Preview
@Composable
private fun PreviewCreateScheduleScreen() {
    E2SITheme {
        val navController = rememberNavController()
        val patientResponse: PatientResponse? = null
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            if (patientResponse != null) {
                CreateScheduleScreen(navController, "urriirorr", 1)
            }
        }
    }
}