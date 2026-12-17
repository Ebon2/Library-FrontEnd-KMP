package com.libraryMP.ui.loan

import kotlinx.serialization.Serializable

object LoanPath {
    @Serializable
    data class Details(val loanId: String)

    @Serializable
    data object Search
}
