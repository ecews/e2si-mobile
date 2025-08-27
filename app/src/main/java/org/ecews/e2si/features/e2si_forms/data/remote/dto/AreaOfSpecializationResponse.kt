package org.ecews.e2si.features.e2si_forms.data.remote.dto

import com.google.gson.annotations.SerializedName

data class AreaOfSpecializationResponse (
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String,
    @SerializedName("description") val description: String
)