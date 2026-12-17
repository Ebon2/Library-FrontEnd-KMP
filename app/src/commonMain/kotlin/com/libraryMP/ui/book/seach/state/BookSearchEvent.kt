package com.libraryMP.ui.book.seach.state

sealed interface BookSearchEvent {
    data class NavigateToDetails(val bookId: String): BookSearchEvent
    data class NavigateToUpdate(val bookId: String): BookSearchEvent
    data object NavigateToNew: BookSearchEvent
}