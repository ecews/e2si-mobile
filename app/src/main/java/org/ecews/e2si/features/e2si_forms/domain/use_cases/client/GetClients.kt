package org.ecews.e2si.features.e2si_forms.domain.use_cases.client
import kotlinx.coroutines.flow.Flow
import org.ecews.e2si.features.e2si_forms.domain.models.Client
import org.ecews.e2si.features.e2si_forms.domain.repositories.ClientRepository


class GetClients(
    private val repository: ClientRepository
) {
    operator fun invoke(): Flow<List<Client>> {
        return repository.getClients()
    }
}