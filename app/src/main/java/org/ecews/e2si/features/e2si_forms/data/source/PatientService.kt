package org.ecews.e2si.features.e2si_forms.data.source

import org.ecews.e2si.features.e2si_forms.data.remote.dto.PatientResponse
import retrofit2.Call
import retrofit2.Response
import retrofit2.http.Field
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface PatientService {
    @GET("api/v1/general-resource/patients/{datimCode}")
    fun getPatients(
        @Path("datimCode") query: String,
        @Query("searchParam") searchParam: String?,
    ): Call<List<PatientResponse>>

    @GET("api/v1/general-resource/patients/{uuid}/profile")
    fun getPatientProfile(@Path("uuid") uuid: String): Call<PatientResponse>
}