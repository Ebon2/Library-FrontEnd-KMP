package com.libraryMP.ui.loan.details.components

import androidx.compose.runtime.Composable
import com.libraryMP.domain.loan.model.Loan
import com.libraryMP.ui.common.component.ReadOnlyField

@Composable
fun LoanDetailsAdminDetails(
    loan: Loan
){
    listOf(
        Pair(loan.bookId.toString(), "Book id"),
        Pair(loan.userId.toString(), "User id"),
        Pair(loan.id.toString(), "Loan id"),
    ).forEach { (value, label) ->
        ReadOnlyField(
            value = value,
            label = label
        )
    }
}