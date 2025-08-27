package org.ecews.e2si.features.authentication.domain.models

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Account(
    @PrimaryKey
    val id: Int? = null,

    @ColumnInfo(name = "team")
    val team: String,

    @ColumnInfo(name = "lga")
    val lga: String,

    @ColumnInfo(name = "state")
    val state: String,

    @ColumnInfo(name = "art_clinic")
    val artClinic: Boolean,

    @ColumnInfo(name = "access_token")
    val accessToken: String,

    @ColumnInfo(name = "refresh_token")
    val refreshToken: String
)
