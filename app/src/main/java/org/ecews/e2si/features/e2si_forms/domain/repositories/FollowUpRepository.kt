package org.ecews.e2si.features.e2si_forms.domain.repositories

import org.ecews.e2si.core.utils.PaginatedResponse
import org.ecews.e2si.features.e2si_forms.data.remote.dto.AppointmentResponse
import org.ecews.e2si.features.e2si_forms.data.remote.dto.ConsultationCompletionDTO
import org.ecews.e2si.features.e2si_forms.data.remote.dto.ConsultationDTO
import org.ecews.e2si.features.e2si_forms.data.remote.dto.ConsultationResponse
import org.ecews.e2si.features.e2si_forms.data.remote.dto.FollowUpDTO
import org.ecews.e2si.features.e2si_forms.data.remote.dto.FollowUpResponse
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface FollowUpRepository {
    @POST("api/v1/consultation-followups")
    fun saveConsultationFollowUp(
        @Query("consultationCompleteId") consultationCompleteId: Int,
        @Body followUpDTO: FollowUpDTO
    ) : Call<Void>

    @GET("api/v1/consultation-followups")
    fun getConsultationFollowUps(
        @Query("page") page: Int,
        @Query("size") size: Int
    ): Call<PaginatedResponse<FollowUpResponse>>

    @GET("api/v1/consultation-followups/{id}")
    fun getConsultationFollowUpById(
        @Path("id") id: Int
    ): Call<FollowUpResponse>

    @GET("api/v1/consultation-followups/by-consultation/{consultationCompleteId}")
    fun getFollowUpByConsultationId(
        @Path("consultationCompleteId") consultationCompleteId: Int
    ): Call<ConsultationResponse>
}