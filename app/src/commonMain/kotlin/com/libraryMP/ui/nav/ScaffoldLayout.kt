package com.libraryMP.ui.nav

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination

@Composable
fun ScaffoldLayout(
    showBars: Boolean = true,
    currentDestination: NavDestination? = null,
    onClickLoans: () -> Unit,
    onClickUsers: () -> Unit,
    onClickBooks: () -> Unit,
    content: @Composable (PaddingValues) -> Unit,
) {
    Scaffold(
        topBar = {
            if (showBars) {
                TopBar(
                    currentDestination = currentDestination,
                    onClickBooks = onClickBooks,
                    onClickUsers = onClickUsers,
                    onClickLoans = onClickLoans
                )
            }
        },
        bottomBar = {
            if (showBars) {
                Text(
                    text = "Adios",
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(16.dp)
                )
            }
        },
        content = content
    )
}