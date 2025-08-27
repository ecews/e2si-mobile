package org.ecews.e2si.features.e2si_forms.data.repositories

import kotlinx.coroutines.flow.Flow
import org.ecews.e2si.features.e2si_forms.data.source.ClientDao
import org.ecews.e2si.features.e2si_forms.domain.models.Client
import org.ecews.e2si.features.e2si_forms.domain.repositories.ClientRepository

class ClientRepositoryImpl (
    private val clientDao: ClientDao
) : ClientRepository {
    override fun getClients(): Flow<List<Client>> {
        return clientDao.getClients()
    }

    override suspend fun getClientById(id: Int): Client? {
        return clientDao.getClientById(id)
    }

    override suspend fun insertClient(client: Client) {
        clientDao.insertClient(client)
    }

    override suspend fun deleteClient(client: Client) {
        clientDao.deleteClient(client)
    }
}