package com.libraryMP.di

import io.ktor.client.engine.HttpClientEngine

fun interface HttpDependency {
    fun getHttpEngine() : HttpClientEngine
}