package org.ecews.e2si.features.e2si_forms.presentation.notification.screens

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.launch
import org.ecews.e2si.core.navigations.AppScreen
import org.ecews.e2si.core.navigations.Screens
import org.ecews.e2si.core.presentation.components.composables.AppCircularIcon
import org.ecews.e2si.core.presentation.components.composables.E2SIAppBar
import org.ecews.e2si.core.utils.PageDetailsBehaviour
import org.ecews.e2si.features.authentication.presentation.login.viewmodels.LoginPageViewModel
import org.ecews.e2si.features.e2si_forms.data.remote.dto.AppointmentResponse
import org.ecews.e2si.features.e2si_forms.presentation.appointment.viewmodels.AppointmentPageViewModel
import org.ecews.e2si.features.e2si_forms.presentation.notification.events.NotificationEvents
import org.ecews.e2si.features.e2si_forms.presentation.notification.viewmodels.NotificationViewModel
import org.ecews.e2si.ui.theme.E2SITheme


@OptIn(ExperimentalFoundationApi::class)
@Composable
fun AppNotification(navHostController: NavHostController){
    val notificationViewModel: NotificationViewModel = hiltViewModel()
    val states = notificationViewModel.notificationStates
    val context = LocalContext.current
    LaunchedEffect(key1 = context) {

        launch {
            notificationViewModel.notificationEvents.collect{event->
                when (event) {
                    NotificationViewModel.NotificationUIEvents.AppointmentAccepted -> {
                        Toast.makeText(
                            context, "Appointment scheduled successfully",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                    NotificationViewModel.NotificationUIEvents.AppointmentAcceptedError -> {

                    }
                }
            }
        }
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = MaterialTheme.colorScheme.surface)
            .padding(20.dp)
    ) {
        E2SIAppBar(
            navigationIcon = {
                AppCircularIcon(onClick = {
                    navHostController.popBackStack()
                }, icon = Icons.AutoMirrored.Filled.ArrowBack)
            },
            appBarText = "Notifications",
        )
        LazyColumn {
            val appointments = states.value.appointmentNotifications
            items(appointments){ appointment ->
                //HorizontalDivider(modifier = Modifier.padding(bottom = 1.dp))
                Box(
                    modifier = Modifier.padding(top = 5.dp, bottom = 5.dp)
                ){
                    NewSchedule(
                        appointment = appointment,
                        notificationViewModel=notificationViewModel,
                        navHostController = navHostController
                    )
                }
            }
        }

    }
}

@Composable
fun NewSchedule(
    appointment: AppointmentResponse,
    notificationViewModel: NotificationViewModel,
    navHostController: NavHostController
) {
    ListItem(
        modifier = Modifier.clickable {
            navHostController.navigate(AppScreen.Facility.AppointmentDetails(
                patientId = appointment.personUuid,
                appointmentId = appointment.id,
                pageTitle = "Pending consultation",
                consultationId = 0,
                behavior = PageDetailsBehaviour.NOTIFICATION_PAGE,
            ))
        },
        headlineContent = {
            Text(
                text = "New Schedule for ${appointment.hospitalNumber}",
                style = TextStyle(
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
            )
        },
        supportingContent = {
            Text(
                text = "A new schedule has been created for ${appointment.uniqueId}",
                style = TextStyle(
                    // fontWeight = FontWeight.Bold,
                    fontSize = 12.sp
                )
            )
        },
        trailingContent = {
            AcceptNotificationButton(
                appointmentId = appointment.id,
                notificationViewModel=notificationViewModel
            )
        },
        leadingContent = {
            ViewNotificationButton(
                appointmentId = appointment.id,
                navHostController = navHostController
            )
        },
        tonalElevation = 0.01.dp
    )

}

@Composable
fun AcceptNotificationButton (
    appointmentId: Int,
    notificationViewModel: NotificationViewModel,
){
    Box (
        modifier = Modifier
            // .padding(start = 20.dp, end = 20.dp, top = 20.dp)
            .height(35.dp)
    ) {
        OutlinedButton(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.surface),
            shape = RoundedCornerShape(8.dp),
            onClick = {
                notificationViewModel.onEvent(NotificationEvents.AcceptAppointment(appointmentId))
            },
            border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary),
            colors = ButtonColors(
                contentColor = MaterialTheme.colorScheme.surface,
                containerColor = MaterialTheme.colorScheme.primary,
                disabledContentColor = MaterialTheme.colorScheme.inverseOnSurface,
                disabledContainerColor = MaterialTheme.colorScheme.onTertiaryContainer
            )
        ) {
            Text(text = "Accept")
        }
    }
}


@Composable
fun ViewNotificationButton (
    appointmentId: Int,
    navHostController: NavHostController
){
    Box (
        modifier = Modifier
            // .fillMaxWidth()
            .height(35.dp)
    ) {
        OutlinedButton(
            modifier = Modifier,
            shape = RoundedCornerShape(8.dp),
            onClick = { /*TODO*/ },
            border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary)
        ) {
            Text(text = "View")
        }
    }
}


@Preview
@Composable
private fun PreviewNotification() {
    val navController = rememberNavController()
    E2SITheme {
        AppNotification(navController)
    }
}