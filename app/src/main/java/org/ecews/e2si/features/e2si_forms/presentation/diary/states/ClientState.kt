package org.ecews.e2si.features.e2si_forms.presentation.diary.states

import org.ecews.e2si.features.e2si_forms.domain.models.Client

data class ClientState(
    var openClient: Boolean = false,
    val clients: List<Client> = emptyList(),
    val openReturnedAndDiscarded: Boolean = false,
    val type: String = ""
)