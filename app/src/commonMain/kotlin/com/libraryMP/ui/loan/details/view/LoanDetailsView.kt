package com.libraryMP.ui.loan.details.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.libraryMP.domain.loan.model.Loan
import com.libraryMP.domain.loan.model.LoanStatus
import com.libraryMP.ui.common.view.PreviewWrapper
import com.libraryMP.ui.common.component.ParseState
import com.libraryMP.ui.loan.details.components.LoanDetailsAdminDetails
import com.libraryMP.ui.loan.details.components.LoanDetailsBase
import com.libraryMP.ui.loan.details.components.LoanDetailsButtonLayer
import com.libraryMP.ui.loan.details.state.LoanDetailsEvent
import com.libraryMP.ui.loan.details.state.LoanDetailsStatus
import com.libraryMP.ui.loan.details.viewmodel.LoanDetailsViewModel
import kotlinx.datetime.LocalDate
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.koinInject
import org.koin.core.parameter.parametersOf
import kotlin.uuid.Uuid

@Composable
fun LoanDetailsView(
    loanId: String?,
    onDelete: () -> Unit,
    onRemove: () -> Unit,
    modifier: Modifier = Modifier,
    loanDetailsViewModel: LoanDetailsViewModel = koinInject(
        parameters = { parametersOf(loanId) }
    ),
) {
    val state by loanDetailsViewModel.state.collectAsStateWithLifecycle()

    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        LoanDetailsLayout(
            state = state.data,
            modifier = Modifier.fillMaxSize(),
            onClickReturn = loanDetailsViewModel::setReturnedLoan,
            onClickRemove = loanDetailsViewModel::removeLoan,
            onClickDelete = loanDetailsViewModel::deleteLoan,
        )

        ParseState(state.status, loanDetailsViewModel::resetError)

        LaunchedEffect(Unit) {
            loanDetailsViewModel.uiEvent.collect { event ->
                when (event) {
                    LoanDetailsEvent.DeletedLoan -> onDelete()
                    LoanDetailsEvent.RemoveLoan -> onRemove()
                }
            }
        }
    }
}

@Composable
fun LoanDetailsLayout(
    state: LoanDetailsStatus,
    onClickReturn: () -> Unit,
    onClickRemove: () -> Unit,
    onClickDelete: () -> Unit,
    modifier: Modifier = Modifier,
) {
    state.loan?.let { loan ->
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp),
            modifier = modifier.padding(16.dp)
        ) {
            LoanDetailsBase(loan)

            if(state.isAdmin) {
                LoanDetailsAdminDetails(loan)
            }

            LoanDetailsButtonLayer(
                isAdmin = state.isAdmin,
                onClickReturn = onClickReturn,
                modifier = Modifier.fillMaxWidth(),
                onClickRemove = onClickRemove,
                onClickDelete = onClickDelete,
            )
        }
    }
}

@Preview
@Composable
fun LoanDetailsViewPreview() = PreviewWrapper(isDarkMode = true) {
    LoanDetailsLayout(
        LoanDetailsStatus(
            loan = Loan(
                id = Uuid.random(),
                bookId = Uuid.random(),
                userId = Uuid.random(),
                bookTitle = "Libro random",
                username = "Usuario Random",
                status = LoanStatus.ACTIVE,
                creationDate = LocalDate(2025, 10, 22),
            ),
            isAdmin = true,
        ),
        onClickReturn = { },
        onClickRemove = { },
        onClickDelete = { },
    )
}
