package com.libraryMP.ui.loan.search.state

import com.libraryMP.domain.loan.model.Loan

data class LoanSearchStatus(
    val userNameSearch: String = "",
    val selectedLoanId: String? = null,
    val results: List<Loan> = emptyList(),
    val isAdmin: Boolean = false,
) {}