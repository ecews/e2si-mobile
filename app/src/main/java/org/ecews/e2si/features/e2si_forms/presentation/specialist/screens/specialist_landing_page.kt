package org.ecews.e2si.features.e2si_forms.presentation.specialist.screens

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.NotificationsNone
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.launch
import org.ecews.e2si.core.navigations.AppScreen
import org.ecews.e2si.core.presentation.components.composables.AppAnalyticsDashboard
import org.ecews.e2si.core.presentation.components.composables.AppCircularIcon
import org.ecews.e2si.core.presentation.components.composables.ConsultationCompletedLV
import org.ecews.e2si.core.presentation.components.composables.CustomButton
import org.ecews.e2si.core.presentation.components.composables.DashboardData
import org.ecews.e2si.core.presentation.components.composables.E2SIAppBar
import org.ecews.e2si.core.presentation.components.composables.ListItemView
import org.ecews.e2si.core.utils.PageCall
import org.ecews.e2si.core.utils.PageDetailsBehaviour
import org.ecews.e2si.features.e2si_forms.presentation.sidebar.screens.AppSideBarOne
import org.ecews.e2si.features.e2si_forms.presentation.specialist.events.SpecialistHomeEvents
import org.ecews.e2si.features.e2si_forms.presentation.specialist.viewmodels.SpecialHomeViewModel
import org.ecews.e2si.ui.theme.E2SITheme
import org.ecews.e2si.ui.theme.md_theme_light_dashboard1
import org.ecews.e2si.ui.theme.md_theme_light_dashboard2

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun SpecialistHomeScreen (navHostController: NavHostController){
    val specialHomeVM: SpecialHomeViewModel = hiltViewModel()
    val states = specialHomeVM.specialistHomeVMState
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    LaunchedEffect(key1 = scope) {
        launch {
            specialHomeVM.getSpecialistScheduleConsultations()
            specialHomeVM.getExpertsPassedConsultations()
        }
    }

    ModalNavigationDrawer(
        drawerContent = {
            ModalDrawerSheet (
                drawerContainerColor = MaterialTheme.colorScheme.surface,
                drawerContentColor = MaterialTheme.colorScheme.surface,
                modifier = Modifier.width(300.dp)
            ) {
                AppSideBarOne(
                    navHostController = navHostController,
                    scope = scope, drawerState = drawerState,  pageCall = PageCall.SPECIALIST
                )
            }
        },
        drawerState = drawerState
    ){
        val dashboardDataTwo = DashboardData(text = "Total Patients", value = states.value.totalPatient.toString(),
            color = md_theme_light_dashboard1, width = 170.dp, height = 100.dp, inlineText = false)
        val dashboardDataThree = DashboardData(text = "Pending", value = states.value.pendingForDoctor.toString(),
            color = md_theme_light_dashboard2, width = 170.dp, height = 100.dp, inlineText = false)
        Scaffold (
            // bottomBar = { BottomBarSpecialistView(navHostController = navHostController) },
            modifier = Modifier.background(
                color = MaterialTheme.colorScheme.surface
            )
        ) {padding ->
            Column (
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        color = MaterialTheme.colorScheme.surface
                    )
                    .padding(top = 20.dp, start = 20.dp, end = 20.dp),
            ) {
                E2SIAppBar(
                    navigationIcon = {
                        AppCircularIcon(
                            onClick = {
                                scope.launch {
                                    drawerState.open()
                                }
                            },
                            icon = Icons.Default.Menu
                        )
                    },
                    actions = {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ){
                            /*AppCircularIcon(
                                onClick = {navHostController.navigate(AppScreen.Specialist.SearchSpecialist)},
                                icon = Icons.Default.Search
                            )*/
                            AppCircularIcon(
                                onClick = {navHostController.navigate(AppScreen.Specialist.Notifications)},
                                icon = Icons.Default.NotificationsNone
                            )

                        }
                    },
                    appBarText = "",
                )
                Spacer(modifier = Modifier.padding(top = 20.dp))
                PageProfileText(name = states.value.userName)
                AppAnalyticsDashboard(
                    dashboardDataOne = null,
                    dashboardDataTwo = dashboardDataTwo,
                    dashboardDataThree = dashboardDataThree
                )
                ConsultationsActions(specialHomeVM)
                Spacer(modifier = Modifier.height(10.dp))

                if (states.value.consultationAction == "Active"){
                    ActiveConsultations(
                        specialHomeVM = specialHomeVM,
                        navHostController = navHostController,
                        scope = scope
                    )
                }
                if (states.value.consultationAction == "History") {
                    CompletedConsultations(
                        specialHomeVM = specialHomeVM,
                        navHostController = navHostController,
                        scope = scope
                    )
                }
            }
        }
    }
}


@Composable
fun ConsultationsActions(specialHomeVM: SpecialHomeViewModel) {
    var currentAction = specialHomeVM.specialistHomeVMState.value.consultationAction
    if(currentAction == ""){
        specialHomeVM.onEvent(SpecialistHomeEvents.ChangeConsultationAction("Active"))
        currentAction = "Active"
    }
    var selectedButton by remember { mutableStateOf(currentAction) }
    Row(
        modifier = Modifier
            .padding(top = 10.dp, start = 0.dp)
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        val buttons = listOf("Active", "History")
            buttons.forEach{
                    b -> CustomButton(
                text = b,
                isSelected = selectedButton == b,
                onClick = {
                    selectedButton = b
                    specialHomeVM.onEvent(SpecialistHomeEvents.ChangeConsultationAction(selectedButton))
                }
            )
        }

    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun ActiveConsultations(
    specialHomeVM: SpecialHomeViewModel,
    navHostController: NavHostController,
    scope: Any
) {
    LaunchedEffect(key1 = scope) {
        launch {
            specialHomeVM.getSpecialistScheduleConsultations()
            // specialHomeVM.getExpertsPassedConsultations()
        }
    }
    val consultations = specialHomeVM.specialistHomeVMState.value.scheduledConsultations
    Column {
        Text(text = "Upcoming Consultations", fontWeight = FontWeight.ExtraBold, fontSize = 20.sp)
        Spacer(modifier = Modifier.height(20.dp))
        LazyColumn {
            items(consultations) { consultations->
                ListItemView(
                    appointmentResponse = consultations,
                    onAppointmentDateChanged = null,
                    onItemClick = {
                        navHostController.navigate(
                            AppScreen.Facility.AppointmentDetails(
                                patientId = consultations.personUuid,
                                appointmentId = consultations.id,
                                pageTitle = "Patient Details",
                                consultationId = 0,
                                behavior = PageDetailsBehaviour.SPECIALIST_PAGE_ACTIVE,
                            )
                        )
                    }
                )
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun CompletedConsultations(
    specialHomeVM: SpecialHomeViewModel,
    navHostController: NavHostController,
    scope: Any
){
    LaunchedEffect(key1 = scope) {
        launch {
            specialHomeVM.getExpertsPassedConsultations()
        }
    }
    val consultations = specialHomeVM.specialistHomeVMState.value.consultationHistory
    // println("Consultation Completion Size ********************* ${consultations.size}")
    Column {
        Text(text = "Completed Consultations", fontWeight = FontWeight.ExtraBold, fontSize = 20.sp)
        Spacer(modifier = Modifier.height(20.dp))
        LazyColumn {
            items(consultations) { consultation->
                ConsultationCompletedLV(consultation = consultation){
                    navHostController.navigate(
                        AppScreen.Facility.AppointmentDetails(
                            patientId = consultation.patientDetailDto.personUuid,
                            appointmentId = consultation.consultationCompletion.consultationRequestId,
                            pageTitle = "Patient Details",
                            consultationId = consultation.consultationCompletion.id,
                            behavior = PageDetailsBehaviour.SPECIALIST_PAGE_HISTORY,
                        )
                    )
                }
            }
        }
    }
}

@Composable
fun PageProfileText(name: String){
    Column (
        modifier = Modifier.padding(top = 10.dp)
    ) {
        Text(text = "Welcome", fontSize = 20.sp)
        Spacer(modifier = Modifier.padding(5.dp))
        Text(text = name, style = TextStyle(
            fontWeight = FontWeight.ExtraBold,
            fontSize = 15.sp
        ))
    }
}


@RequiresApi(Build.VERSION_CODES.O)
@Preview
@Composable
private fun PreviewSpecialistHomeScreen() {
    val navHostController = rememberNavController()
    E2SITheme {
        SpecialistHomeScreen(navHostController)
    }
}