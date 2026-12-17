package com.libraryMP.ui.nav

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import com.libraryMP.ui.book.BookPath
import com.libraryMP.ui.loan.LoanPath
import com.librarymp.app.generated.resources.CetiLogo
import com.librarymp.app.generated.resources.Res
import org.jetbrains.compose.resources.painterResource

@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun TopBar(
    currentDestination: NavDestination?,
    onClickBooks: () -> Unit,
    onClickUsers: () -> Unit,
    onClickLoans: () -> Unit
) {
    val isBooksSelected = currentDestination?.let {
        it.hasRoute<BookPath.Search>() ||
                it.hasRoute<BookPath.Details>() ||
                it.hasRoute<BookPath.New>() ||
                it.hasRoute<BookPath.Update>()
    } == true

    val isLoansSelected = currentDestination?.let {
        it.hasRoute<LoanPath.Search>() ||
                it.hasRoute<LoanPath.Details>()
    } == true

    TopAppBar(
        title = {
            Text(
                text = "Library MP",
                modifier = Modifier.padding(start = 8.dp)
            )
        },
        navigationIcon = {
            Image(
                painter = painterResource(Res.drawable.CetiLogo),
                contentDescription = "Logo",
                modifier = Modifier
                    .padding(start = 12.dp)
                    .size(36.dp)
            )
        },
        actions = {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(end = 12.dp)
            ) {
                FilterChip(
                    selected = isBooksSelected,
                    onClick = onClickBooks,
                    label = { Text("Books") }
                )
                FilterChip(
                    selected = isLoansSelected,
                    onClick = onClickLoans,
                    label = { Text("Loans") }
                )
                FilterChip(
                    selected = false,
                    onClick = onClickUsers,
                    label = { Text("Users") }
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainer,
            titleContentColor = MaterialTheme.colorScheme.onSurface
        )
    )
}