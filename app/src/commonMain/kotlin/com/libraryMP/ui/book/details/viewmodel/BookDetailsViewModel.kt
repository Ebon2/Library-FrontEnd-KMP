package com.libraryMP.ui.book.details.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.libraryMP.domain.book.repository.BookRepository
import com.libraryMP.domain.config.SessionStorage
import com.libraryMP.domain.loan.repository.LoanRepository
import com.libraryMP.ui.book.BookPath
import com.libraryMP.ui.book.details.state.BookDetailsEvent
import com.libraryMP.ui.book.details.state.BookDetailsStatus
import com.libraryMP.ui.common.viewmodel.ViewModelWithStateAndEvents
import com.libraryMP.ui.common.status.Status
import com.libraryMP.util.toUuid
import kotlinx.coroutines.launch

class BookDetailsViewModel(
    bookId: String?,
    sessionStorage: SessionStorage,
    private val bookRepository: BookRepository,
    private val loanRepository: LoanRepository,
) : ViewModelWithStateAndEvents<BookDetailsStatus, BookDetailsEvent>(
    initialData = BookDetailsStatus(isAdmin = sessionStorage.isAdmin)
) {
    private val bookId = bookId.toUuid()

    init {
        loadBook()
    }

    private fun loadBook() {
        if (currentState.status is Status.Loading) return

        if (bookId == null) {
            setError("Book id is null")
            return
        }

        setLoading()

        viewModelScope.launch {
            bookRepository.findById(bookId).handleStatus { book ->
                    updateData { it.copy( book =  book ) }
            }
        }
    }

    fun createLoan() {
        val book = currentState.data.book

        if (book == null) {
            setError("No se puede prestar un libro no cargado")
            return
        }

        setLoading()

        viewModelScope.launch {
            loanRepository.create(book = book).handleStatus { result ->
                sendEvent(BookDetailsEvent.NavigateToLoanDetails(result.id.toString()))
            }
        }
    }
}