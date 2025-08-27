package org.ecews.e2si.features.authentication.data.remote.use_case

import org.ecews.e2si.features.authentication.data.remote.dto.AuthenticationRequest
import org.ecews.e2si.features.authentication.domain.repositories.AuthenticationRepository

class Login(
    private val authenticationRepository: AuthenticationRepository
) {

    suspend operator fun invoke(authenticationRequest: AuthenticationRequest){
        authenticationRepository.authenticate(authenticationRequest)
    }
}