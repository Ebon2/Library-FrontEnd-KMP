package com.libraryMP.ui.nav

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.libraryMP.ui.book.BookPath
import com.libraryMP.ui.book.create.view.CreateBookView
import com.libraryMP.ui.book.details.view.BookDetailsView
import com.libraryMP.ui.book.modify.view.ModifyBookView
import com.libraryMP.ui.book.seach.view.BookSearchView
import com.libraryMP.ui.loan.LoanPath
import com.libraryMP.ui.loan.details.view.LoanDetailsView
import com.libraryMP.ui.loan.search.view.LoanSearchView
import com.libraryMP.ui.login.LoginPath
import com.libraryMP.ui.login.view.Login

@Composable
fun BaseViewNav(
    padding: PaddingValues,
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = LoginPath,
        modifier = Modifier.padding(padding)
    ) {
        composable<LoginPath> {
            Login(
                onLogin = {
                    navController.navigate(BookPath.Search) {
                        popUpTo<LoginPath> { inclusive = true }
                    }
                }
            )
        }

        composable<BookPath.Search> {
            BookSearchView(
                onDetails = { bookId -> navController.navigate(BookPath.Details(bookId)) },
                onClickUpdate = { bookId -> navController.navigate(BookPath.Update(bookId)) },
                onClickNew = { navController.navigate(BookPath.New) }
            )
        }

        composable<BookPath.Details> { route ->
            BookDetailsView(
                onCorrectCreate = { loanId ->
                    navController.navigate(LoanPath.Details(loanId)) {
                        popUpTo<BookPath.Details> { inclusive = true }
                    }
                },
                bookId = route.toRoute<BookPath.Details>().bookId,
            )
        }

        composable<BookPath.New> {
            CreateBookView(
                onCorrectCreate = { bookId ->
                    navController.navigate(BookPath.Details(bookId)) {
                        popUpTo<BookPath.New> { inclusive = true }
                    }
                }
            )
        }

        composable<BookPath.Update> { route ->

            ModifyBookView(
                onSave = { bookId ->
                    navController.navigate(BookPath.Details(bookId)) {
                        popUpTo<BookPath.Update> { inclusive = true }
                    }
                },
                bookId = route.toRoute<BookPath.Update>().bookId,
            )
        }

        composable<LoanPath.Search> {
            LoanSearchView(
                onSeeDetails = { loanId ->
                    navController.navigate(LoanPath.Details(loanId))
                }
            )
        }

        composable<LoanPath.Details> { route ->
            val returnToSearch: () -> Unit = {
                navController.navigate(LoanPath.Search) {
                    popUpTo<LoanPath.Details> { inclusive = true
                    }
                }
            }

            LoanDetailsView(
                onDelete = returnToSearch,
                onRemove = returnToSearch,
                loanId = route.toRoute<LoanPath.Details>().loanId,
            )
        }
    }
}