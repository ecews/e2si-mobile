package org.ecews.e2si.features.e2si_forms.domain.use_cases.client

data class ClientUseCases(
    val deleteClient: DeleteClient,
    val insertClient: AddEditClient,
    val getClients: GetClients,
    val getClientById: GetClientById
)
