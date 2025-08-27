package org.ecews.e2si.features.e2si_forms.domain.repositories

import kotlinx.coroutines.flow.Flow
import org.ecews.e2si.features.e2si_forms.domain.models.Client

interface ClientRepository {
    fun getClients(): Flow<List<Client>>
    suspend fun getClientById(id: Int): Client?
    suspend fun insertClient(client: Client)
    suspend fun deleteClient(client: Client)
}