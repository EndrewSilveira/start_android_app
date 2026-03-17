package com.rezende.startApp.domain.models.platform

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize
import kotlinx.serialization.Serializable

@Parcelize
@Serializable
data class Platform(
    @SerializedName("id")
    val id: Int,
    @SerializedName("name")
    val type: PlatformsType?,
    @SerializedName("slug")
    val slug: String
): Parcelable
