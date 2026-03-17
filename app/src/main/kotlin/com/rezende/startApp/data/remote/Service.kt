package com.rezende.startApp.data.remote

import com.facebook.stetho.okhttp3.StethoInterceptor
import com.google.gson.GsonBuilder
import com.rezende.startApp.BuildConfig
import com.rezende.startApp.domain.models.game.GameDetails
import com.rezende.startApp.domain.models.games.GamesResponseBody
import com.rezende.startApp.domain.models.ordering.RequestOrdering
import com.rezende.startApp.domain.models.screenshots.ScreenshotsResponseBody
import com.rezende.startApp.domain.remote.ApiConstants
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query
import java.util.concurrent.TimeUnit

interface Service {

    companion object {
        const val API_KEY = "5e562da2d1844063aae3324596fe9b2c"

        fun newInstance(url: String): Service {
            val okHttpClient = getOkHttpClient()
            val retrofit = getRetrofit(okHttpClient, url)
            return retrofit.create(Service::class.java)
        }

        private fun getOkHttpClient(): OkHttpClient {
            val interceptor = HttpLoggingInterceptor()
            interceptor.level = if (BuildConfig.DEBUG) HttpLoggingInterceptor.Level.BODY
            else HttpLoggingInterceptor.Level.NONE

            return OkHttpClient.Builder()
                .readTimeout(5000, TimeUnit.MILLISECONDS)
                .addNetworkInterceptor(StethoInterceptor())
                .addInterceptor(interceptor)
                .addInterceptor { chain ->
                    var newRequest = chain.request()
                    newRequest = newRequest.newBuilder().build()
                    chain.proceed(newRequest)
                }
                .build()
        }

        private fun getRetrofit(okHttpClient: OkHttpClient, url: String): Retrofit {
            return Retrofit.Builder()
                .client(okHttpClient)
                .addConverterFactory(GsonConverterFactory.create(GsonBuilder().create()))
                .baseUrl(url)
                .build()
        }
    }

    @GET(ApiConstants.GAMES_LIST_MAIN)
    suspend fun fetchTrendingGames(
        @Query("key") apiKey: String = API_KEY,
        @Query("page") page: Int,
        @Query("page_size") pageSize: Int,
        @Query("ordering") ordering: String = RequestOrdering.RELEVANCE.tag,
        @Query("discover") discover: Boolean =true,
    ): GamesResponseBody

    @GET(ApiConstants.GAME_ID)
    suspend fun getGameDetails(
        @Path("id") gameId: String,
        @Query("key") apiKey: String = API_KEY,
    ): GameDetails

    @GET(ApiConstants.SCREENSHOTS)
    suspend fun getScreenshots(
        @Path("game_pk") gamePk: String,
        @Query("page_size") pageSize: Int = 10,
        @Query("key") apiKey: String = API_KEY,
    ): ScreenshotsResponseBody
}