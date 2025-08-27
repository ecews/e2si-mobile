package org.ecews.e2si.core.navigations

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navDeepLink
import androidx.navigation.navigation
import androidx.navigation.toRoute
import kotlinx.serialization.Serializable
import org.ecews.e2si.features.e2si_forms.presentation.appointment.screens.AppointmentDetails
import org.ecews.e2si.features.e2si_forms.presentation.facility.screens.FacilityHomeScreen
import org.ecews.e2si.features.e2si_forms.presentation.medical_notes.screens.MedicalNotes
import org.ecews.e2si.features.e2si_forms.presentation.notification.screens.AppNotification
import org.ecews.e2si.features.e2si_forms.presentation.password_change.screens.ChangePasswordApp
import org.ecews.e2si.features.e2si_forms.presentation.patient.screens.SearchPatient
import org.ecews.e2si.features.e2si_forms.presentation.specialist.screens.SpecialistHomeScreen

@RequiresApi(Build.VERSION_CODES.O)
fun NavGraphBuilder.specialistNavGraph(
    navHostController: NavHostController
) {
    navigation(
        route = AppScreen.Specialist.route,
        startDestination = AppScreen.Specialist.SpecialistHome.route
    ) {
        composable(
            route = AppScreen.Specialist.SpecialistHome.route,  // Explicitly use the route string
            deepLinks = listOf(navDeepLink { uriPattern = "android-app://androidx.navigation/SpecialistHome" })  // Add deep link support if necessary
        ) {
            SpecialistHomeScreen(navHostController = navHostController)
        }

        composable<AppScreen.Specialist.SearchSpecialist>{
            SearchPatient(navController = navHostController)
        }
        composable<AppScreen.Specialist.Notifications> {
            AppNotification(navHostController = navHostController)
        }
        composable<AppScreen.Specialist.Records> {
            Column {
                Text(text = "<<<<<< Records >>>>>>")
            }
        }/**/
        composable<AppScreen.Facility.AppointmentDetails> {
            val appointmentDetails = it.toRoute<AppScreen.Facility.AppointmentDetails>()
            AppointmentDetails(
                patientId = appointmentDetails.patientId,
                appointmentId = appointmentDetails.appointmentId,
                behaviour = appointmentDetails.behavior,
                pageTile = appointmentDetails.pageTitle,
                consultationId = appointmentDetails.consultationId,
                navController = navHostController,
            )
        }/**/
        composable<AppScreen.Specialist.CreateMedicalNote> {
            val noteDetails = it.toRoute<AppScreen.Specialist.CreateMedicalNote>()
            MedicalNotes(
                patientId = noteDetails.patientId,
                appointmentId = noteDetails.appointmentId,
                consultationId = noteDetails.id,
                navHostController = navHostController
            )
        }
        composable<AppScreen.Specialist.ChangePassword> {
            ChangePasswordApp(navHostController = navHostController)
        }
    }
}
