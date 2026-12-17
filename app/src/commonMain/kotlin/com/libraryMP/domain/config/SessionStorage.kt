package com.libraryMP.domain.config

import kotlin.uuid.Uuid

class SessionStorage {
    var id: Uuid? = null
    var userName: String? = null
    var password: String? = null
    var isAdmin: Boolean = false

    val isLoggedIn: Boolean
        get() = userName != null && password != null && id != null

    fun clearSession() {
        id = null
        userName = null
        password = null
        isAdmin = false
    }
}