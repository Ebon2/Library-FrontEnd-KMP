package com.libraryMP.ui.book.common.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun BookData(
    title: String,
    author: String,
    onChangeTitle: (String) -> Unit,
    onChangeAuthor: (String) -> Unit,
    modifier: Modifier = Modifier
) = Row(
    modifier = modifier,
    horizontalArrangement = Arrangement.spacedBy(10.dp)
) {
    listOf(
        Triple("Title", title, onChangeTitle),
        Triple("Author", author, onChangeAuthor)
    ).forEach { (title, value, onChange) ->
        OutlinedTextField(
            value = value,
            onValueChange = onChange,
            label = { Text(title) },
            singleLine = true,
            modifier = Modifier.weight(1f)
        )
    }
}