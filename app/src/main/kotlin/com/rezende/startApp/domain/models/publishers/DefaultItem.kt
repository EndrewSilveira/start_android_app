package com.rezende.startApp.domain.models.publishers

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize
import kotlinx.serialization.Serializable

@Parcelize
@Serializable
data class DefaultItem(
    @SerializedName("id")
    val id: Int,
    @SerializedName("name")
    val name: String,
): Parcelable
