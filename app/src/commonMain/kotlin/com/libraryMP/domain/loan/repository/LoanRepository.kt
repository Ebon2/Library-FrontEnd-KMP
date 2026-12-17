package com.libraryMP.domain.loan.repository

import com.libraryMP.domain.book.model.Book
import com.libraryMP.domain.loan.model.Loan
import kotlin.uuid.Uuid

interface LoanRepository {
    suspend fun create(book: Book): Result<Loan>
    suspend fun findById(id: Uuid): Result<Loan>
    suspend fun getMyLoans(): Result<List<Loan>>
    suspend fun getUserLoans(username: String): Result<List<Loan>>
    suspend fun deleteLoan(loanId: Uuid): Result<Boolean>
    suspend fun returnLoan(loanId: Uuid): Result<Loan>
    suspend fun removeLoan(loanId: Uuid): Result<Boolean>
}