package com.libraryMP.ui.book.details.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.libraryMP.domain.book.model.Book
import com.libraryMP.domain.book.model.DigitalBook
import com.libraryMP.domain.book.model.PhysicalBook
import com.libraryMP.domain.book.model.PreviewBook
import com.libraryMP.ui.common.component.ReadOnlyField

@Composable
fun BookDetailsPanel(
    book: Book,
    modifier: Modifier = Modifier
) = Column(
    modifier = modifier,
    verticalArrangement = Arrangement.spacedBy(12.dp)
) {
    when (book) {
        is DigitalBook -> ShowDigitalDetails(details = book)
        is PhysicalBook -> ShowPhysicalDetails(details = book)
        is PreviewBook -> {}
    }
}

@Composable
fun BookInfo(
    book: Book,
    modifier: Modifier = Modifier
) =
Column(
    modifier = modifier.fillMaxWidth(),
    verticalArrangement = Arrangement.spacedBy(12.dp)
) {
    ReadOnlyField(label = "Title", value = book.title)
    ReadOnlyField(label = "Author", value = book.author)
    ReadOnlyField(label = "Total Count", value = book.totalAccount.toString())
    ReadOnlyField(label = "Publication Date", value = book.publicationDate.toString())
}

@Composable
private fun ShowPhysicalDetails(
    details: PhysicalBook,
    modifier: Modifier = Modifier
) = Column(
    modifier = modifier.fillMaxWidth(),
    verticalArrangement = Arrangement.spacedBy(12.dp)
) {
    ReadOnlyField(label = "Dedicatory / Editorial", value = details.dedicatory ?: "N/A")
    ReadOnlyField(label = "Paste Type", value = details.pasteType)
    ReadOnlyField(label = "Pages", value = details.pages.toString())
}


@Composable
private fun ShowDigitalDetails(
    details: DigitalBook,
    modifier: Modifier = Modifier
) = Column(
    modifier = modifier.fillMaxWidth(),
    verticalArrangement = Arrangement.spacedBy(12.dp)
) {
    ReadOnlyField(label = "Format", value = details.format)
    ReadOnlyField(label = "Size (MB)", value = "${details.sizeMb} MB")
    ReadOnlyField(label = "Typography", value = details.typography)
}

@Composable
fun BookItemsInfo(
    availableItems: String,
    totalAccount: String,
    activeLoans: String,
    modifier: Modifier = Modifier,
    isAdmin: Boolean = false,
) = Column(
    modifier = modifier.fillMaxWidth(),
    verticalArrangement = Arrangement.spacedBy(12.dp)
) {
    ReadOnlyField(label = "Available Items", value = availableItems)

    if (isAdmin) {
        ReadOnlyField(label = "Active Loans", value = activeLoans)
    }

    ReadOnlyField(label = "Total Account", value = totalAccount)
}