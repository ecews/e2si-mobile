package org.ecews.e2si.features.e2si_forms.domain.repositories

import org.ecews.e2si.core.utils.PaginatedResponse
import org.ecews.e2si.features.e2si_forms.data.remote.dto.FollowUpResponse
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

interface StatisticalRepository {

    @GET("api/v1/statistics/patients/total")
    fun getTotalPatients(@Query("datimCode") datimCode: String?, ): Call<Long>

    @GET("api/v1/statistics/total/appointments")
    fun getTotalAppointments(@Query("datimCode") datimCode: String?, ): Call<Long>

    @GET("api/v1/statistics/total/appointments/pending")
    fun getTotalAppointmentsPending(@Query("datimCode") datimCode: String?, ): Call<Long>

    @GET("api/v1/statistics/total/appointments/pending/for-doctor")
    fun getTotalAppointmentsPendingForDoctor(@Query("datimCode") datimCode: String?, ): Call<Long>

    @GET("api/v1/statistics/total/appointments/completed")
    fun getTotalAppointmentsCompleted(@Query("datimCode") datimCode: String?, ): Call<Long>

    @GET("api/v1/statistics/total/appointment/scheduled")
    fun getTotalAppointmentScheduled(@Query("datimCode") datimCode: String?, ): Call<Long>
}