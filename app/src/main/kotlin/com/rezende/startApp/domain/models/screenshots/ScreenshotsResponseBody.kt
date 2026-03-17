package com.rezende.startApp.domain.models.screenshots

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Parcelize
data class ScreenshotsResponseBody(
    @SerializedName("results")
    val results: List<Screenshots>?,
): Parcelable