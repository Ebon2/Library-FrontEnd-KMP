package com.libraryMP.ui.book.create.state

import com.libraryMP.ui.book.common.state.BookModifiableState

sealed interface BookCreateEvent {
    data class NavigateToDetails(val bookId: String): BookCreateEvent
}
