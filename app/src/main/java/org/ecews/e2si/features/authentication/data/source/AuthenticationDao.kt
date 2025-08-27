package org.ecews.e2si.features.authentication.data.source

import org.ecews.e2si.features.authentication.data.remote.dto.AuthenticationRequest
import org.ecews.e2si.features.authentication.data.remote.dto.AuthenticationResponse

interface AuthenticationDao {
    fun authenticate(authenticationRequest: AuthenticationRequest): AuthenticationResponse
}