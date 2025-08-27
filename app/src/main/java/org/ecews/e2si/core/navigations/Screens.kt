package org.ecews.e2si.core.navigations

sealed class Screens(val route: String) {
    data object Login : Screens("Login")
    data object FacilityHome : Screens("FacilityHome")
    data object Notifications : Screens("Notifications")
    data object SpecialistHome : Screens("SpecialistHome")
    data object PatientDetails : Screens("PatientDetails")
    data object MedicalNote : Screens("MedicalNote")
    data object ScheduleDetails : Screens("ScheduleDetails")
    data object Search : Screens("Search")
    data object CreateAppointment : Screens("CreateAppointment")
    data object AppointmentDetails : Screens("AppointmentDetails")
}
