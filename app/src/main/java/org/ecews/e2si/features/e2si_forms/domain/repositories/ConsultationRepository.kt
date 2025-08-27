package org.ecews.e2si.features.e2si_forms.domain.repositories

import org.ecews.e2si.core.utils.PaginatedResponse
import org.ecews.e2si.features.e2si_forms.data.remote.dto.AppointmentResponse
import org.ecews.e2si.features.e2si_forms.data.remote.dto.ConsultationCompletionDTO
import org.ecews.e2si.features.e2si_forms.data.remote.dto.ConsultationDTO
import org.ecews.e2si.features.e2si_forms.data.remote.dto.ConsultationResponse
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface ConsultationRepository {
    @POST("api/v1/consultations/{appointmentId}")
    fun saveConsultation(
        @Body consultationDTO: ConsultationDTO,
        @Path("appointmentId") appointmentId: Int
    ) : Call<Void>

    @GET("api/v1/consultations/experts")
    fun getExpertsPassedConsultation(
        @Query("page") page: Int,
        @Query("size") size: Int
    ): Call<PaginatedResponse<ConsultationResponse>>

    @GET("api/v1/consultations/{id}")
    fun getConsultationById(
        @Path("id") id: Int
    ): Call<ConsultationCompletionDTO>

    @PUT("api/v1/consultations/{id}")
    fun updateConsultation(
        @Body consultationDTO: ConsultationDTO,
        @Path("id") id: Int?
    ): Call<Void>

    @GET("api/v1/consultations/by-appointment/{appointmentId}")
    fun getConsultationByAppointmentId(
        @Path("appointmentId") appointmentId: Int
    ): Call<ConsultationResponse>
}