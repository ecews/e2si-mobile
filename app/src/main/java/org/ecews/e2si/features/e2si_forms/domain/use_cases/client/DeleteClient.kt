package org.ecews.e2si.features.e2si_forms.domain.use_cases.client

import org.ecews.e2si.features.e2si_forms.domain.models.Client
import org.ecews.e2si.features.e2si_forms.domain.repositories.ClientRepository

class DeleteClient(
    private val repository: ClientRepository
) {
    suspend operator fun invoke(client: Client){
        repository.deleteClient(client)
    }
}