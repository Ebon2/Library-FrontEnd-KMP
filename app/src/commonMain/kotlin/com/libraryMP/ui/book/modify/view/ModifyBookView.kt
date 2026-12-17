package com.libraryMP.ui.book.modify.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.libraryMP.ui.book.common.components.BookData
import com.libraryMP.ui.book.common.components.DateRow
import com.libraryMP.ui.book.common.components.DetailsPanel
import com.libraryMP.ui.book.common.state.BookDetailsData
import com.libraryMP.ui.book.common.state.BookModifiableState
import com.libraryMP.ui.common.view.PreviewWrapper
import com.libraryMP.ui.book.modify.state.BookModifyEvent
import com.libraryMP.ui.book.modify.viewmodel.BookModifyViewModel
import com.libraryMP.ui.common.component.ParseState
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.koinInject
import org.koin.core.parameter.parametersOf

@Composable
fun ModifyBookView(
    bookId: String?,
    onSave: (String) -> Unit,
    modifier: Modifier = Modifier,
    bookModifyViewModel: BookModifyViewModel = koinInject(
        parameters = { parametersOf(bookId) }
    ),
) {
    val state by bookModifyViewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        bookModifyViewModel.uiEvent.collect { event ->
            when (event) {
                is BookModifyEvent.NavigateToDetails -> onSave(event.bookId)
            }
        }
    }

    Box(
        modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        ModifyBookContentLayout(
            state = state.data,
            isButtonEnabled = state.data.isButtonEnabled,
            onSave = bookModifyViewModel::save,
            onChangeTitle = bookModifyViewModel::setTitle,
            onChangeAuthor = bookModifyViewModel::setAuthor,
            onChangeTotalAccount = bookModifyViewModel::setTotalAccount,
            onChangeDay = bookModifyViewModel::setDay,
            onChangeMonth = bookModifyViewModel::setMonth,
            onChangeYear = bookModifyViewModel::setYear,
            onChangeSize = bookModifyViewModel::setSize,
            onChangeType = bookModifyViewModel::setType,
            onChangeTypography = bookModifyViewModel::setTypography,
            onChangeEditorial = bookModifyViewModel::setEditorial,
            onChangePages = bookModifyViewModel::setPages,
            onChangePasteType = bookModifyViewModel::setPasteType,
        )

        ParseState(state.status, bookModifyViewModel::resetError)
    }
}

@Composable
fun ModifyBookContentLayout(
    state: BookModifiableState,
    isButtonEnabled: Boolean,
    onSave: () -> Unit,
    onChangeTitle: (String) -> Unit,
    onChangeAuthor: (String) -> Unit,
    onChangeTotalAccount: (String) -> Unit,
    onChangeDay: (String) -> Unit,
    onChangeMonth: (String) -> Unit,
    onChangeYear: (String) -> Unit,
    onChangeSize: (String) -> Unit,
    onChangeType: (String) -> Unit,
    onChangeTypography: (String) -> Unit,
    onChangeEditorial: (String) -> Unit,
    onChangePages: (String) -> Unit,
    onChangePasteType: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        BookData(
            title = state.title,
            author = state.author,
            onChangeTitle = onChangeTitle,
            onChangeAuthor = onChangeAuthor,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = state.totalAccount?.toString() ?: "",
            onValueChange = onChangeTotalAccount,
            label = { Text(text = "Available Items") },
            modifier = Modifier.fillMaxWidth()
        )

        DateRow(
            day = state.day?.toString() ?: "",
            month = state.month?.toString() ?: "",
            year = state.year?.toString() ?: "",
            onChangeDay = onChangeDay,
            onChangeMonth = onChangeMonth,
            onChangeYear = onChangeYear,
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
            onClick = onSave,
            enabled = isButtonEnabled,
            modifier = Modifier.padding(top = 8.dp)
        ) {
            Text("Save")
        }
    }
}

@Preview
@Composable
private fun ModifyBookViewPreview() = PreviewWrapper {
    ModifyBookContentLayout(
        state = BookModifiableState(
            title = "Title Test",
            author = "Author Test",
            totalAccount = 1,
            day = 1,
            month = 1,
            year = 1,
            bookDetailsData = BookDetailsData.Digital()
        ),
        isButtonEnabled = true,
        onSave = {},
        onChangeTitle = {},
        onChangeAuthor = {},
        onChangeTotalAccount = {},
        onChangeDay = {},
        onChangeMonth = {},
        onChangeYear = {},
        onChangeSize = {},
        onChangeType = {},
        onChangeTypography = {},
        onChangeEditorial = {},
        onChangePages = {},
        onChangePasteType = {}
    )
}