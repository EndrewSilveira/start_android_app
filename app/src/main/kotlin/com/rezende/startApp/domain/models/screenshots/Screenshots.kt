package com.rezende.startApp.domain.models.screenshots

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize
import kotlinx.serialization.Serializable

@Parcelize
@Serializable
data class Screenshots(
    @SerializedName("image")
    val image: String?,
    @SerializedName("hidden")
    val hidden: Boolean? = false,
): Parcelable
