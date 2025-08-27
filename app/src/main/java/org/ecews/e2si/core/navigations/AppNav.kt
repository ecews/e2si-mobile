package org.ecews.e2si.core.navigations

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import org.ecews.e2si.features.authentication.presentation.login.screens.LoginScreen
import org.ecews.e2si.features.e2si_forms.presentation.appointment.screens.AppointmentDetails
import org.ecews.e2si.features.e2si_forms.presentation.appointment.screens.CreateScheduleScreen
import org.ecews.e2si.features.e2si_forms.presentation.facility.screens.FacilityHomeScreen
import org.ecews.e2si.features.e2si_forms.presentation.notification.screens.AppNotification
import org.ecews.e2si.features.e2si_forms.presentation.patient.screens.PatientDetails
import org.ecews.e2si.features.e2si_forms.presentation.patient.screens.SearchPatient
import org.ecews.e2si.features.e2si_forms.presentation.specialist.screens.SpecialistHomeScreen

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun E2SINavigation(

) {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination =  Screens.Login.route
    ) {
        composable(route = Screens.Login.route) { LoginScreen(navController) }
        composable(route = Screens.FacilityHome.route){ FacilityHomeScreen(navController) }
        composable(route = Screens.Search.route) { SearchPatient(navController) }
        composable(route = Screens.PatientDetails.route){ PatientDetails() }
        composable(
            route = Screens.CreateAppointment.route +
                    "?patientId={patientId}&appointmentId={appointmentId}",
            arguments = listOf(
                navArgument(name = "patientId"){type = NavType.StringType},
                navArgument(name = "appointmentId"){type = NavType.IntType}
            )
        ) {
            val patientId = it.arguments?.getString("patientId") ?: ""
            val appointmentId = it.arguments?.getInt("appointmentId") ?: 0
            CreateScheduleScreen(navController, patientId, appointmentId)
        }
        //composable(route = Screens.SpecialistHome.route) { SpecialistHomeScreens(navController)}
        composable(
            route = Screens.AppointmentDetails.route +
                    "?patientId={patientId}&appointmentId={appointmentId}",
            arguments = listOf(
                navArgument(name = "patientId"){type = NavType.StringType},
                navArgument(name = "appointmentId"){type = NavType.IntType}
            )
        ){
            val patientId = it.arguments?.getString("patientId") ?: ""
            val appointmentId = it.arguments?.getInt("appointmentId") ?: 0
            //val type = it.arguments?.getString("type") ?: ""
            // AppointmentDetails(patientId, appointmentId, navController)
        }
        composable(route = Screens.Notifications.route){ AppNotification(navController) }
        /*composable(route = Screens.MedicalNote.route){ MedicalNotes() }
        composable(route = Screens.Notifications.route){ AppNotification() }*/
    }
}


