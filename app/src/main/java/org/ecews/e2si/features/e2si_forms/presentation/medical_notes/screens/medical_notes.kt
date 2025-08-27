package org.ecews.e2si.features.e2si_forms.presentation.medical_notes.screens

import android.os.Build
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.launch
import org.ecews.e2si.core.presentation.components.composables.AppCircularIcon
import org.ecews.e2si.core.presentation.components.composables.AppDropDown
import org.ecews.e2si.core.presentation.components.composables.AppTextField
import org.ecews.e2si.core.presentation.components.composables.DateField
import org.ecews.e2si.core.presentation.components.composables.E2SIAppBar
import org.ecews.e2si.core.presentation.components.composables.RadioButtonGroup
import org.ecews.e2si.core.utils.referrals
import org.ecews.e2si.core.utils.yesNoOptions
import org.ecews.e2si.features.e2si_forms.presentation.appointment.events.AppointmentPageEvent
import org.ecews.e2si.features.e2si_forms.presentation.appointment.screens.maxLines
import org.ecews.e2si.features.e2si_forms.presentation.medical_notes.events.CreateConsultationEvents
import org.ecews.e2si.features.e2si_forms.presentation.medical_notes.viewmodels.CreateConsultationVM
import org.ecews.e2si.features.e2si_forms.presentation.patient.screens.PatientBioData
import org.ecews.e2si.ui.theme.E2SITheme
import java.time.LocalDate

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun MedicalNotes(
    patientId: String,
    appointmentId: Int,
    consultationId: Int,
    navHostController: NavHostController
){
    val consultationVM: CreateConsultationVM = hiltViewModel()
    val states = consultationVM.consultationState
    val scope = rememberCoroutineScope()
    val context = LocalContext.current
    LaunchedEffect(context, appointmentId, consultationId) {
        if(consultationId != 0) consultationVM.getConsultationById(consultationId)
        consultationVM.setAppointmentId(appointmentId)
        CreateConsultationEvents.UpdateConsultationRequestId(appointmentId)
        launch {
            consultationVM.createConsultationEvents.collect{event->
                when (event) {
                    is CreateConsultationVM.CreateConsultationUIEvents.ConsultationCreated -> {
                        Toast.makeText(context, "Appointment created successfully", Toast.LENGTH_LONG).show()
                        navHostController.popBackStack()
                    }
                    is CreateConsultationVM.CreateConsultationUIEvents.ConsultationUpdated -> {
                        Toast.makeText(context, "Record updated successfully", Toast.LENGTH_LONG).show()
                        navHostController.popBackStack()
                    }
                }
            }
        }
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = MaterialTheme.colorScheme.surface)
            .padding(20.dp),
    ) {
        E2SIAppBar(
            navigationIcon = {
               AppCircularIcon(onClick = {
                   navHostController.popBackStack()
               }, icon = Icons.AutoMirrored.Filled.ArrowBack)
            },
            appBarText = "Medicals Notes",
        )
        PatientBioData(patientId)
        LazyColumn {
            item {
                CurrentDate(consultationVM)
                Spacer(modifier = Modifier.padding(top = 10.dp))
            }
            item{
                Diagnosis(consultationVM)
                Spacer(modifier = Modifier.padding(top = 10.dp))
            }
            item{
                TreatmentGiven(consultationVM)
                Spacer(modifier = Modifier.padding(top = 10.dp))
            }
            item{
                OutcomeImmediate(consultationVM)
                Spacer(modifier = Modifier.padding(top = 10.dp))
            }
            item{
                OutcomeOneMonth(consultationVM)
                Spacer(modifier = Modifier.padding(top = 10.dp))
            }
            item{
                OutcomeSixMonths(consultationVM)
                Spacer(modifier = Modifier.padding(top = 10.dp))
            }
            item {
                TreatmentDuration(consultationVM)
                Spacer(modifier = Modifier.padding(top = 10.dp))
            }
            item{
                DoctorName(consultationVM)
                Spacer(modifier = Modifier.padding(top = 10.dp))
            }
            item{
                RequireNextConsultation(consultationVM)
                Spacer(modifier = Modifier.padding(top = 10.dp))
            }
            item{
                NextConsultationDate(consultationVM)
                Spacer(modifier = Modifier.padding(top = 10.dp))
            }
            item{
                RequireReferral(consultationVM)
                Spacer(modifier = Modifier.padding(top = 10.dp))
            }
            item{
                Referral(consultationVM)
                Spacer(modifier = Modifier.padding(top = 10.dp))
            }
            item{
                Prescription(consultationVM)
                Spacer(modifier = Modifier.padding(top = 10.dp))
            }
            item{
                Notes(consultationVM)
                Spacer(modifier = Modifier.padding(top = 20.dp))
            }
            item{
                SaveMedicalNote(consultationVM)
            }
        }

    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun CurrentDate(consultationVM: CreateConsultationVM) {
    val dateValue = consultationVM.consultationState.value.consultationDTO?.actualConsultationDate
    DateField(
        value = dateValue?.toString() ?: "",
        label = "Consultation Date",
        placeholder = "Choose Date",
        dateValidator = {
            (it.isAfter(LocalDate.of(2023, 1,1)) || it.isEqual(LocalDate.of(2023, 1,1))) &&
                    (it.isBefore(LocalDate.now()) || it.isEqual(LocalDate.now()))
        },
        onDateChange = {
            consultationVM.onEvent(CreateConsultationEvents.UpdateActualConsultationDate(it))
        },
        onClear = {
            consultationVM.onEvent(CreateConsultationEvents.UpdateActualConsultationDate(null))
        }
    )
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun NextConsultationDate(consultationVM: CreateConsultationVM) {
    val dateValue = consultationVM.consultationState.value.consultationDTO?.dateOfNextScheduledConsultation
    DateField(
        value = dateValue?.toString() ?: "",
        label = "Next Consultation Date (If yes)",
        placeholder = "Choose Date",
        dateValidator = {
            (it.isEqual(LocalDate.now()) || it.isAfter(LocalDate.now()))
        },
        onDateChange = {
            consultationVM.onEvent(CreateConsultationEvents.UpdateDateOfNextScheduledConsultation(it))
        },
        onClear = {
            consultationVM.onEvent(CreateConsultationEvents.UpdateDateOfNextScheduledConsultation(null))
        }
    )
}

@Composable
fun Diagnosis(consultationVM: CreateConsultationVM) {
    val textValue = consultationVM.consultationState.value.consultationDTO?.diagnosis
    AppTextField(
        value = textValue ?: "",
        label = "Diagnosis",
        placeholder = "Your diagnosis",
        onValueChange = {
            consultationVM.onEvent(CreateConsultationEvents.UpdateDiagnosis(it))
        },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text, imeAction = ImeAction.Next),
        errorStatus = false,
        maxLines = maxLines
    )
}

@Composable
fun TreatmentGiven(consultationVM: CreateConsultationVM) {
    val textValue = consultationVM.consultationState.value.consultationDTO?.treatmentGiven
    AppTextField(
        value = textValue ?: "",
        label = "Treatment Given",
        placeholder = "Treatment given",
        onValueChange = {
            consultationVM.onEvent(CreateConsultationEvents.UpdateTreatmentGiven(it))
        },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text, imeAction = ImeAction.Next),
        errorStatus = false,
        maxLines = maxLines
    )
}

@Composable
fun OutcomeImmediate(consultationVM: CreateConsultationVM) {
    val textValue = consultationVM.consultationState.value.consultationDTO?.rocOutcomeImmediate
    AppTextField(
        value = textValue ?: "",
        label = "Outcome Immediate",
        placeholder = "Outcome immediate",
        onValueChange = {
            consultationVM.onEvent(CreateConsultationEvents.UpdateRocOutcomeImmediate(it))
        },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text, imeAction = ImeAction.Next),
        errorStatus = false,
        maxLines = maxLines
    )
}
@Composable
fun OutcomeOneMonth(consultationVM: CreateConsultationVM) {
    val textValue = consultationVM.consultationState.value.consultationDTO?.rocOutcomeOneMonth
    AppTextField(
        value = textValue ?: "",
        label = "Outcome one month",
        placeholder = "Outcome one month",
        onValueChange = {
            consultationVM.onEvent(CreateConsultationEvents.UpdateRocOutcomeOneMonth(it))
        },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text, imeAction = ImeAction.Next),
        errorStatus = false,
        maxLines = maxLines
    )
}
@Composable
fun OutcomeSixMonths(consultationVM: CreateConsultationVM) {
    val textValue = consultationVM.consultationState.value.consultationDTO?.rocOutcomeSixMonths
    AppTextField(
        value = textValue ?: "",
        label = "Outcome Six Months",
        placeholder = "Outcome six months",
        onValueChange = {
            consultationVM.onEvent(CreateConsultationEvents.UpdateRocOutcomeSixMonths(it))
        },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text, imeAction = ImeAction.Next),
        errorStatus = false,
        maxLines = maxLines
    )
}

@Composable
fun TreatmentDuration(consultationVM: CreateConsultationVM) {
    val textValue = consultationVM.consultationState.value.consultationDTO?.rocIntendedTreatmentDuration
    AppTextField(
        value = (textValue ?: "").toString(),
        label = "Treatment Duration",
        placeholder = "Duration",
        onValueChange = {
            consultationVM.onEvent(CreateConsultationEvents.UpdateRocIntendedTreatmentDuration(it))
        },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number, imeAction = ImeAction.Next),
        errorStatus = false,
        // maxLines = maxLines
    )
}

@Composable
fun DoctorName(consultationVM: CreateConsultationVM) {
    val textValue = consultationVM.consultationState.value.consultationDTO?.doctorName
    AppTextField(
        value = textValue ?: "",
        label = "Doctor Name",
        placeholder = "Doctoe Name",
        onValueChange = {
            consultationVM.onEvent(CreateConsultationEvents.UpdateDoctorName(it))
        },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text, imeAction = ImeAction.Next),
        errorStatus = false,
        // maxLines = maxLines
    )
}

@Composable
fun Notes(consultationVM: CreateConsultationVM) {
    val textValue = consultationVM.consultationState.value.consultationDTO?.medicalNote
    AppTextField(
        value = textValue ?: "",
        label = "Medical Note",
        placeholder = "Your note",
        onValueChange = {
            consultationVM.onEvent(CreateConsultationEvents.UpdateMedicalNote(it))
        },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text, imeAction = ImeAction.Next),
        errorStatus = false,
        maxLines = maxLines
    )
}

@Composable
fun Prescription(consultationVM: CreateConsultationVM) {
    val textValue = consultationVM.consultationState.value.consultationDTO?.prescription
    AppTextField(
        value = textValue ?: "",
        label = "Prescription",
        placeholder = "Your prescription",
        onValueChange = {
            consultationVM.onEvent(CreateConsultationEvents.UpdatePrescription(it))
        },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text, imeAction = ImeAction.Next),
        errorStatus = false,
        maxLines = maxLines
    )
}

@Composable
fun RequireNextConsultation(consultationVM: CreateConsultationVM) {
    val selectedBefore = consultationVM.consultationState.value.consultationDTO?.nextConsultationRequired
    var selectedOption = selectedBefore?.let { if (it) "Yes" else "No" } ?: ""

    RadioButtonGroup(
        options = yesNoOptions,
        selectedOption = selectedOption.toString(),
        onOptionSelected = {
            selectedOption = it
            consultationVM.onEvent(CreateConsultationEvents.UpdateNextConsultationRequired(it.toString()))
        },
        optionLabel = { Text(it) },
        label = "Require next Consultation"
    )
}

@Composable
fun RequireReferral(consultationVM: CreateConsultationVM) {
    val selectedBefore = consultationVM.consultationState.value.consultationDTO?.referralRequired
    var selectedOption = selectedBefore?.let { if (it) "Yes" else "No" } ?: ""
    RadioButtonGroup(
        options = yesNoOptions,
        selectedOption = selectedOption,
        onOptionSelected = { option ->
            consultationVM.onEvent(CreateConsultationEvents.UpdateReferralRequired(option.toString()))
            selectedOption = option
        },
        optionLabel = { option -> Text(option) },
        label = "Required Referrals"
    )
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun Referral(consultationVM: CreateConsultationVM) {
    val textValue = consultationVM.consultationState.value.consultationDTO?.referral
    val specializations = consultationVM.consultationState.value.specializations
    AppDropDown(
        selectedKey = textValue ?: "",
        label = "Select Required Referral if Yes",
        placeholder = "Referral",
        items = specializations,
        onValueChange = {
            consultationVM.onEvent(CreateConsultationEvents.UpdateReferral(it))
        }
    )
}

@Composable
fun SaveMedicalNote(consultationVM: CreateConsultationVM){
    OutlinedButton(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(8.dp),
        onClick = {
            consultationVM.onEvent(CreateConsultationEvents.SaveConsultation)
        },
        border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary),
        colors = ButtonColors(
            contentColor = MaterialTheme.colorScheme.surface,
            containerColor = MaterialTheme.colorScheme.primary,
            disabledContentColor = MaterialTheme.colorScheme.inverseOnSurface,
            disabledContainerColor = MaterialTheme.colorScheme.onTertiaryContainer
        )
    ) {
        Text(text = "Save Medical Notes")
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Preview
@Composable
private fun PreviewMedicalNotes(){
    val navHostController = rememberNavController()
    E2SITheme {
        MedicalNotes("hrhrhrriikr", 1, 0, navHostController)
    }
}