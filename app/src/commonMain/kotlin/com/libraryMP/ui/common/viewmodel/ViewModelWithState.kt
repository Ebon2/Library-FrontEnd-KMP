package com.libraryMP.ui.common.viewmodel

import androidx.lifecycle.ViewModel
import com.libraryMP.ui.common.status.BaseStatus
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlin.coroutines.cancellation.CancellationException

abstract class ViewModelWithState<T>(
    initialData: T
) : ViewModel() {

    private val _state = MutableStateFlow(BaseStatus(data = initialData))
    val state: StateFlow<BaseStatus<T>> = _state.asStateFlow()

    protected val currentState: BaseStatus<T> get() = _state.value

    open fun resetError() =
        _state.update { it.setIdle() }

    protected fun setLoading() =
        _state.update { it.setLoading() }

    protected fun setIdle() =
        _state.update { it.setIdle() }

    protected fun setError(error: String?) =
        _state.update { it.setError(error) }

    protected fun updateData(transform: (T) -> T) =
        _state.update { it.copy(data = transform(it.data)) }

    protected fun updateState(transform: (BaseStatus<T>) -> BaseStatus<T>) =
        _state.update(transform)

    protected suspend fun <R> Result<R>.handleStatus(
        onError: (Throwable) -> Unit = { setError(it.message) },
        onSuccess: suspend (R) -> Unit
    ) {
        fold(
            onSuccess = {
                setIdle()
                onSuccess(it)
            },
            onFailure = {
                if (it is CancellationException) throw it
                onError(it)
            }
        )
    }
}