package com.libraryMP.ui.login.state

import com.libraryMP.ui.common.status.Status

data class LoginViewState(
    val status: Status = Status.Idle,
    val username: String = "",
    val pw: String = ""
)
