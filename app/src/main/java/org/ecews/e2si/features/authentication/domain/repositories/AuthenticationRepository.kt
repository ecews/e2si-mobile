package org.ecews.e2si.features.authentication.domain.repositories

import org.ecews.e2si.features.authentication.data.remote.dto.AuthenticationRequest
import org.ecews.e2si.features.authentication.data.remote.dto.AuthenticationResponse
import org.ecews.e2si.features.authentication.data.remote.dto.ProfileResponse
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST

interface AuthenticationRepository {
    @POST("authenticate")
    suspend fun authenticate (@Body authenticationRequest: AuthenticationRequest) : AuthenticationResponse?

    @GET("e2si/me")
    suspend fun getProfile (@Header("Authorization") token: String) : ProfileResponse?

}