package com.libraryMP.ui.loan.search.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.libraryMP.domain.loan.model.Loan
import com.libraryMP.ui.common.component.SelectableTableRow
import com.libraryMP.ui.common.component.TableRow

@Composable
fun LoanResultList(
    loanList: List<Loan>,
    selectedLoanId: String?,
    onSelectItem: (String) -> Unit,
    modifier: Modifier = Modifier
) = Surface (
    modifier = modifier,
    shape = MaterialTheme.shapes.medium,
    color = MaterialTheme.colorScheme.surfaceContainerLow,
    border = BorderStroke(
        width = 1.dp,
        color = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
    ),
) {
    Column(
        modifier = Modifier
            .background(MaterialTheme.colorScheme.surfaceContainerLow)
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        TableRow(
            itemList = listOf("Username", "Book Title", "Status"),
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surfaceVariant)
        )

        LazyColumn(
            contentPadding = PaddingValues(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            items(
                items = loanList,
                key = { it.id }
            ) { loan ->
                val isSelected = loan.id.toString() == selectedLoanId

                SelectableTableRow(
                    itemList = listOf(
                        loan.username, loan.bookTitle, loan.status.toString()
                    ),
                    isSelected = isSelected,
                    onClick = { onSelectItem(loan.id.toString()) },
                )
            }
        }
    }
}

@Composable
fun Headers(
    headers: List<String>,
    modifier: Modifier = Modifier
) = Row(
    modifier = modifier
        .background(MaterialTheme.colorScheme.surfaceVariant)
        .padding(2.dp),
) {
    headers.forEach {
        Text(
            text = it,
            modifier = Modifier
                .weight(1f)
            ,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurface,
        )
    }
}