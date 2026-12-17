package com.libraryMP.ui.book.common.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.libraryMP.ui.book.common.state.BookDetailsData

@Composable
fun DetailsPanel(
    details: BookDetailsData,
    onChangeSize: (String) -> Unit,
    onChangeType: (String) -> Unit,
    onChangeTypography: (String) -> Unit,
    onChangeEditorial: (String) -> Unit,
    onChangePasteType: (String) -> Unit,
    onChangePages: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    if (details is BookDetailsData.Empty) return

    Card(modifier = modifier) {
        when (details) {
            is BookDetailsData.Digital -> DigitalDetailsPanel(
                details = details,
                onChangeSize = onChangeSize,
                onChangeType = onChangeType,
                onChangeTypography = onChangeTypography,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            )

            is BookDetailsData.Physical -> PhysicalDetailsPanel(
                details = details,
                onChangeEditorial = onChangeEditorial,
                onChangePasteType = onChangePasteType,
                onChangePages = onChangePages,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            )

            is BookDetailsData.Empty -> {}
        }
    }
}

@Composable
private fun PhysicalDetailsPanel(
    details: BookDetailsData.Physical,
    onChangeEditorial: (String) -> Unit,
    onChangePasteType: (String) -> Unit,
    onChangePages: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        OutlinedTextField(
            value = details.dedicatory ?: "",
            onValueChange = onChangeEditorial,
            label = { Text("Dedicatory / Editorial") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = details.pasteType,
            onValueChange = onChangePasteType,
            label = { Text("Paste Type") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = details.pages?.toString() ?: "",
            onValueChange = onChangePages,
            label = { Text("Number Of Pages") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun DigitalDetailsPanel(
    details: BookDetailsData.Digital,
    onChangeSize: (String) -> Unit,
    onChangeType: (String) -> Unit,
    onChangeTypography: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        OutlinedTextField(
            value = details.typography,
            onValueChange = onChangeTypography,
            label = { Text("Typography") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = details.format,
            onValueChange = onChangeType,
            label = { Text("Type Of Document") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = details.sizeMb?.toString() ?: "",
            onValueChange = onChangeSize,
            label = { Text("Size (MB)") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
    }
}