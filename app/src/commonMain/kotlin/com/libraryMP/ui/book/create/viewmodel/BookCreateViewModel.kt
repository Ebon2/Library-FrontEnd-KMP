package com.libraryMP.ui.book.create.viewmodel

import androidx.lifecycle.viewModelScope
import com.libraryMP.domain.book.repository.BookRepository
import com.libraryMP.domain.book.model.DigitalBook
import com.libraryMP.domain.book.model.PhysicalBook
import com.libraryMP.ui.common.status.Status
import com.libraryMP.ui.book.common.state.BookModifiableState
import com.libraryMP.ui.book.common.state.BookDetailsData
import com.libraryMP.ui.book.create.state.BookCreateEvent
import com.libraryMP.ui.common.viewmodel.ViewModelWithStateAndEvents
import kotlinx.coroutines.launch

class BookCreateViewModel(
    private val bookRepository: BookRepository,
) : ViewModelWithStateAndEvents<BookModifiableState, BookCreateEvent>(BookModifiableState()) {

    fun setTitle(title: String) {
        updateData { it.copy(title = title) }
    }

    fun setAuthor(author: String) {
        updateData { it.copy(author = author) }
    }

    fun setYear(year: String) {
        updateData { it.copy(year = year.toIntOrNull()) }
    }

    fun setMonth(month: String) {
        updateData { it.copy(month = month.toIntOrNull()) }
    }

    fun setDay(day: String) {
        updateData { it.copy(day = day.toIntOrNull()) }
    }

    fun selectPhysicalFormat() {
        if (currentState.data.bookDetailsData is BookDetailsData.Physical) return

        updateData {
            if (it.bookDetailsData !is BookDetailsData.Physical) {
                it.copy(bookDetailsData = BookDetailsData.Physical())
            } else it
        }
    }

    fun selectDigitalFormat() {
        if (currentState.data.bookDetailsData is BookDetailsData.Digital) return

        updateData {
            if (it.bookDetailsData !is BookDetailsData.Digital) {
                it.copy(bookDetailsData = BookDetailsData.Digital())
            } else it
        }
    }

    fun setPasteType(type: String) {
        updateData { currentState ->
            val currentDetails = currentState.bookDetailsData as? BookDetailsData.Physical
                ?: BookDetailsData.Physical()
            currentState.copy(bookDetailsData = currentDetails.copy(pasteType = type))
        }
    }

    fun setEditorial(editorial: String?) {
        updateData { currentState ->
            val currentDetails = currentState.bookDetailsData as? BookDetailsData.Physical
                ?: BookDetailsData.Physical()
            currentState.copy(bookDetailsData = currentDetails.copy(dedicatory = editorial))
        }
    }

    fun setPages(pages: String) {
        updateData { currentState ->
            val currentDetails = currentState.bookDetailsData as? BookDetailsData.Physical
                ?: BookDetailsData.Physical()
            currentState.copy(bookDetailsData = currentDetails.copy(pages = pages.toIntOrNull()))
        }
    }

    fun setTypography(typography: String) {
        updateData { currentState ->
            val currentDetails = currentState.bookDetailsData as? BookDetailsData.Digital
                ?: BookDetailsData.Digital()
            currentState.copy(bookDetailsData = currentDetails.copy(typography = typography))
        }
    }

    fun setType(type: String) {
        updateData { currentState ->
            val currentDetails = currentState.bookDetailsData as? BookDetailsData.Digital
                ?: BookDetailsData.Digital()
            currentState.copy(bookDetailsData = currentDetails.copy(format = type))
        }
    }

    fun setSize(size: String) {
        updateData { currentState ->
            val currentDetails = currentState.bookDetailsData as? BookDetailsData.Digital
                ?: BookDetailsData.Digital()
            currentState.copy(bookDetailsData = currentDetails.copy(sizeMb = size.toFloatOrNull()))
        }
    }

    fun createBook() {
        if (currentState.status is Status.Loading) return

        val actualData = currentState.data
        val date = actualData.validDate ?: return setError("Invalid Date")

        if (actualData.bookDetailsData is BookDetailsData.Empty) {
            setError("Empty book details")
            return
        }


        val book = when(actualData.bookDetailsData){
            is BookDetailsData.Digital -> {
                actualData.bookDetailsData.sizeMb ?: return setError("size must not be null")

                DigitalBook(
                    title = actualData.title,
                    author = actualData.author,
                    publicationDate = date,
                    totalAccount = actualData.totalAccount ?: 0,
                    activeLoans = 0,
                    availableItems = actualData.totalAccount ?: 0,
                    typography = actualData.bookDetailsData.typography,
                    format = actualData.bookDetailsData.format,
                    sizeMb = actualData.bookDetailsData.sizeMb,
                )
            }

            is BookDetailsData.Physical -> {
                actualData.bookDetailsData.pages ?: return setError("pages must not be null")

                PhysicalBook(
                    title = actualData.title,
                    author = actualData.author,
                    publicationDate = date,
                    totalAccount = actualData.totalAccount ?: 0,
                    activeLoans = 0,
                    availableItems = actualData.totalAccount ?: 0,
                    pasteType = actualData.bookDetailsData.pasteType,
                    dedicatory = actualData.bookDetailsData.dedicatory,
                    pages = actualData.bookDetailsData.pages
                )
            }
        }

        setLoading()

        viewModelScope.launch{
            bookRepository.create(book)
                .handleStatus { result ->
                    sendEvent(BookCreateEvent.NavigateToDetails(result.id.toString()))
                }
        }
    }
}