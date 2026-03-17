package com.rezende.startApp.domain.models.ordering

import com.google.gson.annotations.SerializedName
import com.rezende.startApp.util.Constants

enum class RequestOrdering(val tag: String) {
    @SerializedName(Constants.NAME)
    NAME(Constants.NAME),
    @SerializedName(Constants.RELEASED)
    RELEASED(Constants.RELEASED),
    @SerializedName(Constants.ADDED)
    ADDED(Constants.ADDED),
    @SerializedName(Constants.CREATED)
    CREATED(Constants.CREATED),
    @SerializedName(Constants.METACRITIC)
    UPDATED(Constants.UPDATED),
    @SerializedName(Constants.RATING)
    RATING(Constants.RATING),
    @SerializedName(Constants.RELEVANCE)
    RELEVANCE(Constants.RELEVANCE),
    @SerializedName(Constants.METACRITIC)
    METACRITIC(Constants.METACRITIC)
}