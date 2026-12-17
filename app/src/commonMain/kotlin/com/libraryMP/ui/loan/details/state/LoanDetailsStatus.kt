package com.libraryMP.ui.loan.details.state

import com.libraryMP.domain.loan.model.Loan

data class LoanDetailsStatus(
    val loan: Loan? = null,
    val isAdmin: Boolean = false,
)
