package org.ecews.e2si.features.authentication.data.remote.dto

import com.google.gson.annotations.SerializedName


data class AuthenticationResponse(
    @SerializedName("accessToken") val accessToken: String,
    @SerializedName("refreshToken") val refreshToken: String,
    @SerializedName("roles") val roles: List<String>,
    @SerializedName("username") val username: String,
    @SerializedName("datimCode") val datimCode: String

)
