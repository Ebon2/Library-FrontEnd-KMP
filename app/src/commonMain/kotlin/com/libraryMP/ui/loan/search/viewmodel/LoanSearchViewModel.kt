package com.libraryMP.ui.loan.search.viewmodel

import androidx.lifecycle.viewModelScope
import com.libraryMP.domain.config.SessionStorage
import com.libraryMP.domain.loan.repository.LoanRepository
import com.libraryMP.ui.common.viewmodel.ViewModelWithStateAndEvents
import com.libraryMP.ui.common.status.Status
import com.libraryMP.ui.loan.search.state.LoanSearchEvent
import com.libraryMP.ui.loan.search.state.LoanSearchStatus
import kotlinx.coroutines.launch
import kotlin.Boolean

class LoanSearchViewModel(
    private val loanRepository: LoanRepository,
    sessionStorage: SessionStorage
): ViewModelWithStateAndEvents<LoanSearchStatus, LoanSearchEvent>(
    LoanSearchStatus(
        isAdmin = sessionStorage.isAdmin,
        userNameSearch = sessionStorage.userName ?: ""
    )
) {
    init {
        findMyLoans()
    }

    fun setUserName(username: String) {
        updateData {
            it.copy(userNameSearch = username)
        }
    }

    fun setSelectedLoanId(id: String) {
        updateData {
            it.copy(selectedLoanId = id)
        }
    }

    fun findLoans(
        username: String? = currentState.data.userNameSearch,
        isAdmin: Boolean = currentState.data.isAdmin
    ) {
        if (currentState.status is Status.Loading) return
        if (!isAdmin) setError("Actual user is not admin")

        if (username == null) {
            setError("User id not defined")
            return
        }

        setLoading()

        viewModelScope.launch {
            loanRepository
                .getUserLoans(username)
                .handleStatus { result ->
                    updateData {
                        it.copy(results = result)
                    }
                }
        }
    }

    fun findMyLoans() {
        if (currentState.status is Status.Loading) return

        setLoading()

        viewModelScope.launch {
            loanRepository
                .getMyLoans()
                .handleStatus { result ->
                    updateData {
                        it.copy( results = result)
                    }
                }
        }
    }
}