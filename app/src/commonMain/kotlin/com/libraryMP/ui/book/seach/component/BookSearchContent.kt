package com.libraryMP.ui.book.seach.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp

@Composable
fun BookSearchContent(
    bookName: String,
    typesSelected: Map<String, Boolean>,
    onBookNameChanged: (String) -> Unit,
    onTypeSelected: (String) -> Unit,
    onFindClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        OutlinedTextField(
            value = bookName,
            onValueChange = onBookNameChanged,
            label = { Text("Nombre del libro") },
            singleLine = true,
            modifier = Modifier.weight(1f)
        )

        TypesColumn(
            types = typesSelected,
            onTypeSelected = onTypeSelected
        )

        // Acción principal de búsqueda (Filled Button)
        Button(onClick = onFindClicked) {
            Text("Find")
        }
    }
}

@Composable
private fun TypesColumn(
    types: Map<String, Boolean>,
    onTypeSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        types.forEach { (typeLabel, isSelected) ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .selectable(
                        selected = isSelected,
                        onClick = { onTypeSelected(typeLabel) },
                        role = Role.Checkbox
                    )
                    .padding(vertical = 2.dp)
            ) {
                Checkbox(
                    checked = isSelected,
                    onCheckedChange = null
                )
                Text(
                    text = typeLabel,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(start = 4.dp)
                )
            }
        }
    }
}