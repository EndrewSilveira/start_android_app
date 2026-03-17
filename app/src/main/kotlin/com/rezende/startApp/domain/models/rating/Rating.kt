package com.rezende.startApp.domain.models.rating

import android.os.Parcelable
import androidx.compose.runtime.Stable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize
import kotlinx.serialization.Serializable

@Parcelize
@Serializable
data class Rating(
    @Stable
    @SerializedName("id")
    val id: Int? = null,
    @SerializedName("title")
    val title: String? = null,
    @SerializedName("count")
    val count: Int? = null,
    @SerializedName("percent")
    val percent: Double? = null,
): Parcelable
