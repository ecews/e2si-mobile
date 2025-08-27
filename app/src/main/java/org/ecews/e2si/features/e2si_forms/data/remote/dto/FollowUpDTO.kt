package org.ecews.e2si.features.e2si_forms.data.remote.dto

import com.google.gson.annotations.SerializedName
import java.time.LocalDate

data class FollowUpDTO(
    val consultationCompleteId: Int,
    val medicationStatus: String,
    val wellnessStatus: String,
    val followupDate: LocalDate?
)


data class FollowUpResponse(
    @SerializedName("consultationCompleteId") val consultationCompleteId: Int,
    @SerializedName("medicationStatus") val medicationStatus: String,
    @SerializedName("wellnessStatus") val wellnessStatus: String,
    @SerializedName("followupDate") val followupDate: LocalDate,
    @SerializedName("id") val id: Int
)
