package com.libraryMP.ui.book.modify.state

sealed interface BookModifyEvent {
    data class NavigateToDetails(val bookId: String): BookModifyEvent
}