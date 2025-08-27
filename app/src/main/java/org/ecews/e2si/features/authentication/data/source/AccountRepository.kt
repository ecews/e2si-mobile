package org.ecews.e2si.features.authentication.data.source

import retrofit2.Call
import retrofit2.http.POST
import retrofit2.http.Query

interface AccountRepository {
    @POST("api/v1/auth/logout")
    fun logout(): Call<Void>

    @POST("api/v1/auth/change-password")
    fun passwordChange(@Query("newPassword") newPassword: String): Call<Void>
}