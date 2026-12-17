package com.libraryMP.di

import org.koin.core.context.GlobalContext.startKoin
import org.koin.dsl.KoinAppDeclaration

fun initKoin(
    httpDependency: HttpDependency,
    baseUrl: String = "http://localhost:8080",
    appDeclaration: KoinAppDeclaration? = null
) {
    startKoin {
        appDeclaration?.invoke(this)
        modules(
            networkModule(httpDependency, baseUrl),
            configModule,
            repositoryModule,
            composeModule,
        )
    }
}