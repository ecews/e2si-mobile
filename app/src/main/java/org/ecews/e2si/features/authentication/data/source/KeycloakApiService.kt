package org.ecews.e2si.features.authentication.data.source

import org.ecews.e2si.features.authentication.data.remote.dto.AuthenticationResponse
import retrofit2.Call
import retrofit2.Response
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.POST
import retrofit2.http.Query

interface KeycloakApiService {
    @POST("api/v1/auth/login")
    suspend fun login(
        @Query("username") username: String,
        @Query("password") password: String
    ): Response<AuthenticationResponse>
}

data class UserCredentials(
    val username: String,
    val password: String
)