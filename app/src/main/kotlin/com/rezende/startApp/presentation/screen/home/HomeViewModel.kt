package com.rezende.startApp.presentation.screen.home

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.rezende.startApp.base.BaseViewModel
import com.rezende.startApp.domain.models.game.GameItem
import com.rezende.startApp.domain.use_case.get_comics.GetTrendingGamesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    dispatcher: CoroutineDispatcher,
    private val getTrendingGamesUseCase: GetTrendingGamesUseCase
): BaseViewModel(savedStateHandle, dispatcher) {

    private val _state = mutableStateOf(HomeState())
    val state: State<HomeState> = _state

    fun getTopRatedGamesUseCase(): Flow<PagingData<GameItem>> {
         return getTrendingGamesUseCase.invoke().cachedIn(viewModelScope)
    }

    fun invalidateList() {
        getTrendingGamesUseCase.invalidate()
    }
}