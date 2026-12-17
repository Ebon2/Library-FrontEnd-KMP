package com.libraryMP.ui.loan.details.state

sealed interface LoanDetailsEvent {
    data object DeletedLoan: LoanDetailsEvent
    data object RemoveLoan : LoanDetailsEvent
}
