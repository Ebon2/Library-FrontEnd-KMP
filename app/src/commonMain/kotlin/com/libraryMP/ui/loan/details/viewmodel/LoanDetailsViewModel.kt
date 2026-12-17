package com.libraryMP.ui.loan.details.viewmodel

import androidx.lifecycle.viewModelScope
import com.libraryMP.domain.config.SessionStorage
import com.libraryMP.domain.loan.repository.LoanRepository
import com.libraryMP.ui.common.status.Status
import com.libraryMP.ui.common.viewmodel.ViewModelWithStateAndEvents
import com.libraryMP.ui.loan.details.state.LoanDetailsEvent
import com.libraryMP.ui.loan.details.state.LoanDetailsStatus
import com.libraryMP.util.toUuid
import kotlinx.coroutines.launch

class LoanDetailsViewModel(
    private val loanRepository: LoanRepository,
    sessionStorage: SessionStorage,
    loanId: String?
): ViewModelWithStateAndEvents<LoanDetailsStatus, LoanDetailsEvent>(
    LoanDetailsStatus(isAdmin = sessionStorage.isAdmin)
) {

    private val loanId = loanId.toUuid()

    init {
        searchLoan()
    }

    fun searchLoan() {
        if (currentState.status is Status.Loading) return

        loanId ?: return setError("Loan id is null")

        viewModelScope.launch {
            loanRepository.findById(loanId)
                .handleStatus { result ->
                    updateData { it.copy( loan = result ) }
                }
        }
    }

    fun deleteLoan() {
        if (currentState.status is Status.Loading) return

        loanId ?: return setError("Loan id is null")

        viewModelScope.launch {
            loanRepository.deleteLoan(loanId)
                .handleStatus {
                    sendEvent(LoanDetailsEvent.RemoveLoan)
                }
        }
    }

    fun setReturnedLoan() {
        if (currentState.status is Status.Loading) return

        loanId ?: return setError("Loan id is null")

        viewModelScope.launch {
            loanRepository.returnLoan(loanId)
                .handleStatus {
                    searchLoan()
                }
        }
    }

    fun removeLoan() {
        if (currentState.status is Status.Loading) return

        if (!currentState.data.isAdmin) return setError("Actual user is not admin")

        loanId ?: return setError("Loan id is null")

        viewModelScope.launch {
            loanRepository.removeLoan(loanId)
                .handleStatus {
                    sendEvent(LoanDetailsEvent.DeletedLoan)
                }
        }
    }
}