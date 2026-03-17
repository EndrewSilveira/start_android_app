package com.rezende.startApp.di

import com.rezende.startApp.BuildConfig
import com.rezende.startApp.data.remote.Service
import com.rezende.startApp.data.repository.details.GameDetailsRepositoryImpl
import com.rezende.startApp.data.repository.games.GamesRepositoryImpl
import com.rezende.startApp.domain.repository.details.GameDetailsRepository
import com.rezende.startApp.domain.repository.games.GamesRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ApplicationModule {

    @Provides
    @Singleton
    fun providesServiceApi(): Service {
        return Service.newInstance(BuildConfig.BASE_URL)
    }

    @Provides
    @Singleton
    fun provideGamesRepository(service: Service): GamesRepository {
        return GamesRepositoryImpl(service)
    }

    @Provides
    @Singleton
    fun provideGameRepository(service: Service): GameDetailsRepository {
        return GameDetailsRepositoryImpl(service)
    }
}