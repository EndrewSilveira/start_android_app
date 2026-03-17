package com.rezende.startApp.domain.models.game

import android.os.Parcelable
import androidx.compose.runtime.Stable
import com.google.gson.annotations.SerializedName
import com.rezende.startApp.domain.models.platform.Platforms
import kotlinx.parcelize.Parcelize
import kotlinx.serialization.Serializable

@Parcelize
@Serializable
data class GameItem(
    @Stable
    @SerializedName("id")
    val id: Int,
    @SerializedName("name")
    val name: String,
    @SerializedName("background_image")
    val backgroundImage: String,
    @SerializedName("released")
    val releasedDate: String,
    @SerializedName("rating")
    val rating: Double?,
    @SerializedName("parent_platforms")
    val platforms: List<Platforms?>?,
): Parcelable
