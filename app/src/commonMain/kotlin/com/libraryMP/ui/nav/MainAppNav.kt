package com.libraryMP.ui.nav

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.libraryMP.ui.book.BookPath
import com.libraryMP.ui.loan.LoanPath
import com.libraryMP.ui.login.LoginPath

@Composable
fun MainAppNav(
    navController: NavHostController = rememberNavController()
) {
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination
    val isLogin = currentDestination?.hasRoute<LoginPath>() == true

    val navigateToTopLevel: (Any) -> Unit = { route ->
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    ScaffoldLayout(
        showBars = !isLogin,
        currentDestination = currentDestination,
        onClickBooks = { navigateToTopLevel(BookPath.Search) },
        onClickLoans = { navigateToTopLevel(LoanPath.Search) },
        onClickUsers = { /* navigateToTopLevel(UserPath.Search) cuando tengas la ruta */ }
    ) { innerPadding ->
        BaseViewNav(
            padding = innerPadding,
            navController = navController
        )
    }
}