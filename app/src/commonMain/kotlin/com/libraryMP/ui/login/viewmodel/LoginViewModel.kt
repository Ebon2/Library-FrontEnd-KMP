package com.libraryMP.ui.login.viewmodel

import androidx.lifecycle.viewModelScope
import com.libraryMP.domain.user.repository.UserRepository
import com.libraryMP.ui.common.viewmodel.ViewModelWithStateAndEvents
import kotlinx.coroutines.launch
import com.libraryMP.ui.login.state.LoginViewState
import com.libraryMP.ui.common.status.Status
import com.libraryMP.ui.login.state.LoginEvent

class LoginViewModel(
    private val userRepository: UserRepository
): ViewModelWithStateAndEvents<LoginViewState, LoginEvent>(LoginViewState()) {

    fun login() {
        if (currentState.status is Status.Loading) return

        setLoading()

        val currentData = currentState.data

        viewModelScope.launch {
            userRepository.login(
                username = currentData.username,
                password = currentData.pw
            ).handleStatus {
                sendEvent(LoginEvent.NavigateToMainView)
            }
        }
    }

    fun setUsername(username: String){
        updateData { it.copy( username = username ) }
    }

    fun setPw(pw: String){
        updateData { it.copy( pw = pw ) }
    }
}