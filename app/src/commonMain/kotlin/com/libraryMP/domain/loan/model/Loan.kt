package com.libraryMP.domain.loan.model

import kotlinx.datetime.LocalDate
import kotlin.uuid.Uuid

data class Loan(
    val id: Uuid,
    val bookId: Uuid?,
    val userId: Uuid?,
    val bookTitle: String,
    val username: String,
    val status: LoanStatus,
    val creationDate: LocalDate
) {
    companion object {
        fun testLoan(
            id: Uuid = Uuid.random(),
            bookId: Uuid? = Uuid.random(),
            userId: Uuid? = Uuid.random(),
            bookTitle: String = "",
            username: String = "",
            status: LoanStatus = LoanStatus.ACTIVE,
            creationDate: LocalDate = LocalDate(1,1,1)
        ): Loan = Loan(
            id = id,
            bookId = bookId,
            userId = userId,
            bookTitle = bookTitle,
            username = username,
            status = status,
            creationDate = creationDate
        )
    }
}