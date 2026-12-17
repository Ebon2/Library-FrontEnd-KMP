package com.libraryMP.ui.book.create.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.libraryMP.ui.book.common.components.BookData
import com.libraryMP.ui.book.common.components.DateRow
import com.libraryMP.ui.book.common.components.DetailsPanel
import com.libraryMP.ui.book.common.state.BookDetailsData
import com.libraryMP.ui.book.common.state.BookModifiableState
import com.libraryMP.ui.common.view.PreviewWrapper
import com.libraryMP.ui.book.create.component.DetailsSelector
import com.libraryMP.ui.book.create.state.BookCreateEvent
import com.libraryMP.ui.book.create.viewmodel.BookCreateViewModel
import com.libraryMP.ui.common.component.ParseState
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun CreateBookView(
    onCorrectCreate: (String) -> Unit,
    modifier: Modifier = Modifier,
    bookCreateViewModel: BookCreateViewModel = koinViewModel(),
) {
    val state by bookCreateViewModel.state.collectAsState()


    LaunchedEffect(Unit) {
        bookCreateViewModel.uiEvent.collect { event ->
            when (event) {
                is BookCreateEvent.NavigateToDetails -> onCorrectCreate(event.bookId)
            }
        }
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CreateBookViewLayout(
            state = state.data,
            onChangeTitle = bookCreateViewModel::setTitle,
            onChangeAuthor = bookCreateViewModel::setAuthor,
            onChangeDay = bookCreateViewModel::setDay,
            onChangeMonth = bookCreateViewModel::setMonth,
            onChangeYear = bookCreateViewModel::setYear,
            onSelectPhy = bookCreateViewModel::selectPhysicalFormat,
            onSelectDig = bookCreateViewModel::selectDigitalFormat,
            onChangeSize = bookCreateViewModel::setSize,
            onChangeType = bookCreateViewModel::setType,
            onChangeTypography = bookCreateViewModel::setTypography,
            onChangeEditorial = bookCreateViewModel::setEditorial,
            onChangePasteType = bookCreateViewModel::setPasteType,
            onChangePages = bookCreateViewModel::setPages,
            onCreate = bookCreateViewModel::createBook,
            modifier = Modifier.padding(16.dp).fillMaxSize()
        )

        ParseState(state.status, bookCreateViewModel::resetError)
    }
}

@Composable
fun CreateBookViewLayout(
    state: BookModifiableState,
    onChangeTitle: (String) -> Unit,
    onChangeAuthor: (String) -> Unit,
    onChangeDay: (String) -> Unit,
    onChangeMonth: (String) -> Unit,
    onChangeYear: (String) -> Unit,
    onSelectPhy: () -> Unit,
    onSelectDig: () -> Unit,
    onChangeSize: (String) -> Unit,
    onChangeType: (String) -> Unit,
    onChangeTypography: (String) -> Unit,
    onChangeEditorial: (String) -> Unit,
    onChangePasteType: (String) -> Unit,
    onChangePages: (String) -> Unit,
    onCreate: () -> Unit,
    modifier: Modifier = Modifier
) {
    ElevatedCard(
        modifier = modifier
            .widthIn(max = 600.dp)
            .fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    BookData(
                        title = state.title,
                        author = state.author,
                        onChangeTitle = onChangeTitle,
                        onChangeAuthor = onChangeAuthor,
                        modifier = Modifier.fillMaxWidth()
                    )

                    DateRow(
                        day = state.day?.toString().orEmpty(),
                        month = state.month?.toString().orEmpty(),
                        year = state.year?.toString().orEmpty(),
                        onChangeDay = onChangeDay,
                        onChangeMonth = onChangeMonth,
                        onChangeYear = onChangeYear,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            DetailsSelector(
                bookType = state.bookDetailsData,
                onClickPhy = onSelectPhy,
                onClickDig = onSelectDig,
                modifier = Modifier.fillMaxWidth()
            )

            DetailsPanel(
                details = state.bookDetailsData,
                onChangeSize = onChangeSize,
                onChangeType = onChangeType,
                onChangeTypography = onChangeTypography,
                onChangeEditorial = onChangeEditorial,
                onChangePasteType = onChangePasteType,
                onChangePages = onChangePages,
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = onCreate,
                enabled = state.isButtonEnabled,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Create")
            }
        }
    }
}

@Preview
@Composable
private fun CreateBookViewPreview() = PreviewWrapper(isDarkMode = false) {
    CreateBookViewLayout(
        state = BookModifiableState(
            title = "Test Title",
            author = "Test Author",
            day = 1,
            month = 1,
            year = 1,
            bookDetailsData = BookDetailsData.Physical(
                pasteType = "Hard",
                pages = 10
            ),
        ),
        onChangeTitle = { },
        onChangeAuthor = { },
        onChangeDay = { },
        onChangeMonth = { },
        onChangeYear = { },
        onSelectPhy = { },
        onSelectDig = { },
        onChangeSize = { },
        onChangeType = { },
        onChangeTypography = { },
        onChangeEditorial = { },
        onChangePasteType = { },
        onChangePages = { },
        onCreate = { },
    )
}