package com.rezende.startApp.domain.models.platform

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import kotlinx.serialization.Serializable

@Parcelize
@Serializable
data class Platforms(
    val platform: Platform
): Parcelable
