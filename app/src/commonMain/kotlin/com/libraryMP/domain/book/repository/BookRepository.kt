package com.libraryMP.domain.book.repository

import com.libraryMP.domain.book.model.Book
import kotlin.uuid.Uuid

interface BookRepository {
    suspend fun delete(id: Uuid): Result<Boolean>
    suspend fun findByNameAndType(title: String, selectedTypes: List<String>): Result<List<Book>>
    suspend fun create(book: Book): Result<Book>
    suspend fun findAll(): Result<List<Book>>
    suspend fun findById(bookId: Uuid): Result<Book>
    suspend fun update(book: Book): Result<Book>
}