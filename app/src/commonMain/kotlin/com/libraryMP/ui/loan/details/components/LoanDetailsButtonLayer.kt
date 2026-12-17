package com.libraryMP.ui.loan.details.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


@Composable
fun LoanDetailsButtonLayer(
    isAdmin: Boolean,
    onClickReturn: () -> Unit,
    onClickRemove: () -> Unit,
    onClickDelete: () -> Unit,
    modifier: Modifier = Modifier,
) = Column(
    modifier = modifier
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceAround
    ) {
        Button(
            onClick = onClickReturn,
            modifier = Modifier
                .padding(horizontal = 10.dp)
                .weight(1f)
        ) {
            Text("Return Loan")
        }

        Button(
            onClick = onClickDelete,
            modifier = Modifier
                .padding(horizontal = 10.dp)
                .weight(1f)
        ) {
            Text("Delete Loan")
        }
    }

    if (isAdmin)
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            Button(
                onClick = onClickRemove,
                modifier = Modifier
                    .padding(10.dp)
                    .weight(1f)
            ) {
                Text("Remove Loan")
            }
        }
}
