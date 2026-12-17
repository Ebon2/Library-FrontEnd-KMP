package com.libraryMP.di

import com.libraryMP.repository.BookRepositoryImpl
import com.libraryMP.repository.LoanRepositoryImpl
import com.libraryMP.repository.UserRepositoryImpl
import com.libraryMP.domain.book.repository.BookRepository
import com.libraryMP.domain.loan.repository.LoanRepository
import com.libraryMP.domain.user.repository.UserRepository
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val repositoryModule = module {
    singleOf(::BookRepositoryImpl) { bind<BookRepository>() }
    singleOf(::LoanRepositoryImpl) { bind<LoanRepository>() }
    singleOf(::UserRepositoryImpl) { bind<UserRepository>() }
}