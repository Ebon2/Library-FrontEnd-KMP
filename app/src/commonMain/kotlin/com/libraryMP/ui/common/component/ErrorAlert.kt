package com.libraryMP.ui.common.component

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.libraryMP.ui.common.status.Status

@Composable
fun ErrorAlert(
    title: String = "Error",
    msg: String?,
    onDismiss: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        modifier = modifier,
        icon = {
            Icon(
                imageVector = Icons.Default.Warning,
                contentDescription = "Error Icon"
            )
        },
        title = {
            Text(text = title)
        },
        text = {
            Text(text = msg ?: "Ocurrió un error inesperado. Por favor, intenta de nuevo.")
        },
        confirmButton = {
            TextButton(
                onClick = onDismiss
            ) {
                Text("Ok")
            }
        },
        iconContentColor = MaterialTheme.colorScheme.error,
        titleContentColor = MaterialTheme.colorScheme.onErrorContainer
    )
}


@Composable
fun ParseState(
    state: Status,
    resetError: () -> Unit
) {
    when(state){
        is Status.Err -> ErrorAlert(
            msg = state.err,
            onDismiss = resetError,
        )
        is Status.Loading -> CircularProgressIndicator()
        else -> {}
    }
}
