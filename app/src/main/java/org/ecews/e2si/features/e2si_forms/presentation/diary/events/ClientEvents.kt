package org.ecews.e2si.features.e2si_forms.presentation.diary.events

import org.ecews.e2si.features.e2si_forms.domain.models.Client

sealed class ClientEvents {
    data object OpenAddClient: ClientEvents()
    data object CloseAddClient: ClientEvents()
    data object GetClients: ClientEvents()
    data class ValidateClosingClient(var client: Client, var type: String): ClientEvents()
    data object CloseValidateClosingStock: ClientEvents()
}