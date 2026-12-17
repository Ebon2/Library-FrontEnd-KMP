package com.libraryMP.ui.loan.search.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


@Composable
fun LoanAdminSearch(
    username: String,
    onChangeUsername: (String) -> Unit,
    onSearch: () -> Unit,
    modifier: Modifier = Modifier
) = Row(
    modifier = modifier,
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.spacedBy(8.dp)
) {
    OutlinedTextField(
        value = username,
        onValueChange = onChangeUsername,
        label = { Text("Usuario") },
        singleLine = true,
        leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) },
        modifier = Modifier.weight(1f)
    )

    Button(
        onClick = onSearch,
        modifier = Modifier.align(Alignment.CenterVertically)
    ) {
        Icon(Icons.Default.Search, contentDescription = null)
        Spacer(Modifier.width(4.dp))
        Text("Buscar")
    }
}
