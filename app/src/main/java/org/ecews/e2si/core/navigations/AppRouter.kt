package org.ecews.e2si.core.navigations

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable
import org.ecews.e2si.features.e2si_forms.data.remote.dto.ConsultationResponse
import org.ecews.e2si.features.e2si_forms.data.remote.dto.ExpertAcceptanceDTO
import java.time.LocalDate

private object Routes {
    const val AUTH = "auth"
    const val LOGIN = "login"
    const val ACCESS_REQUEST = "access_request"

    // For Facility Staff
    const val FACILITY_STAFF = "facility"
    const val FACILITY_HOME = "facility_home"
    const val SEARCH = "search"

    // For Specialist
    @Serializable
    const val SPECIALIST = "specialist"
    const val SPECIALIST_HOME = "specialist_home"
    @Serializable
    const val CHANGE_PASSWORD = "change_password"
}

@Serializable
sealed class AppScreen(val route: String){
    data object Auth : AppScreen(Routes.AUTH){
        data object Login: AppScreen(Routes.LOGIN)
        data object AccessRequest: AppScreen(Routes.ACCESS_REQUEST)
    }

    data object Facility : AppScreen(Routes.FACILITY_STAFF){
        @Serializable
        data class CreateAppointment(val patientId: String, val appointmentId: Int)
        @Serializable
        data class AppointmentDetails(
            val patientId: String,
            val appointmentId: Int,
            val pageTitle: String,
            val behavior: String,
            val consultationId: Int
        )
        @Serializable
        data object FacilityHome : AppScreen(Routes.FACILITY_HOME)
        @Serializable
        data object SearchFacility : AppScreen(Routes.SEARCH)
        @Serializable
        data object ChangePassword : AppScreen(Routes.CHANGE_PASSWORD)
    }

    @Serializable
    data object Specialist: AppScreen(Routes.SPECIALIST){
        @Serializable
        object SpecialistLandingScreen
        @Serializable
        data object SpecialistHome : AppScreen(Routes.SPECIALIST_HOME)
        @Serializable
        object SearchSpecialist
        @Serializable
        object Notifications
        @Serializable
        object Records
        @Serializable
        data class AppointmentDetails(
            val patientId: String,
            val appointmentId: Int,
            val pageTitle: String,
            val behavior: String,
            val consultationId: Int
        )
        @Serializable
        data class CreateMedicalNote(val patientId: String, val appointmentId: Int, val id: Int)
        @Serializable
        data object ChangePassword
    }
}

@Serializable
data class ExpertAcceptanceRoute(
    val doctorId: String,
    val appointmentId: Int,
    val acceptableDate: String,
    val modeOfVisit: String,
    val id: Int
)