package com.libraryMP.ui.common.component

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier


@Composable
fun ReadOnlyField(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) = OutlinedTextField(
    value = value,
    onValueChange = {},
    readOnly = true,
    label = { Text(label) },
    modifier = modifier.fillMaxWidth(),
    singleLine = true
)