package com.libraryMP.domain.book.model

import kotlinx.datetime.LocalDate
import kotlin.uuid.Uuid

class DigitalBook(
    id: Uuid = Uuid.generateV7(),
    title: String,
    author: String,
    publicationDate: LocalDate,
    totalAccount: Int,
    activeLoans: Int,
    availableItems: Int,
    val typography: String,
    val format: String,
    val sizeMb: Float,
): Book(id, title, author, publicationDate, totalAccount, activeLoans, availableItems){

    companion object {
        fun testBook(
            id: Uuid = Uuid.random(),
            title: String = "",
            author: String = "",
            publicationDate: LocalDate = LocalDate(1,1,1),
            totalAccount: Int = 0,
            activeLoans: Int = 0,
            availableItems: Int = 0,
            typography: String = "",
            format: String = "",
            sizeMb: Float = 0F,
        ): Book = DigitalBook(
            id = id,
            title = title,
            author = author,
            publicationDate = publicationDate,
            totalAccount = totalAccount,
            activeLoans = activeLoans,
            availableItems = availableItems,
            typography = typography,
            format = format,
            sizeMb = sizeMb,
        )
    }
}