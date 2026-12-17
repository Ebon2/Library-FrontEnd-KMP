package com.libraryMP.di

import com.libraryMP.domain.config.AppConfiguration
import com.libraryMP.domain.config.SessionStorage
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val configModule = module {
    singleOf(::AppConfiguration)
    singleOf(::SessionStorage)
}