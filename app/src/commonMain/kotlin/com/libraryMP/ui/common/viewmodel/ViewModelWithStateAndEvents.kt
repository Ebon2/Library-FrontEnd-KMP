package com.libraryMP.ui.common.viewmodel

import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow

abstract class ViewModelWithStateAndEvents<T, E>(initialData: T)
    : ViewModelWithState<T>(initialData) {

    private val _uiEventPublisher = Channel<E>()
    val uiEvent = _uiEventPublisher.receiveAsFlow()

    suspend fun sendEvent(element: E) {
        _uiEventPublisher.send(element)
    }
}