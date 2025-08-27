package org.ecews.e2si.features.e2si_forms.presentation.facility.screens

import android.annotation.SuppressLint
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
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FabPosition
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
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
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.launch
import org.ecews.e2si.core.navigations.AppScreen
import org.ecews.e2si.core.navigations.ExpertAcceptanceRoute
import org.ecews.e2si.core.presentation.components.composables.AppAnalyticsDashboard
import org.ecews.e2si.core.presentation.components.composables.AppCircularIcon
import org.ecews.e2si.core.presentation.components.composables.CustomButton
import org.ecews.e2si.core.presentation.components.composables.DashboardData
import org.ecews.e2si.core.presentation.components.composables.E2SIAppBar
import org.ecews.e2si.core.presentation.components.composables.ListItemView
import org.ecews.e2si.core.utils.PageCall
import org.ecews.e2si.core.utils.PageDetailsBehaviour
import org.ecews.e2si.features.e2si_forms.data.remote.dto.ExpertAcceptanceDTO
import org.ecews.e2si.features.e2si_forms.presentation.facility.events.FacilityHomePageEvents
import org.ecews.e2si.features.e2si_forms.presentation.facility.viewmodels.FacilityHomePageViewModel
import org.ecews.e2si.features.e2si_forms.presentation.sidebar.screens.AppSideBarOne
import org.ecews.e2si.ui.theme.E2SITheme
import org.ecews.e2si.ui.theme.md_theme_light_dashboard1
import org.ecews.e2si.ui.theme.md_theme_light_dashboard2
import org.ecews.e2si.ui.theme.md_theme_light_dashboard3


@RequiresApi(Build.VERSION_CODES.O)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun FacilityHomeScreen (navHostController: NavHostController) {

    val facilityHomePageViewModel: FacilityHomePageViewModel = hiltViewModel()
    val state = facilityHomePageViewModel.facilityHomePageState.value

    val dashboardDataOne = DashboardData(text = "Scheduled Consultations", value = state.scheduledConsultationCount.toString(),
        color = md_theme_light_dashboard3, width = null, height = 80.dp, inlineText = true)
    val dashboardDataTwo = DashboardData(text = "Total Patients", value = state.totalPatientCount.toString(),
        color = md_theme_light_dashboard1, width = 170.dp, height = 100.dp, inlineText = false)
    val dashboardDataThree = DashboardData(text = "Pending", value = state.pendingCount.toString(),
        color = md_theme_light_dashboard2, width = 170.dp, height = 100.dp, inlineText = false)

    val expertAcceptance = state.pendingAppointments

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerContent = {
            ModalDrawerSheet (
                drawerContainerColor = MaterialTheme.colorScheme.surface,
                drawerContentColor = MaterialTheme.colorScheme.surface,
                modifier = Modifier.width(300.dp)
            ) {
                AppSideBarOne(
                    navHostController = navHostController,
                    scope = scope, drawerState = drawerState, pageCall = PageCall.FACILITY
                )
            }
        },
        drawerState = drawerState
    ) {
        Scaffold(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    color = MaterialTheme.colorScheme.surface
                )
                .padding(top = 20.dp, start = 20.dp, end = 20.dp),
            floatingActionButton = {
                ExtendedFloatingActionButton(
                    containerColor = MaterialTheme.colorScheme.primary,
                    onClick = { navHostController.navigate(AppScreen.Facility.SearchFacility) },
                    icon = { Icon(Icons.Filled.Add, "Extended floating action button.") },
                    text = { Text(text = "Add", color = MaterialTheme.colorScheme.surface)},
                )
            },
            floatingActionButtonPosition = FabPosition.End,
            content = {padding ->
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(800.dp)
                        .background(
                            color = MaterialTheme.colorScheme.surface
                        )
                    //.verticalScroll(rememberScrollState())
                    //.horizontalScroll(rememberScrollState())
                ) {
                    E2SIAppBar(
                        navigationIcon = {
                           AppCircularIcon(onClick = {
                               navHostController.navigate(AppScreen.Facility.SearchFacility)
                           }, icon = Icons.Default.Search)
                        },
                        actions = {
                            Row(){
                                AppCircularIcon(onClick = {
                                    scope.launch {
                                        drawerState.open()
                                    }
                                }, icon = Icons.Default.Menu)
                            }
                        },
                        appBarText = "",
                    )
                    Spacer(modifier = Modifier.padding(top = 20.dp))
                    AppAnalyticsDashboard(
                        dashboardDataOne = dashboardDataOne,
                        dashboardDataTwo = dashboardDataTwo,
                        dashboardDataThree = dashboardDataThree
                    )
                    ScheduledConsultations(facilityHomePageViewModel = facilityHomePageViewModel)
                    when(state.consultationFilter){
                        "Pending" -> PendingConsultation(
                            facilityHomePageViewModel = facilityHomePageViewModel,
                            navController = navHostController
                        )
                        "Follow up" -> FollowUpConsultation(
                            facilityHomePageViewModel = facilityHomePageViewModel,
                            navController = navHostController
                        )
                        "Completed" -> CompletedConsultation(
                            facilityHomePageViewModel = facilityHomePageViewModel,
                            navController = navHostController
                        )
                    }

                }

                if(state.showExpertAppointmentDateChanged){
                    ViewAppointDateChange(facilityHomePageViewModel)
                }
            },
        )
    }

}


@Composable
fun ScheduledConsultations(facilityHomePageViewModel: FacilityHomePageViewModel) {
    var filter = facilityHomePageViewModel.facilityHomePageState.value.consultationFilter
    if (filter == ""){
        facilityHomePageViewModel.onEvent(FacilityHomePageEvents.FilterConsultation("Pending"))
        filter = "Pending"
    }
    var selectedButton by remember { mutableStateOf(filter) }

    Column (
        modifier = Modifier.padding(top = 20.dp)
    ) {
        Text("Scheduled Consultations", style = TextStyle(
            fontWeight = FontWeight.Bold
        ))
        Row(
            modifier = Modifier
                .padding(top = 10.dp, start = 0.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            val filterButtons = listOf("Pending", "Follow up", "Completed")
            filterButtons.forEach{
                b -> CustomButton(
                    text = b,
                    isSelected = selectedButton == b,
                    onClick = {
                        selectedButton = b
                        facilityHomePageViewModel.onEvent(FacilityHomePageEvents.FilterConsultation(selectedButton))
                    }
                )
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun PendingConsultation(
    facilityHomePageViewModel: FacilityHomePageViewModel,
    navController: NavController,
){
    LazyColumn {
        // println("Appointment for UI *********** " + facilityHomePageViewModel.facilityHomePageState.value.pendingAppointments.size)
        items(facilityHomePageViewModel.facilityHomePageState.value.pendingAppointments) { appointment->
            // ItemRow(callType = "PENDING", patients[it], {})
            ListItemView(
                appointmentResponse = appointment,
                onAppointmentDateChanged = {
                    facilityHomePageViewModel.onEvent(FacilityHomePageEvents.UpdateExpertAcceptance(expertAcceptanceList = appointment.expertAcceptances))
                    facilityHomePageViewModel.onEvent(FacilityHomePageEvents.ShowExpertAppointmentDateChange(showExpertAppointmentDateChanged = true))
                },
                onItemClick = {
                    navController.navigate(
                        AppScreen.Facility.AppointmentDetails(
                            patientId = appointment.personUuid,
                            appointmentId = appointment.id,
                            pageTitle = "Pending consultation",
                            consultationId = 0,
                            behavior = PageDetailsBehaviour.FACILITY_PAGE_PENDING
                        )
                    )
                }
            )
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun FollowUpConsultation(
    facilityHomePageViewModel: FacilityHomePageViewModel,
    navController: NavController,
){
    LazyColumn {
        items(facilityHomePageViewModel.facilityHomePageState.value.followUpAppointments) { appointment->
            ListItemView(
                appointmentResponse = appointment,
                onItemClick = {
                    navController.navigate(
                        AppScreen.Facility.AppointmentDetails(
                            patientId = appointment.personUuid,
                            appointmentId = appointment.id,
                            pageTitle = "Follow up consultation",
                            consultationId = 0,
                            behavior = PageDetailsBehaviour.FACILITY_PAGE_FOLLOW_UP
                        )
                    )
                },
                onAppointmentDateChanged = {

                }
            )
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun CompletedConsultation(
    facilityHomePageViewModel: FacilityHomePageViewModel,
    navController: NavController,
){
    LazyColumn {
        items(facilityHomePageViewModel.facilityHomePageState.value.completedAppointments) { appointment->
            ListItemView(
                appointmentResponse = appointment,
                onItemClick = {
                    navController.navigate(
                        AppScreen.Facility.AppointmentDetails(
                            patientId = appointment.personUuid,
                            appointmentId = appointment.id,
                            pageTitle = "Completed consultation",
                            consultationId = 0,
                            behavior = PageDetailsBehaviour.FACILITY_PAGE_COMPLETED,
                        )
                    )
                },
                onAppointmentDateChanged = {}
            )
        }
    }
}

@SuppressLint("NewApi")
fun toExpertAcceptanceRoute(expertAcceptanceDTO: ExpertAcceptanceDTO?): ExpertAcceptanceRoute? {
    return expertAcceptanceDTO?.let {
        ExpertAcceptanceRoute(
            doctorId = it.doctorId,
            appointmentId = it.appointmentId!!,
            acceptableDate = it.acceptableDate.toString(),
            modeOfVisit = it.modeOfVisit,
            id = it.id
        )
    }
}

@SuppressLint("NewApi")
fun toExpertAcceptanceRouteList(expertAcceptanceDTOs: List<ExpertAcceptanceDTO?>?): List<ExpertAcceptanceRoute> {
    return expertAcceptanceDTOs?.mapNotNull { route ->
        toExpertAcceptanceRoute(route)
    } ?: emptyList()
}


@RequiresApi(Build.VERSION_CODES.O)
@Preview
@Composable
fun PreviewFacilityHomeScreen (){
    val navController = rememberNavController()
    E2SITheme {
        FacilityHomeScreen(navController)
    }
}