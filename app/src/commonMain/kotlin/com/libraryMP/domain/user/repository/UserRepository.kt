package com.libraryMP.domain.user.repository

import com.libraryMP.domain.user.model.User

interface UserRepository {
    suspend fun login(username: String, password: String): Result<User>
}