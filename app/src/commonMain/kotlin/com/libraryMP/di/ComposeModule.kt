package com.libraryMP.di

import com.libraryMP.ui.book.create.viewmodel.BookCreateViewModel
import com.libraryMP.ui.book.details.viewmodel.BookDetailsViewModel
import com.libraryMP.ui.book.modify.viewmodel.BookModifyViewModel
import com.libraryMP.ui.book.seach.viewmodel.BookSearchViewModel
import com.libraryMP.ui.loan.details.viewmodel.LoanDetailsViewModel
import com.libraryMP.ui.loan.search.viewmodel.LoanSearchViewModel
import com.libraryMP.ui.login.viewmodel.LoginViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

private val bookModule = module {
    viewModelOf(::BookSearchViewModel)
    viewModelOf(::BookCreateViewModel)

    viewModel { (bookId: String?) ->
        BookModifyViewModel(
            bookRepository = get(),
            bookId = bookId
        )
    }

    viewModel { (bookId: String?) ->
        BookDetailsViewModel(
            bookId = bookId,
            sessionStorage = get(),
            bookRepository = get(),
            loanRepository = get()
        )
    }
}

private val loanModule = module {
    viewModelOf(::LoanSearchViewModel)

    viewModel { (loanId: String?) ->
        LoanDetailsViewModel(
            loanRepository = get(),
            sessionStorage = get(),
            loanId = loanId
        )
    }
}

private val loginModule = module {
    viewModelOf(::LoginViewModel)
}

val composeModule = module {
    includes(bookModule, loanModule, loginModule)
}