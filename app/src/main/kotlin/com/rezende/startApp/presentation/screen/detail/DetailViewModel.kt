package com.rezende.startApp.presentation.screen.detail

import androidx.lifecycle.SavedStateHandle
import com.rezende.startApp.base.BaseViewModel
import com.rezende.startApp.domain.use_case.get_data_map.GetGameDataMapUseCase
import com.rezende.startApp.domain.use_case.get_game_details.GetGameDetailsUseCase
import com.rezende.startApp.domain.use_case.get_screenshots.GetScreenshotsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    dispatcher: CoroutineDispatcher,
    private val getGameDetailsUseCase: GetGameDetailsUseCase,
    private val getGameDataMapUseCase: GetGameDataMapUseCase,
    private val getScreenshotsUseCase: GetScreenshotsUseCase
) : BaseViewModel(savedStateHandle, dispatcher) {

    private val _state = MutableStateFlow(DetailScreenState())
    val state: StateFlow<DetailScreenState> = _state

    fun getGameDetails(
        gameId: String,
        datePlaceholder: String,
        publisherPlaceholder: String,
        developerPlaceholder: String,
        ageRatingPlaceholder: String
    ) {
        defaultLaunch(
            exceptionHandler = {
                _state.value = _state.value.copy(isLoading = false, error = it.message.toString())
            }
        ) {
            _state.value = _state.value.copy(isLoading = true)

            val gameDetails = getGameDetailsUseCase.invoke(gameId)
            val dataMap = getGameDataMapUseCase.invoke(
                gameDetails = gameDetails,
                datePlaceholder = datePlaceholder,
                publisherPlaceholder = publisherPlaceholder,
                developerPlaceholder = developerPlaceholder,
                ageRatingPlaceholder = ageRatingPlaceholder
            )
            val screenshots = getScreenshotsUseCase.invoke(gameDetails.slug)

            val gameImages = mutableListOf<String>()

            gameDetails.backgroundImage?.let {
                gameImages.add(0, it)
            }

            gameImages.addAll(screenshots)

            _state.value = _state.value.copy(
                gameDetails = gameDetails.copy(
                    gameImages = gameImages
                ),
                gameDataMap = dataMap.entries.chunked(2),
                isLoading = false,
                isListEmpty = gameImages.isEmpty()
            )
        }
    }
}