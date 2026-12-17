package com.libraryMP.di

import com.libraryMP.api.AdminBooksApi
import com.libraryMP.api.AdminLoansApi
import com.libraryMP.api.AdminUsersApi
import com.libraryMP.api.BooksApi
import com.libraryMP.api.LoansApi
import com.libraryMP.api.UsersApi
import com.libraryMP.domain.config.SessionStorage
import com.libraryMP.model.ErrorResponse
import com.libraryMP.repository.ApiException
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.HttpResponseValidator
import io.ktor.client.plugins.ResponseException
import io.ktor.client.plugins.auth.Auth
import io.ktor.client.plugins.auth.providers.BasicAuthCredentials
import io.ktor.client.plugins.auth.providers.basic
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.dsl.module

fun networkModule(httpEngine: HttpDependency, baseUrl: String) = module {
    single {
        HttpClient(httpEngine.getHttpEngine()) {
            expectSuccess = true

            HttpResponseValidator {
                handleResponseExceptionWithRequest { exception, _ ->
                    val responseException = exception as? ResponseException
                        ?: return@handleResponseExceptionWithRequest

                    val errorBody = runCatching {
                        responseException.response.body<ErrorResponse>()
                    }.getOrNull()

                    if (errorBody != null) {
                        throw ApiException(errorBody)
                    }
                }
            }

            install(ContentNegotiation) {
                json(Json {
                    prettyPrint = true
                    isLenient = true
                    ignoreUnknownKeys = true
                })
            }

            install(Logging) {
                level = LogLevel.ALL
            }

            install(Auth){
                basic {
                    val sessionStorage: SessionStorage = get()
                    credentials {

                        val userName = sessionStorage.userName ?: ""
                        val password = sessionStorage.password ?: ""

                        BasicAuthCredentials(userName, password)
                    }

                    sendWithoutRequest { sessionStorage.isLoggedIn }
                }
            }
        }
    }

    single { UsersApi(baseUrl = baseUrl, httpClient = get()) }
    single { BooksApi(baseUrl = baseUrl, httpClient = get()) }
    single { LoansApi(baseUrl = baseUrl, httpClient = get()) }
    single { AdminUsersApi(baseUrl = baseUrl, httpClient = get()) }
    single { AdminBooksApi(baseUrl = baseUrl, httpClient = get()) }
    single { AdminLoansApi(baseUrl = baseUrl, httpClient = get()) }
}