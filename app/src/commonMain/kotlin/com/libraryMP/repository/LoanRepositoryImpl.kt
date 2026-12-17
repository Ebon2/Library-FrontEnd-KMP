package com.libraryMP.repository

import com.libraryMP.api.AdminLoansApi
import com.libraryMP.api.LoansApi
import com.libraryMP.domain.book.model.Book
import com.libraryMP.domain.config.SessionStorage
import com.libraryMP.domain.loan.model.Loan
import com.libraryMP.domain.loan.model.LoanStatus
import com.libraryMP.domain.loan.repository.LoanRepository
import com.libraryMP.model.CreateLoanRequest
import com.libraryMP.model.LoanAdminView
import com.libraryMP.model.LoanView
import com.libraryMP.util.forceUuid
import com.libraryMP.util.runCatchingIO
import kotlin.uuid.Uuid

class LoanRepositoryImpl(
    private val loanApiService: LoansApi,
    private val loanAdminApiService: AdminLoansApi,
    private val sessionStorage: SessionStorage,
): LoanRepository {
    override suspend fun create(book: Book): Result<Loan> = runCatchingIO {
        val req = CreateLoanRequest(
            bookId = book.id.toString()
        )
        loanApiService
            .createLoan(req)
            .body()
            .parse()
    }

    override suspend fun findById(id: Uuid): Result<Loan> = runCatchingIO {
        if (sessionStorage.isAdmin)
            loanAdminApiService
                .getLoanById(id.toString())
                .body()
                .parse()

        else
            loanApiService
                .getDetails(id.toString())
                .body()
                .parse()
    }

    override suspend fun getMyLoans(): Result<List<Loan>> = runCatchingIO {
        loanApiService
            .getMyLoans()
            .body()
            .map { it.parse() }
    }

    override suspend fun getUserLoans(username: String): Result<List<Loan>> = runCatchingIO {
        loanAdminApiService
            .getAllLoansByUsername(username)
            .body()
            .map { it.parse() }
    }

    override suspend fun deleteLoan(loanId: Uuid): Result<Boolean> = runCatchingIO {
        loanApiService
            .deleteLoanById(loanId.toString())
            .success
    }

    override suspend fun returnLoan(loanId: Uuid): Result<Loan> = runCatchingIO {
        loanApiService
            .returnLoan(loanId.toString())
            .body()
            .parse()
    }

    override suspend fun removeLoan(loanId: Uuid): Result<Boolean> = runCatchingIO {
        loanAdminApiService
            .removeLoanById(loanId.toString())
            .success
    }

    private fun LoanView.parse(): Loan = Loan(
        id = this.id.forceUuid(),
        bookId = null,
        userId = null,
        bookTitle = this.bookTitle,
        username = this.userName,
        status = this.state.parse(),
        creationDate = this.creationDate,
    )

    private fun LoanAdminView.parse(): Loan = Loan(
        id = this.id.forceUuid(),
        bookId = this.bookId.forceUuid(),
        userId = this.userId.forceUuid(),
        bookTitle = this.bookTitle,
        username = this.userName,
        status = this.state.parse(),
        creationDate = this.creationDate,
    )

    private fun LoanAdminView.State.parse(): LoanStatus = when(this){
        LoanAdminView.State.ACTIVE -> LoanStatus.ACTIVE
        LoanAdminView.State.RETURNED -> LoanStatus.RETURNED
        LoanAdminView.State.DELETED -> LoanStatus.DELETED
    }

    private fun LoanView.State.parse(): LoanStatus = when(this){
        LoanView.State.ACTIVE -> LoanStatus.ACTIVE
        LoanView.State.RETURNED -> LoanStatus.RETURNED
        LoanView.State.DELETED -> LoanStatus.DELETED
    }
}