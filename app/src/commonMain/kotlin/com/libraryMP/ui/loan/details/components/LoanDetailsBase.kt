package com.libraryMP.ui.loan.details.components

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.libraryMP.domain.loan.model.Loan
import com.libraryMP.ui.common.component.ReadOnlyField


@Composable
fun LoanDetailsBase(
    loan: Loan,
    modifier: Modifier = Modifier
) = Column(modifier = modifier){
    listOf(
        Pair(loan.username, "Username"),
        Pair(loan.bookTitle, "Book title"),
        Pair(loan.status.toString(), "Status"),
        Pair(loan.creationDate.toString(), "Creation date"),
    ).forEach { (value, label) ->
        ReadOnlyField(
            value = value,
            label = label
        )
    }
}