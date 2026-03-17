package com.rezende.startApp.presentation.screen.splash

import androidx.lifecycle.SavedStateHandle
import com.rezende.startApp.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineDispatcher
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    dispatcher: CoroutineDispatcher
) : BaseViewModel(savedStateHandle, dispatcher)