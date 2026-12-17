package com.libraryMP.ui.loan.search.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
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
import com.libraryMP.ui.loan.search.components.LoanAdminSearch
import com.libraryMP.ui.loan.search.components.LoanResultList
import com.libraryMP.ui.loan.search.state.LoanSearchEvent
import com.libraryMP.ui.loan.search.viewmodel.LoanSearchViewModel
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun LoanSearchView(
    modifier: Modifier = Modifier,
    onSeeDetails: (String) -> Unit,
    loanSearchViewModel: LoanSearchViewModel = koinViewModel(),
) = Box(modifier = modifier) {
    val state by loanSearchViewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        loanSearchViewModel.uiEvent.collect { event ->
            when(event) {
                is LoanSearchEvent.NavigateToDetails -> onSeeDetails(event.loanId)
            }
        }
    }

    LoanSearchContentLayout(
        loanList = state.data.results,
        selectedLoanId = state.data.selectedLoanId,
        isAdmin = state.data.isAdmin,
        onSelectItem = { id ->  loanSearchViewModel.setSelectedLoanId(id) },
        username = state.data.userNameSearch,
        onChangeUsername = loanSearchViewModel::setUserName,
        onSearch = loanSearchViewModel::findLoans,
        onSearchOwn = loanSearchViewModel::findMyLoans,
        onSeeDetails = { state.data.selectedLoanId?.let(onSeeDetails) },
        modifier = Modifier.fillMaxSize(),
    )

    ParseState(state.status, loanSearchViewModel::resetError)
}

@Composable
fun LoanSearchContentLayout(
    loanList: List<Loan>,
    selectedLoanId: String?,
    isAdmin: Boolean,
    onSelectItem: (String) -> Unit,
    username: String,
    onChangeUsername: (String) -> Unit,
    onSearch: () -> Unit,
    onSearchOwn: () -> Unit,
    modifier: Modifier = Modifier,
    onSeeDetails: () -> Unit,
) {
    Column(
        modifier = modifier
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (isAdmin)
            LoanAdminSearch(username, onChangeUsername, onSearch)

        OutlinedButton(
            onClick = onSearchOwn,
        ) {
            Text("My loans")
        }

        OutlinedButton(
            onClick = onSeeDetails,
        ) {
            Text("See details")
        }

        LoanResultList(
            loanList = loanList,
            selectedLoanId = selectedLoanId,
            onSelectItem = onSelectItem,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Preview
@Composable
fun LoanSearchViewPreview() = PreviewWrapper(
    contentAlignment = Alignment.TopCenter,
    isDarkMode = true
) {
    LoanSearchContentLayout(
        loanList = (1..10).map { i ->
            Loan.testLoan(
                username = "Usuario #$i",
                bookTitle = "Libro #$i",
                status = if (i % 2 == 0) LoanStatus.RETURNED else LoanStatus.ACTIVE
            )
        },
        selectedLoanId = null,
        isAdmin = false,
        onSelectItem = { },
        username = "johndoe",
        onChangeUsername = { },
        onSearch = { },
        onSearchOwn = { },
        onSeeDetails = { },
        modifier = Modifier.padding(10.dp),
    )
}