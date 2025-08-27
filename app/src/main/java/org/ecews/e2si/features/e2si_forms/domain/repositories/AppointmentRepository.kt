package org.ecews.e2si.features.e2si_forms.domain.repositories

import org.ecews.e2si.core.utils.PaginatedResponse
import org.ecews.e2si.features.e2si_forms.data.remote.dto.AppointmentDTO
import org.ecews.e2si.features.e2si_forms.data.remote.dto.AppointmentResponse
import org.ecews.e2si.features.e2si_forms.data.remote.dto.AreaOfSpecializationResponse
import org.ecews.e2si.features.e2si_forms.data.remote.dto.ChangeAppointmentDateDTO
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface AppointmentRepository {

    @POST("api/v1/appointments")
    fun createAppointment(
        @Body appointmentDTO: AppointmentDTO
    ): Call<Void>

    @PUT("api/v1/appointments/{appointmentId}")
    fun updateAppointment(
        @Path("appointmentId") appointmentId: Int,
        @Body appointmentDTO: AppointmentDTO
    ): Call<Void>

    @GET("api/v1/general-resource/specializations")
    fun getAreaOfSpecialization(): Call<List<AreaOfSpecializationResponse>>

    @GET("api/v1/appointments")
    fun getAllAppointments(
        @Query("page") page: Int,
        @Query("size") size: Int
    ): Call<PaginatedResponse<AppointmentResponse>>

    @GET("api/v1/appointments/{id}")
    fun getAppointment(@Path("id") id: Int): Call<AppointmentResponse>

    @GET("api/v1/appointments/by-specialist")
    fun getSpecialAppointmentNotifications(): Call<List<AppointmentResponse>>

    @PUT("api/v1/appointments/{appointmentId}/schedule")
    fun acceptAppointment(
        @Path("appointmentId") appointmentId: Int,
        @Body changeAppointmentDateDTO: ChangeAppointmentDateDTO
    ): Call<Void>

    @GET("api/v1/appointments/scheduled")
    fun getScheduledSpecialistConsultation(): Call<List<AppointmentResponse>>

    @GET("api/v1/appointments/pending")
    fun getPendingAppointments(
        @Query("page") page: Int,
        @Query("size") size: Int
    ): Call<PaginatedResponse<AppointmentResponse>>

    @GET("api/v1/appointments/follow-up")
    fun getFollowUpAppointments(
        @Query("page") page: Int,
        @Query("size") size: Int
    ): Call<PaginatedResponse<AppointmentResponse>>

    @GET("api/v1/appointments/completed")
    fun getCompletedAppointments(
        @Query("page") page: Int,
        @Query("size") size: Int
    ): Call<PaginatedResponse<AppointmentResponse>>

    @PUT("/api/v1/appointments/{expertAgreedId}/visit-status")
    fun appointmentStatus(
        @Path("expertAgreedId") expertAgreedId : Int,
        @Query("status") status : String
    ): Call<Void>
}