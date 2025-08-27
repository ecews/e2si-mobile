package org.ecews.e2si.features.authentication.data.remote.dto

import kotlinx.serialization.Serializable

data class ProfileResponse(
    val team: String,
    val state: String,
    val lga: String,
    val manualVacNo: Boolean,
    val artClinic: Boolean,
    val checkSync: Boolean
)
