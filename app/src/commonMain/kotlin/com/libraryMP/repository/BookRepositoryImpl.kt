package com.libraryMP.repository

import com.libraryMP.api.AdminBooksApi
import com.libraryMP.api.BooksApi
import com.libraryMP.domain.book.model.Book
import com.libraryMP.domain.book.model.DigitalBook
import com.libraryMP.domain.book.model.PhysicalBook
import com.libraryMP.domain.book.model.PreviewBook
import com.libraryMP.domain.book.repository.BookRepository
import com.libraryMP.domain.config.SessionStorage
import com.libraryMP.model.BookAdminView
import com.libraryMP.model.BookBasicView
import com.libraryMP.model.BookView
import com.libraryMP.model.CreateBookRequest
import com.libraryMP.model.Digital
import com.libraryMP.model.Physical
import com.libraryMP.model.UpdateBookRequest
import com.libraryMP.util.forceUuid
import com.libraryMP.util.runCatchingIO
import kotlin.uuid.Uuid

class BookRepositoryImpl(
    private val bookApiService: BooksApi,
    private val bookAdminApiService: AdminBooksApi,
    private val sessionStorage: SessionStorage
): BookRepository {
    override suspend fun delete(id: Uuid): Result<Boolean> = runCatchingIO {
        bookAdminApiService
            .deleteById(id.toString())
            .success
    }

    override suspend fun findByNameAndType(
        title: String,
        selectedTypes: List<String>
    ): Result<List<Book>> = runCatchingIO {
        bookApiService
            .searchBooks(title, selectedTypes)
            .body()
            .map{ it.parse() }
    }

    override suspend fun create(book: Book): Result<Book> = runCatchingIO {
        val (p, d) = book.getDetails()

        val body = CreateBookRequest(
            title = book.title,
            author = book.author,
            publicationDate = book.publicationDate,
            totalAccount = book.totalAccount,
            physicalDetails = p,
            digitalDetails = d,
        )

        bookAdminApiService
            .createBookAdmin(body)
            .body()
            .parse()
    }

    override suspend fun findAll(): Result<List<Book>> = runCatchingIO {
        bookAdminApiService
            .findAllBooksAdmin()
            .body()
            .map { it.parse() }
    }

    override suspend fun findById(bookId: Uuid): Result<Book> = runCatchingIO {
        if (sessionStorage.isAdmin)
            bookAdminApiService
                .findBookByIdAdmin(bookId.toString())
                .body()
                .parse()
        else
            bookApiService
                .getBookById(bookId.toString())
                .body()
                .parse()
    }

    override suspend fun update(book: Book): Result<Book> = runCatchingIO {
        bookAdminApiService
            .updateById(book.id.toString(), book.parse())
            .body()
            .parse()
    }

    private fun BookBasicView.parse(): Book = PreviewBook(
        id = this.id.forceUuid(),
        title = this.title,
        author = this.author
    )

    private fun BookView.parse(): Book {
        return when {
            this.digitalDetails != null && physicalDetails == null -> DigitalBook(
                id = this.id.forceUuid(),
                title = this.title,
                author = this.author,
                publicationDate = this.publicationDate,
                totalAccount = this.availableItems,
                activeLoans = 0,
                availableItems = this.availableItems,
                typography = this.digitalDetails.typography,
                format = this.digitalDetails.format.toString(),
                sizeMb = this.digitalDetails.sizeMb
            )

            this.digitalDetails == null && this.physicalDetails != null -> PhysicalBook(
                id = this.id.forceUuid(),
                title = this.title,
                author = this.author,
                publicationDate = this.publicationDate,
                totalAccount = 0,
                activeLoans = 0,
                availableItems = this.availableItems,
                pasteType = this.physicalDetails.pasteType.toString(),
                dedicatory = this.physicalDetails.dedicatory,
                pages = this.physicalDetails.pages,
            )
            else -> throw IllegalStateException("Book must have either digital or physical details, not both or neither")
        }
    }

    private fun BookAdminView.parse(): Book = when {
        this.digitalDetails != null && physicalDetails == null -> DigitalBook(
                id = this.id.forceUuid(),
                title = this.title,
                author = this.author,
                publicationDate = this.publicationDate,
                totalAccount = this.totalAccount,
                activeLoans = this.activeLoans,
                availableItems = this.availableItems,
                typography = this.digitalDetails.typography,
                format = this.digitalDetails.format.toString(),
                sizeMb = this.digitalDetails.sizeMb
        )
        this.digitalDetails == null && this.physicalDetails != null -> PhysicalBook(
            id = this.id.forceUuid(),
            title = this.title,
            author = this.author,
            publicationDate = this.publicationDate,
            totalAccount = this.totalAccount,
            activeLoans = this.activeLoans,
            availableItems = this.availableItems,
            pasteType = this.physicalDetails.pasteType.toString(),
            dedicatory = this.physicalDetails.dedicatory,
            pages = this.physicalDetails.pages,
        )
        else -> throw IllegalStateException("Book must have either digital or physical details, not both or neither")
    }

    private fun Book.getDetails(): Pair<Physical?, Digital?> = when (this) {
        is DigitalBook -> null to Digital(
            sizeMb = this.sizeMb,
            typography = this.typography,
            format = runCatching { Digital.Format.valueOf(this.format.uppercase()) }.getOrDefault(Digital.Format.PDF)
        )
        is PhysicalBook -> Physical(
            pasteType = runCatching { Physical.PasteType.valueOf(this.pasteType.uppercase()) }.getOrDefault(Physical.PasteType.SOFT),
            dedicatory = this.dedicatory ?: "",
            pages = this.pages
        ) to null

        is PreviewBook -> throw IllegalArgumentException("Book Preview hasn't a details")
    }

    private fun Book.parse(): UpdateBookRequest {
        val (p, d) = this.getDetails()
        return UpdateBookRequest(
            title = this.title,
            author = this.author,
            publicationDate = this.publicationDate,
            totalAccount = this.totalAccount,
            physicalDetails = p,
            digitalDetails = d
        )
    }
}