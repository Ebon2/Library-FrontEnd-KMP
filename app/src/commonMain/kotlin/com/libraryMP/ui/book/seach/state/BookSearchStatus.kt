package com.libraryMP.ui.book.seach.state

import com.libraryMP.domain.book.model.Book
import com.libraryMP.ui.common.status.Status

data class BookSearchStatus(
    val bookList: List<Book> = listOf(),
    val selectedBookId: String? = null,
    val bookName: String = "",
    val typeSelected: Map<String, Boolean> = mapOf(
        "Physical" to true,
        "Digital" to true,
    )
)
