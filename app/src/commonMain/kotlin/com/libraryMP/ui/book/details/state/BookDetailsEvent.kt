package com.libraryMP.ui.book.details.state

sealed interface BookDetailsEvent {
    data class NavigateToLoanDetails(val loanId: String) : BookDetailsEvent
}