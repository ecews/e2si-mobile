package org.ecews.e2si.features.e2si_forms.domain.use_cases.client

import org.ecews.e2si.features.e2si_forms.domain.repositories.ClientRepository

class GetClientById(
    private val repository: ClientRepository
) {

    suspend operator fun invoke(id: Int){
        repository.getClientById(id)
    }
}