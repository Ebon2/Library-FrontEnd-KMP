package com.libraryMP.ui.loan.search.state

sealed interface LoanSearchEvent {
    data class NavigateToDetails(val loanId: String): LoanSearchEvent
}
