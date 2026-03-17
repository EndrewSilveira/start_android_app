package com.rezende.startApp.domain.models.game

import android.os.Parcelable
import androidx.compose.runtime.Stable
import com.google.gson.annotations.SerializedName
import com.rezende.startApp.domain.models.platform.Platforms
import com.rezende.startApp.domain.models.rating.Rating
import com.rezende.startApp.domain.models.publishers.DefaultItem
import kotlinx.parcelize.Parcelize
import kotlinx.serialization.Serializable

@Parcelize
@Serializable
data class GameDetails(
    @Stable
    @SerializedName("id")
    val id: Int? = null,
    @SerializedName("slug")
    val slug: String? = null,
    @SerializedName("name")
    val name: String? = null,
    @SerializedName("description_raw")
    val description: String? = null,
    @SerializedName("released")
    val released: String? = null,
    @SerializedName("tba")
    val tba: Boolean? = null,
    @SerializedName("updated")
    val updated: String? = null,
    @SerializedName("background_image")
    val backgroundImage: String? = null,
    @SerializedName("website")
    val website: String? = null,
    @SerializedName("rating")
    val rating: Float? = null,
    @SerializedName("ratings")
    val ratings: List<Rating> = emptyList(),
    @SerializedName("added")
    val added: Float? = null,
    @SerializedName("playtime")
    val playtime: Int? = null,
    @SerializedName("achievements_count")
    val achievementsCount: Int? = null,
    @SerializedName("reviews_text_count")
    val reviewsTextCount: String? = null,
    @SerializedName("ratings_count")
    val ratingsCount: Int? = null,
    @SerializedName("alternative_names")
    val alternativeNames: List<String>? = emptyList(),
    @SerializedName("publishers")
    val defaultItems: List<DefaultItem>? = emptyList(),
    @SerializedName("developers")
    val developers: List<DefaultItem>? = emptyList(),
    @SerializedName("esrb_rating")
    val esrbRating: DefaultItem? = null,
    @SerializedName("parent_platforms")
    val platforms: List<Platforms> = emptyList(),
    @SerializedName("genres")
    val genres: List<DefaultItem> = emptyList(),

    var gameImages: List<String> = emptyList()
): Parcelable
