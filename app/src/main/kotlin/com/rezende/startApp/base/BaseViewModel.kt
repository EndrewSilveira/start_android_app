package com.rezende.startApp.base

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.net.SocketTimeoutException

/**
 * Parent class for all ViewModels in the app
 *
 * @param dispatcher - The CoroutineDispatcher is injected in the ViewModel for unit testing purposes
 */
abstract class BaseViewModel(
    savedStateHandle: SavedStateHandle,
    private val dispatcher: CoroutineDispatcher
) : ViewModel() {

    protected fun defaultLaunch(
        exceptionHandler: ((Throwable) -> Unit)? = null,
        function: suspend CoroutineScope.() -> Unit
    ): Job {
        return viewModelScope.launch(dispatcher) {
            // add loader listener
            try {
                function()
            } catch (e: Throwable) {
                val wasHandledByDefault = defaultExceptionHandler(e)

                if(!wasHandledByDefault){
                    exceptionHandler?.invoke(e)
                }
            } finally {
                // add loader listener
            }
        }
    }

    private fun defaultExceptionHandler(e: Throwable): Boolean {
        e.printStackTrace()

        if ((e is HttpException && (e.code() == 502 || e.code() == 504)) || e is SocketTimeoutException) {
            Log.i("DefaultExceptionHandler - HttpException", "${e.message}")
            return true
        }

        return false
    }
}