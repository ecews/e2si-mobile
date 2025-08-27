/*
package org.ecews.e2si.features.e2si_forms.data.source

import org.ecews.e2si.core.utils.PaginatedResponse
import org.ecews.e2si.features.e2si_forms.data.remote.dto.AppointmentResponse
import org.ecews.e2si.features.e2si_forms.data.remote.dto.PatientResponse
import org.ecews.e2si.features.e2si_forms.domain.repositories.AppointmentRepository
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class AppointmentService(
    private val appointmentRepository: AppointmentRepository
) {
    fun getAppointments(page: Int, size: Int): Any {
        val call: Call<PaginatedResponse<AppointmentResponse>> = appointmentRepository.getAllAppointments(page, page)

        call.enqueue(object: Callback<PaginatedResponse<AppointmentResponse>> {
            override fun onResponse(
                call: Call<PaginatedResponse<AppointmentResponse>>,
                response: Response<PaginatedResponse<AppointmentResponse>>
            ) {
                if (response.isSuccessful){
                    val responseBody = response.body()
                    if (responseBody != null) {
                        val scheduledAppointments = responseBody.content
                        return AppointmentResult(
                            appointments = scheduledAppointments,
                            currentPage = responseBody.number + 1,
                            totalPages = responseBody.totalPages
                        )
                    }
                }
            }

            override fun onFailure(
                call: Call<PaginatedResponse<AppointmentResponse>>,
                t: Throwable
            ) {
                TODO("Not yet implemented")
            }

        })
    }
}

data class AppointmentResult(
    val appointments:List<AppointmentResponse>,
    val currentPage: Int,
    val totalPage: Int
)*/
