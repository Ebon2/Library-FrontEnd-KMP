package com.libraryMP.ui.login.state

sealed interface LoginEvent {
    data object NavigateToMainView: LoginEvent
}
