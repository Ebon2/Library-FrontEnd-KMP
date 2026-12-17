package com.libraryMP.ui.book.seach.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.libraryMP.domain.book.model.DigitalBook
import com.libraryMP.domain.book.model.PhysicalBook
import com.libraryMP.ui.common.view.PreviewWrapper
import com.libraryMP.ui.book.seach.component.BookButtonLayer
import com.libraryMP.ui.book.seach.component.BookResultList
import com.libraryMP.ui.book.seach.component.BookSearchContent
import com.libraryMP.ui.book.seach.state.BookSearchEvent
import com.libraryMP.ui.book.seach.state.BookSearchStatus
import com.libraryMP.ui.book.seach.viewmodel.BookSearchViewModel
import com.libraryMP.ui.common.component.ParseState
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun BookSearchView(
    onDetails: (String) -> Unit,
    onClickUpdate: (String) -> Unit,
    onClickNew: () -> Unit,
    modifier: Modifier = Modifier,
    bookSearchViewModel: BookSearchViewModel = koinViewModel()
) = Box(
    modifier = modifier.fillMaxSize(),
    contentAlignment = Alignment.Center
) {
    val state by bookSearchViewModel.state.collectAsState()

    LaunchedEffect(Unit) {
        bookSearchViewModel.uiEvent.collect { event ->
            when (event) {
                is BookSearchEvent.NavigateToDetails -> onDetails(event.bookId)
                is BookSearchEvent.NavigateToNew -> onClickNew()
                is BookSearchEvent.NavigateToUpdate -> onClickUpdate(event.bookId)
            }
        }
    }

    BookSearchContentLayout(
        state = state.data,
        onBookNameChanged = bookSearchViewModel::setBookName,
        onTypeSelected = bookSearchViewModel::setType,
        onFindClicked = bookSearchViewModel::findBooks,
        onSelectItem = bookSearchViewModel::setSelectedBook,
        onDeleteBook = bookSearchViewModel::onDeleteSelectedBook,
        onDetails = bookSearchViewModel::onDetailsSelectedBook,
        onClickUpdate = bookSearchViewModel::onUpdateSelectedBook,
        onClickNew = onClickNew,
    )

    ParseState(state.status, bookSearchViewModel::resetError)
}

@Composable
fun BookSearchContentLayout(
    state: BookSearchStatus,
    onBookNameChanged: (String) -> Unit,
    onTypeSelected: (String) -> Unit,
    onFindClicked: () -> Unit,
    onSelectItem: (String) -> Unit,
    onDeleteBook: () -> Unit,
    onDetails: () -> Unit,
    onClickUpdate: () -> Unit,
    onClickNew: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        BookSearchContent(
            bookName = state.bookName,
            typesSelected = state.typeSelected,
            onBookNameChanged = onBookNameChanged,
            onTypeSelected = onTypeSelected,
            onFindClicked = onFindClicked
        )

        BookResultList(
            bookList = state.bookList,
            selectedBookId = state.selectedBookId,
            modifier = Modifier.weight(1f),
            onSelectItem = onSelectItem
        )

        BookButtonLayer(
            onClickDelete = onDeleteBook,
            onClickUpdate = onClickUpdate,
            onClickNew = onClickNew,
            onClickDetails = onDetails
        )
    }
}

@Preview
@Composable
private fun BookSearchViewPreview() = PreviewWrapper {
    BookSearchContentLayout(
        state = BookSearchStatus(
            bookList = listOf(
                PhysicalBook.testBook(title = "Book1"),
                DigitalBook.testBook(title = "Book2"),
                DigitalBook.testBook(title = "Book3"),
                DigitalBook.testBook(title = "Book4"),
                DigitalBook.testBook(title = "Book5"),
            )
        ),
        onBookNameChanged = {},
        onTypeSelected = {},
        onFindClicked = {},
        onSelectItem = {},
        onDeleteBook = {},
        onDetails = {},
        onClickUpdate = {},
        onClickNew = {}
    )
}
