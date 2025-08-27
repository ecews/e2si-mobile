package org.ecews.e2si.features.e2si_forms.presentation.appointment.screens

import android.annotation.SuppressLint
import android.os.Build
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ChangeCircle
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.launch
import org.ecews.e2si.core.navigations.AppScreen
import org.ecews.e2si.core.navigations.ExpertAcceptanceRoute
import org.ecews.e2si.core.presentation.components.composables.AppCircularIcon
import org.ecews.e2si.core.presentation.components.composables.CustomButton
import org.ecews.e2si.core.presentation.components.composables.E2SIAppBar
import org.ecews.e2si.core.presentation.components.composables.capitalizeFirstLetter
import org.ecews.e2si.core.utils.PageDetailsBehaviour
import org.ecews.e2si.features.e2si_forms.data.remote.dto.AppointmentResponse
import org.ecews.e2si.features.e2si_forms.data.remote.dto.ConsultationCompletionDTO
import org.ecews.e2si.features.e2si_forms.data.remote.dto.ExpertAcceptanceDTO
import org.ecews.e2si.features.e2si_forms.presentation.appointment.events.AppointmentDetailEvents
import org.ecews.e2si.features.e2si_forms.presentation.appointment.events.ChangeAppointmentDateEvents
import org.ecews.e2si.features.e2si_forms.presentation.appointment.viewmodels.AppointmentDetailPageViewModel
import org.ecews.e2si.features.e2si_forms.presentation.notification.events.NotificationEvents
import org.ecews.e2si.features.e2si_forms.presentation.patient.screens.PatientBioData
import org.ecews.e2si.ui.theme.E2SITheme
import java.time.LocalDate

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AppointmentDetails(
    patientId: String,
    appointmentId:Int,
    pageTile: String,
    behaviour: String,
    consultationId: Int,
    navController: NavController
){
    val appointmentDetailPageViewModel: AppointmentDetailPageViewModel = hiltViewModel();
    val states = appointmentDetailPageViewModel.appointmentDetailState.value
    val appointment = states.appointment
    val context = LocalContext.current
    LaunchedEffect(appointmentId, consultationId, context) {

        if(consultationId != 0) appointmentDetailPageViewModel.getConsultationById(consultationId)
        if(behaviour == PageDetailsBehaviour.FACILITY_PAGE_FOLLOW_UP)  appointmentDetailPageViewModel.getConsultationByAppointmentId(appointmentId)
        appointmentDetailPageViewModel.getAppointment(appointmentId)

        launch {
            appointmentDetailPageViewModel.appointmentDetailEvents.collect { event ->
                when(event){
                    AppointmentDetailPageViewModel.AppointmentDetailsUIEvent.AppointmentAccepted -> {
                        Toast.makeText(
                            context, "Appointment scheduled successfully",
                            Toast.LENGTH_LONG
                        ).show()
                        navController.popBackStack()
                    }

                    AppointmentDetailPageViewModel.AppointmentDetailsUIEvent.ChangeAppointmentDate -> {
                        Toast.makeText(
                            context, "Appointment acceptance date changed successfully",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }
            }
        }

    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = MaterialTheme.colorScheme.surface),
        //contentPadding = paddingValues
    ) {
        Column (
            modifier = Modifier
                .padding(top=20.dp, start = 20.dp, end=20.dp, bottom = 20.dp)
        ) {
            E2SIAppBar(
                navigationIcon = {
                   AppCircularIcon(onClick = {
                       navController.popBackStack()
                   }, icon = Icons.AutoMirrored.Filled.ArrowBack)
                },
                actions = {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(space = 15.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ){
                        if (behaviour == PageDetailsBehaviour.FACILITY_PAGE_PENDING){
                            AppCircularIcon(onClick = {
                                navController.navigate(AppScreen.Facility.CreateAppointment(
                                    patientId = patientId,
                                    appointmentId = appointmentId
                                ))
                            }, icon = Icons.Default.Edit)
                            AppCircularIcon(onClick = {
                                navController.navigate(AppScreen.Facility.CreateAppointment(
                                    patientId = patientId,
                                    appointmentId = appointmentId
                                ))
                            }, icon = Icons.Default.Visibility)
                        }
                        if (behaviour == PageDetailsBehaviour.FACILITY_PAGE_FOLLOW_UP){
                            AppCircularIcon(onClick = {
                                appointmentDetailPageViewModel.onEvent(AppointmentDetailEvents.ShowFollowUpBottomSheet(true))
                            }, icon = Icons.Default.Add)
                        }
                        if (behaviour == PageDetailsBehaviour.NOTIFICATION_PAGE){

                            Row(
                                horizontalArrangement = Arrangement.spacedBy(space = 15.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                AppCircularIcon(onClick = {
                                    // appointmentDetailPageViewModel.onEvent(AppointmentDetailEvents.AcceptAppointment(appointmentId))
                                    appointmentDetailPageViewModel.onEvent(AppointmentDetailEvents.ShowChangeAppointmentDate(true))

                                }, icon = Icons.Default.Edit)

                                AppCircularIcon(onClick = {
                                    appointmentDetailPageViewModel.onEvent(AppointmentDetailEvents.ShowChangeAppointmentDate(true))
                                    appointmentDetailPageViewModel.onEvent(AppointmentDetailEvents.IsAccepted(true))
                                }, icon = Icons.Default.Check)
                            }

                        }
                    }
                },
                appBarText = pageTile,
            )
            PatientBioData(patientId)
            Spacer(modifier = Modifier.height(10.dp))
            if (behaviour == PageDetailsBehaviour.FACILITY_PAGE_PENDING ||
                behaviour == PageDetailsBehaviour.FACILITY_PAGE_FOLLOW_UP ||
                behaviour == PageDetailsBehaviour.FACILITY_PAGE_COMPLETED){

                val status = appointment?.appointmentStatus
                var statusText = ""
                when(status){
                    "SCHEDULED" -> statusText = "Pending acceptance"
                    "IN_PROGRESS" -> statusText = "Seen by specialist"
                    "COMPLETED" -> statusText = "Consultation completed"
                }
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .background(
                            color = MaterialTheme.colorScheme.outlineVariant,
                            shape = RoundedCornerShape(8.dp)
                        )
                        .border(
                            shape = RoundedCornerShape(8.dp),
                            width = 2.dp,
                            color = MaterialTheme.colorScheme.outlineVariant
                        ),
                    contentAlignment = Alignment.Center
                ){
                    Text(text = statusText, color = MaterialTheme.colorScheme.surface)
                }
            }

            if(states.consultationCompleted != null && behaviour == PageDetailsBehaviour.FACILITY_PAGE_FOLLOW_UP){
                ConsultationDetailData(states.consultationCompleted)
            }

            if (behaviour == PageDetailsBehaviour.SPECIALIST_PAGE_ACTIVE || behaviour == PageDetailsBehaviour.SPECIALIST_PAGE_HISTORY){
                SectionButton(appointmentDetailPageViewModel)
                if (states.specialistContent == "Pt Card"){
                    if (appointment != null){
                        AppointmentDetailData(appointmentResponse = appointment)
                    }
                }
                if (states.specialistContent == "Consultant"){
                    Spacer(modifier = Modifier.height(20.dp))
                    if (appointment != null) {
                        Consultant(
                            navController = navController,
                            appointmentId = appointmentId,
                            consultationId = consultationId,
                            patientId = patientId,
                            consultationCompleted = states.consultationCompleted
                        )
                    }
                }
            }
            if ((behaviour == PageDetailsBehaviour.FACILITY_PAGE_PENDING || behaviour == PageDetailsBehaviour.NOTIFICATION_PAGE) && appointment != null) {
                AppointmentDetailData(appointmentResponse = appointment)
            }

            val show = appointmentDetailPageViewModel
                .appointmentDetailState.value.showFollowUpForm
            // var showBottomSheet by remember { mutableStateOf(show) }
            if(show){
                FollowUpBottomSheet(appointmentDetailPageViewModel = appointmentDetailPageViewModel)
            }

            val showChangeAppointmentDate = appointmentDetailPageViewModel.appointmentDetailState.value.showChangeAppointmentDate
            if (showChangeAppointmentDate) {
                ChangeAppointmentDate(appointmentDetailPageViewModel = appointmentDetailPageViewModel)
            }

            val showViewAppointmentDateChanged = appointmentDetailPageViewModel.appointmentDetailState.value.showViewAppointmentDateChanged
            if (showViewAppointmentDateChanged){
                // ViewAppointDateChange(appointmentDetailPageViewModel, expertAcceptances = toExpertAcceptanceDTOList(expertAcceptance!!))
            }
        }
    }
}

@Composable
fun SectionButton(appointmentDetailPageViewModel: AppointmentDetailPageViewModel) {
    if(appointmentDetailPageViewModel.appointmentDetailState
            .value.specialistContent == ""){
        appointmentDetailPageViewModel.onEvent(AppointmentDetailEvents.SpecialistContent("Pt Card"))
    }
    val current = appointmentDetailPageViewModel.appointmentDetailState
        .value.specialistContent
    var selectedButton by remember { mutableStateOf(current) }
    val buttons = listOf("Pt Card", "Consultant", "History")
    Row (
        modifier = Modifier
            .padding(start = 10.dp, end = 10.dp)
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        buttons.forEach { button ->
            CustomButton(
                text = button,
                isSelected = selectedButton == button,
                onClick = {
                    selectedButton = button
                    appointmentDetailPageViewModel
                        .onEvent(AppointmentDetailEvents.SpecialistContent(button))
                }
            )
        }
    }
}

@Composable
fun Consultant(
    navController: NavController,
    appointmentId: Int,
    patientId: String,
    consultationCompleted: ConsultationCompletionDTO?,
    consultationId: Int
){

    Box (
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
            .padding(end = 10.dp, start = 10.dp)
    ) {
        OutlinedButton(
            modifier = Modifier.fillMaxSize(),
            shape = RoundedCornerShape(8.dp),
            onClick = {
                if(consultationId == 0) navController.navigate(AppScreen.Specialist.CreateMedicalNote(
                    patientId = patientId,
                    appointmentId = appointmentId, id = 0
                )) else if (consultationCompleted != null) {
                    navController.navigate(AppScreen.Specialist.CreateMedicalNote(
                        patientId = patientId,
                        appointmentId = appointmentId, id = consultationCompleted.id
                    ))
                }
            },
            border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary)
        ) {
            if(consultationId == 0) Text(text = "Add Medical Notes") else Text(text = "Edit Medical Notes")
        }
    }
    Spacer(modifier = Modifier.height(10.dp))
    if(consultationId != 0) consultationCompleted?.let { ConsultationDetailData(it) }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun AppointmentDetailData(appointmentResponse: AppointmentResponse){
    LazyColumn (
        modifier = Modifier
            .fillMaxSize()
            .background(
                color = MaterialTheme.colorScheme.surface,
            )
    ) {
        item{
            ItemDisplay(header = "Presenting Complaint",
                body = appointmentResponse.presentingComplaint)
        }
        item{
            ItemDisplay(header = "History of Presenting Complaint",
                body = appointmentResponse.presentingComplaint)
        }
        item{
            ItemDisplay(header = "Relevant Physical Examination Findings",
                body = appointmentResponse.relevantPhysicalExaminationFindings)
        }
        item{
            ItemDisplay(header = "Relevant Pass Medical Examination",
                body = appointmentResponse.relevantPastMedicalHistory)
        }
        item{
            ItemDisplay(header = "Relevant Investigation Findings",
                body = appointmentResponse.relevantInvestigationFindings)
        }
        item{
            ItemDisplay(header = "Working Diagnosis",
                body = appointmentResponse.workingDiagnosis)
        }
        item{
            ItemDisplay(header = "Area of Specialty",
                body = capitalizeFirstLetter(appointmentResponse.areaOfSpecialty))
        }
        item{
            ItemDisplay(header = "Client Agreed Date of Visit",
                body = appointmentResponse.clientsAgreedDateOfVisit.toString())
        }
        item{
            ItemDisplay(header = "Requested By",
                body = appointmentResponse.requestedBy)
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun ConsultationDetailData(consultation: ConsultationCompletionDTO){
    LazyColumn (
        modifier = Modifier
            .fillMaxSize()
            .background(
                color = MaterialTheme.colorScheme.surface,
            )
    ) {
        item{
            ItemDisplay(header = "Consultation Date",
                body = consultation.actualConsultationDate.toString())
        }
        item{
            ItemDisplay(header = "Diagnosis",
                body = consultation.diagnosis)
        }
        item{
            ItemDisplay(header = "Treatment Given",
                body = consultation.treatmentGiven)
        }
        item{
            ItemDisplay(header = "Outcome Immediately",
                body = consultation.rocOutcomeImmediate)
        }
        item{
            ItemDisplay(header = "Outcome one month",
                body = consultation.rocOutcomeOneMonth)
        }
        item{
            ItemDisplay(header = "Outcome six months",
                body = consultation.rocOutcomeSixMonths)
        }
        item{
            ItemDisplay(header = "Treatment duration",
                body = capitalizeFirstLetter(consultation.rocIntendedTreatmentDuration.toString()))
        }
        item{
            ItemDisplay(header = "Doctor Name",
                body = consultation.doctorName)
        }
        item{
            ItemDisplay(header = "Require next consultation",
                body = if(consultation.nextConsultationRequired) "Yes" else "No"
            )
        }
        item{
            ItemDisplay(header = "Next consultation date",
                body = consultation.dateOfNextScheduledConsultation.toString())
        }
        item{
            ItemDisplay(header = "Require referral",
                body = if(consultation.referralRequired) "Yes" else "No"
            )
        }
        item{
            ItemDisplay(header = "Referral",
                body = consultation.referral
            )
        }
        item{
            ItemDisplay(header = "Prescription",
                body = consultation.prescription
            )
        }
        item{
            ItemDisplay(header = "Medical Note",
                body = consultation.referral
            )
        }
    }
}

@Composable
fun ItemDisplay (header: String, body: String){
    Surface (
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 10.dp),
        shadowElevation = 1.dp,
        shape = RoundedCornerShape(8.dp)
    ) {
        Column (
            modifier = Modifier
                .padding(10.dp),
        ) {
            Text(text=header, style = TextStyle(fontWeight = FontWeight.ExtraBold))
            Spacer(Modifier.height(10.dp))
            Text(
                modifier = Modifier.wrapContentSize(unbounded = false),
                text=body, style = TextStyle(fontWeight = FontWeight.Medium))
        }
    }

}

// Conversion function for the Route
@SuppressLint("NewApi")
fun toExpertAcceptanceDTO(expertAcceptanceRoute: ExpertAcceptanceRoute?): ExpertAcceptanceDTO? {
    return expertAcceptanceRoute?.let {
        ExpertAcceptanceDTO(
            doctorId = it.doctorId,
            appointmentId = it.appointmentId,
            acceptableDate = LocalDate.parse(it.acceptableDate),
            modeOfVisit = it.modeOfVisit,
            id = it.id
        )
    }
}

@SuppressLint("NewApi")
fun toExpertAcceptanceDTOList(expertAcceptanceRoutes: List<ExpertAcceptanceRoute?>?): List<ExpertAcceptanceDTO> {
    return expertAcceptanceRoutes?.mapNotNull { route ->
        toExpertAcceptanceDTO(route)
    } ?: emptyList()
}

@RequiresApi(Build.VERSION_CODES.O)
@Preview
@Composable
private fun PreviewAppointmentDetails() {
    val appointmentResponse = AppointmentResponse(
    id= 1,
    lgaCode= "Yala",
    facilityCode = "Yala Lutheran Hospital",
    uniqueId= "11450",
    clientInitials= "",
    age = 27,
    sex = "Female",
    presentingComplaint = "Test",
    historyOfPresentingComplaint= "Test",
    relevantPhysicalExaminationFindings= "Test",
    relevantInvestigationFindings= "Test",
    relevantPastMedicalHistory = "Test",
    workingDiagnosis = "Test",
    areaOfSpecialty = "pediatrics",
    clientsAgreedDateOfVisit = LocalDate.now(),
    requestedBy = "Test",
    doctorId = "",
    appointmentStatus = "SCHEDULED",
    //"completionStatus": null,
    //"emailed": false,
    stateName = "Cross River",
    lgaName = "Yala",
    hospitalNumber = "",
    personUuid = "4618706f-0eea-40ec-8d7c-97f9f103c528",
        facilityName =  "Yala Lutheran Hospital",
        expertAcceptances = emptyList(),
        consultationDateChangeRequested = false
    )
    val navController = rememberNavController()
    E2SITheme {
        /*AppointmentDetails(
            patientId = "4618706f-0eea-40ec-8d7c-97f9f103c528",
            appointmentId = 1,
            navController = navController
        )*/
        AppointmentDetailData(appointmentResponse)
    }
}