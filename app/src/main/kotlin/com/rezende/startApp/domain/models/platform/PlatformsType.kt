package com.rezende.startApp.domain.models.platform

import androidx.annotation.DrawableRes
import com.google.gson.annotations.SerializedName
import com.rezende.startApp.R

enum class PlatformsType(@DrawableRes val icon: Int) {
    @SerializedName("PC")
    PC(icon = R.drawable.ic_windows),
    @SerializedName("PlayStation")
    PLAYSTATION_5(icon = R.drawable.ic_playstation),
    @SerializedName("Xbox")
    XBOX_SERIES_S_X(icon = R.drawable.ic_xbox),
    @SerializedName("Nintendo Switch", alternate = ["Nintendo"])
    NINTENDO_SWITCH(icon = R.drawable.ic_nintendo_switch),
    @SerializedName("Apple Macintosh", alternate = ["mac"])
    APPLE(icon = R.drawable.ic_apple),
    @SerializedName("Linux", alternate = ["linux"])
    LINUX(icon = R.drawable.ic_linux),
}