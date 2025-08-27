package org.ecews.e2si.core.navigations

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navDeepLink
import androidx.navigation.navigation
import androidx.navigation.toRoute
import kotlinx.serialization.Serializable
import org.ecews.e2si.features.authentication.presentation.login.events.LoginPageEvent
import org.ecews.e2si.features.e2si_forms.presentation.appointment.screens.AppointmentDetails

import org.ecews.e2si.features.e2si_forms.presentation.appointment.screens.CreateScheduleScreen
import org.ecews.e2si.features.e2si_forms.presentation.facility.screens.FacilityHomeScreen
import org.ecews.e2si.features.e2si_forms.presentation.password_change.screens.ChangePasswordApp
import org.ecews.e2si.features.e2si_forms.presentation.patient.screens.SearchPatient

@RequiresApi(Build.VERSION_CODES.O)
fun NavGraphBuilder.facilityNavGraph(
    navHostController: NavHostController
) {
    navigation(
        route = AppScreen.Facility.route,
        startDestination = AppScreen.Facility.FacilityHome.route
    ) {
        composable(
            route = AppScreen.Facility.FacilityHome.route,  // Explicitly use the route string
            deepLinks = listOf(navDeepLink { uriPattern = "android-app://androidx.navigation/FacilityHome" })  // Add deep link support if necessary
        ) {
            FacilityHomeScreen(navHostController = navHostController)
        }
        composable<AppScreen.Facility.CreateAppointment>{ backStackEntry ->
            val facilityHome = backStackEntry.toRoute<AppScreen.Facility.CreateAppointment>()
            CreateScheduleScreen(navController = navHostController, patientId = facilityHome.patientId , appointmentId = facilityHome.appointmentId)
        }
        composable<AppScreen.Facility.AppointmentDetails> {
            val appointmentDetails = it.toRoute<AppScreen.Facility.AppointmentDetails>()
            AppointmentDetails(
                patientId = appointmentDetails.patientId,
                appointmentId = appointmentDetails.appointmentId,
                behaviour = appointmentDetails.behavior,
                pageTile = appointmentDetails.pageTitle,
                consultationId = appointmentDetails.consultationId,
                navController = navHostController
            )
        }
        composable<AppScreen.Facility.SearchFacility> {
            SearchPatient(navController = navHostController)
        }
        composable<AppScreen.Facility.ChangePassword> {
            ChangePasswordApp(navHostController = navHostController)
        }
    }
}


