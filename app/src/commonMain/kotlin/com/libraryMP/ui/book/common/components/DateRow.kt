package com.libraryMP.ui.book.common.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

private data class DateField(
    val text: String,
    val onChange: (String) -> Unit,
)

@Composable
fun DateRow(
    day: String,
    month: String,
    year: String,
    onChangeDay: (String) -> Unit,
    onChangeMonth: (String) -> Unit,
    onChangeYear: (String) -> Unit,
    modifier: Modifier = Modifier
) = Row(
    modifier = modifier,
    horizontalArrangement = Arrangement.spacedBy(10.dp)
) {

    listOf(
        DateField(text = day, onChange = onChangeDay),
        DateField(text = month, onChange = onChangeMonth),
        DateField(text = year, onChange = onChangeYear)
    ).forEach { field ->
        OutlinedTextField(
            value = day,
            onValueChange = field.onChange,
            label = { Text(field.text) },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number,
                imeAction = ImeAction.Next
            ),
            modifier = Modifier.weight(1f)
        )
    }
}
