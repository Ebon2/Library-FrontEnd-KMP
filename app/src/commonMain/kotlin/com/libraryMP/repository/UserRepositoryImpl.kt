package com.libraryMP.repository

import com.libraryMP.api.UsersApi
import com.libraryMP.domain.config.SessionStorage
import com.libraryMP.domain.user.model.User
import com.libraryMP.domain.user.repository.UserRepository
import com.libraryMP.model.UserView
import com.libraryMP.util.forceUuid
import com.libraryMP.util.runCatchingIO
import io.ktor.client.HttpClient
import io.ktor.client.plugins.auth.Auth
import io.ktor.client.plugins.auth.clearAuthTokens
import io.ktor.client.plugins.auth.providers.BasicAuthProvider
import io.ktor.client.plugins.plugin

class UserRepositoryImpl(
    private val userApiService: UsersApi,
    private val sessionStorage: SessionStorage,
    private val httpClient: HttpClient
): UserRepository {

    override suspend fun login(
        username: String,
        password: String
    ): Result<User> = runCatchingIO {
        sessionStorage.userName = username
        sessionStorage.password = password

        val result = userApiService
            .login()
            .body()
            .parse()

        sessionStorage.isAdmin = result.isAdmin
        sessionStorage.id = result.id
        result
    }.onFailure {
        sessionStorage.clearSession()
        httpClient.clearAuthTokens()
    }

    fun UserView.parse() = User(
        id = this.id.forceUuid(),
        userName = this.userName,
        mail = this.email,
        isAdmin = this.isAdmin
    )
}