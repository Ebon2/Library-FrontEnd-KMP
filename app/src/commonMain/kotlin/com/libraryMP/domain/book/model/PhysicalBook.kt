package com.libraryMP.domain.book.model

import kotlinx.datetime.LocalDate
import kotlin.uuid.Uuid

class PhysicalBook(
    id: Uuid = Uuid.generateV7(),
    title: String,
    author: String,
    publicationDate: LocalDate,
    totalAccount: Int,
    activeLoans: Int,
    availableItems: Int,
    val pasteType: String,
    val dedicatory: String?,
    val pages: Int,
): Book(id, title, author, publicationDate, totalAccount, activeLoans, availableItems) {
    companion object {
        fun testBook(
            id: Uuid = Uuid.random(),
            title: String = "",
            author: String = "",
            publicationDate: LocalDate = LocalDate(1,1,1),
            totalAccount: Int = 0,
            activeLoans: Int = 0,
            availableItems: Int = 0,
            pasteType: String = "",
            dedicatory: String? = null,
            pages: Int = 0,
        ): Book = PhysicalBook(
            id = id,
            title = title,
            author = author,
            publicationDate = publicationDate,
            totalAccount = totalAccount,
            activeLoans = activeLoans,
            availableItems = availableItems,
            pasteType = pasteType,
            dedicatory = dedicatory,
            pages = pages
        )
    }
}