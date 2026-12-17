package com.libraryMP.ui.book.modify.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.libraryMP.domain.book.model.Book
import com.libraryMP.domain.book.model.DigitalBook
import com.libraryMP.domain.book.model.PhysicalBook
import com.libraryMP.domain.book.repository.BookRepository
import com.libraryMP.ui.book.BookPath
import com.libraryMP.ui.book.common.state.BookDetailsData
import com.libraryMP.ui.book.common.state.BookModifiableState
import com.libraryMP.ui.book.modify.state.BookModifyEvent
import com.libraryMP.ui.common.viewmodel.ViewModelWithStateAndEvents
import com.libraryMP.ui.common.status.Status
import com.libraryMP.util.toUuid
import kotlinx.coroutines.launch
import kotlinx.datetime.number

class BookModifyViewModel(
    private val bookRepository: BookRepository,
    bookId: String?,
) : ViewModelWithStateAndEvents<BookModifiableState, BookModifyEvent>(BookModifiableState()) {

    private val bookId = bookId.toUuid()

    init {
        loadBookData()
    }

    private fun loadBookData() {
        if (currentState.status is Status.Loading) return

        if (bookId == null) {
            setError("ID de libro no válido")
            return
        }

        setLoading()

        viewModelScope.launch {
            bookRepository.findById(bookId)
                .handleStatus { result ->
                    val date = result.publicationDate

                    updateData {
                        it.copy(
                            title = result.title,
                            author = result.author,
                            year = date.year,
                            month = date.month.number,
                            day = date.day,
                            totalAccount = result.totalAccount,
                            bookDetailsData = result.parseDetails()
                        )
                    }
                }
        }
    }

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

    fun setPasteType(type: String) {
        updateData { currentState ->
            val currentDetails = currentState.bookDetailsData as? BookDetailsData.Physical
                ?: BookDetailsData.Physical()
            currentState.copy(bookDetailsData = currentDetails.copy(pasteType = type))
        }
    }

    fun setEditorial(editorial: String) = updatePhysical { it.copy(dedicatory = editorial) }

    fun setPages(pages: String) = updatePhysical { it.copy(pages = pages.toIntOrNull()) }
    fun setTypography(typography: String) = updateDigital { it.copy(typography = typography) }

    fun setType(type: String) = updateDigital { it.copy(format = type) }
    fun setSize(size: String) = updateDigital { it.copy(sizeMb = size.toFloatOrNull()) }

    fun setTotalAccount(totalAccount: String)
        = updateData { it.copy(totalAccount = totalAccount.toIntOrNull()) }

    fun save() {
        val state = currentState.data
        if (!state.isButtonEnabled) return

        if (bookId == null) {
            setError("invalid book id")
            return
        }

        val date = state.validDate
        if (date == null) {
            setError("invalid date")
            return
        }

        val book: Book = when (val details = state.bookDetailsData) {
            is BookDetailsData.Digital -> DigitalBook(
                id = bookId,
                title = state.title,
                author = state.author,
                publicationDate = date,
                totalAccount = state.totalAccount ?: 0,
                activeLoans = 0,
                availableItems = 0,
                typography = details.typography,
                format = details.format,
                sizeMb = details.sizeMb ?: 0f
            )
            is BookDetailsData.Physical -> PhysicalBook(
                id = bookId,
                title = state.title,
                author = state.author,
                publicationDate = date,
                totalAccount = state.totalAccount ?: 0,
                activeLoans = 0,
                availableItems = 0,
                pasteType = details.pasteType,
                dedicatory = details.dedicatory,
                pages = details.pages ?: 0
            )
            BookDetailsData.Empty -> return
        }

        setLoading()
        viewModelScope.launch {
            bookRepository.update(book).handleStatus {
                sendEvent(BookModifyEvent.NavigateToDetails(bookId.toString()))
            }
        }
    }

    private fun Book.parseDetails(): BookDetailsData = when (this) {
        is DigitalBook -> BookDetailsData.Digital(
            typography = this.typography,
            format = this.format,
            sizeMb = this.sizeMb
        )
        is PhysicalBook -> BookDetailsData.Physical(
            pasteType = this.pasteType,
            dedicatory = this.dedicatory,
            pages = this.pages
        )

        else -> throw IllegalArgumentException()
    }


    private inline fun updatePhysical(
        crossinline transform: (BookDetailsData.Physical) -> BookDetailsData.Physical
    ) = updateData {
        val d = it.bookDetailsData as? BookDetailsData.Physical ?: BookDetailsData.Physical()
        it.copy(bookDetailsData = transform(d))
    }

    private inline fun updateDigital(
        crossinline transform: (BookDetailsData.Digital) -> BookDetailsData.Digital
    ) = updateData {
        val d = it.bookDetailsData as? BookDetailsData.Digital ?: BookDetailsData.Digital()
        it.copy(bookDetailsData = transform(d))
    }
}