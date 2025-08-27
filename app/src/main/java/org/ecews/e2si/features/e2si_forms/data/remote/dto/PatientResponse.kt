package org.ecews.e2si.features.e2si_forms.data.remote.dto

import com.google.gson.annotations.SerializedName

data class PatientResponse(
    @SerializedName("hospitalNumber") val hospitalNumber: String,

    @SerializedName("firstName") val firstName: String,

    @SerializedName("surname") val surname: String,

    @SerializedName("otherName") val otherName: String?,

    @SerializedName("gender") val gender: String,

    @SerializedName("uniqueId") val uniqueId: String,

    @SerializedName("biometricStatus") val biometricStatus: String,

    @SerializedName("enrollmentStatus") val enrollmentStatus: String,

    @SerializedName("personUuid") val personUuid: String,

    @SerializedName("createBy") val createBy: String,

    @SerializedName("isEnrolled") val isEnrolled: Boolean,

    @SerializedName("commenced") val commenced: Boolean,

    @SerializedName("isDobEstimated") val isDobEstimated: Boolean,

    @SerializedName("age") val age: Int,

    @SerializedName("id") val id: Int,

    @SerializedName("facilityId") val facilityId: Int,

    @SerializedName("targetGroupId") val targetGroupId: Any?,

    @SerializedName("enrollmentId") val enrollmentId: Int,

    @SerializedName("datimCode") val datimCode: String,
    @SerializedName("facilityName") val facilityName: String,
    @SerializedName("stateName") val stateName: String,
    @SerializedName("lgaName") val lgaName: String,

    /*@SerializedName("dateOfBirth") val dateOfBirth: LocalDate,

    @SerializedName("dateOfRegistration") val dateOfRegistration: LocalDate*/
)