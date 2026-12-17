package com.libraryMP.ui.book.seach.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun BookButtonLayer(
    onClickDelete: () -> Unit,
    onClickUpdate: () -> Unit,
    onClickNew: () -> Unit,
    onClickDetails: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.CenterVertically
    ) {
        OutlinedButton(
            onClick = onClickDelete,
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = MaterialTheme.colorScheme.error
            )
        ) {
            Text("Delete")
        }

        Button(
            onClick = onClickNew
        ) {
            Text("New")
        }

        OutlinedButton(
            onClick = onClickUpdate
        ) {
            Text("Update")
        }

        OutlinedButton(
            onClick = onClickDetails
        ) {
            Text("Details")
        }
    }
}