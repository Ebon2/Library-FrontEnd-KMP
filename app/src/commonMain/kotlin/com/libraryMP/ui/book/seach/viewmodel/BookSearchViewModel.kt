package com.libraryMP.ui.book.seach.viewmodel

import androidx.lifecycle.viewModelScope
import com.libraryMP.domain.book.repository.BookRepository
import com.libraryMP.ui.book.seach.state.BookSearchEvent
import com.libraryMP.ui.common.status.Status
import com.libraryMP.ui.book.seach.state.BookSearchStatus
import com.libraryMP.ui.common.viewmodel.ViewModelWithStateAndEvents
import com.libraryMP.util.toUuid
import kotlinx.coroutines.launch
import kotlin.uuid.Uuid

class BookSearchViewModel(
    private val bookRepository: BookRepository
) : ViewModelWithStateAndEvents<BookSearchStatus, BookSearchEvent>(BookSearchStatus()) {

    init {
        findBooks()
    }

    fun setSelectedBook(bookId: String) = updateData { it.copy(selectedBookId = bookId) }
    fun setBookName(name: String) = updateData { it.copy(bookName = name) }
    fun setType(type: String) = updateData {
        it.copy(
            typeSelected = it.typeSelected.mapValues { (k, v) ->
                if (k == type) !v else v
            }
        )
    }

    fun deleteBook(id: Uuid) {
        if (currentState.status is Status.Loading) return

        setLoading()

        viewModelScope.launch {
            bookRepository.delete(id)
                .handleStatus {
                    findBooks()
                }
        }
    }

    fun findBooks() {
        if (currentState.status is Status.Loading) return

        setLoading()

        val searchName = currentState.data.bookName
        val selectedTypes = currentState.data.typeSelected
            .filterValues { it }
            .keys
            .toList()

        viewModelScope.launch {
            bookRepository.findByNameAndType(searchName, selectedTypes)
                .handleStatus { result ->
                    updateData {
                        it.copy( bookList = result )
                    }
                }
        }
    }

    fun onNewBookClicked() {
        viewModelScope.launch {
            sendEvent(BookSearchEvent.NavigateToNew)
        }
    }

    fun onDetailsSelectedBook() {
        val selectedId = currentState.data.selectedBookId ?: return

        viewModelScope.launch {
            sendEvent(BookSearchEvent.NavigateToDetails(selectedId))
        }
    }

    fun onUpdateSelectedBook() {
        val selectedId = currentState.data.selectedBookId ?: return

        viewModelScope.launch {
            sendEvent(BookSearchEvent.NavigateToUpdate(selectedId))
        }
    }

    fun onDeleteSelectedBook() {
        val uuid = currentState.data.selectedBookId?.toUuid() ?: return setError("ID no válido")

        setLoading()

        viewModelScope.launch {
            bookRepository.delete(uuid).handleStatus {
                findBooks()
            }
        }
    }
}