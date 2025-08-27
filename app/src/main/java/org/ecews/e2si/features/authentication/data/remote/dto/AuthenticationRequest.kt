package org.ecews.e2si.features.authentication.data.remote.dto

import kotlinx.serialization.Serializable

data class AuthenticationRequest(
    val username: String,
    val password: String
)
