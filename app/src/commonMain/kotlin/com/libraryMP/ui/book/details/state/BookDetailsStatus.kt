package com.libraryMP.ui.book.details.state

import com.libraryMP.domain.book.model.Book
import com.libraryMP.ui.common.status.Status

data class BookDetailsStatus(
    val book: Book? = null,
    val isAdmin: Boolean = false,
){
}