package com.libraryMP.ui.book.details.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.libraryMP.domain.book.model.PhysicalBook
import com.libraryMP.ui.common.view.PreviewWrapper
import com.libraryMP.ui.book.details.component.BookDetailsPanel
import com.libraryMP.ui.book.details.component.BookInfo
import com.libraryMP.ui.book.details.component.BookItemsInfo
import com.libraryMP.ui.book.details.state.BookDetailsEvent
import com.libraryMP.ui.book.details.state.BookDetailsStatus
import com.libraryMP.ui.book.details.viewmodel.BookDetailsViewModel
import com.libraryMP.ui.common.component.ParseState
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.koinInject
import org.koin.core.parameter.parametersOf

@Composable
fun BookDetailsView(
    bookId: String?,
    onCorrectCreate: (String) -> Unit,
    modifier: Modifier = Modifier,
    bookDetailsViewModel: BookDetailsViewModel = koinInject(
        parameters = { parametersOf(bookId) }
    ),
) {
    val state by bookDetailsViewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        bookDetailsViewModel.uiEvent.collect { event ->
            when (event) {
                is BookDetailsEvent.NavigateToLoanDetails -> onCorrectCreate(event.loanId)
            }
        }
    }

    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        BookDetailsLayout(
            state = state.data,
            isAdmin = state.data.isAdmin,
            modifier = Modifier.fillMaxSize(),
            onCreateLoan = bookDetailsViewModel::createLoan
        )

        ParseState(state.status, bookDetailsViewModel::resetError)

    }
}

@Composable
fun BookDetailsLayout(
    state: BookDetailsStatus,
    isAdmin: Boolean,
    onCreateLoan: () -> Unit,
    modifier: Modifier = Modifier,
) {
    state.book?.let { book ->
        Column (
            modifier = modifier
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(46.dp)
        ) {
            BookInfo(book = book)

            BookItemsInfo(
                isAdmin = isAdmin,
                availableItems = book.availableItems.toString(),
                activeLoans = book.activeLoans.toString(),
                totalAccount = book.totalAccount.toString()
            )

            BookDetailsPanel(book = book)


            Button(
                onClick = onCreateLoan,
            ) {
                Text("Get In Loan")
            }
        }
    }
}

@Preview
@Composable
private fun BookDetailsViewPreview() = PreviewWrapper {
    BookDetailsLayout(
        state = BookDetailsStatus(
            book = PhysicalBook.testBook(
                title = "Title Text",
                author = "Author Text",
                dedicatory = "Dedicatory Editorial",
                pasteType = "HARD"
            )
        ),
        isAdmin = true,
        onCreateLoan = {}
    )
}