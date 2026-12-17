package com.libraryMP.ui.book.create.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.libraryMP.ui.book.common.state.BookDetailsData


private data class OptionData(
    val label: String,
    val isSelected: Boolean,
    val onClick: () -> Unit
)

@Composable
fun DetailsSelector(
    bookType: BookDetailsData,
    onClickPhy: () -> Unit,
    onClickDig: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isPhysical = bookType is BookDetailsData.Physical
    val isDigital = bookType is BookDetailsData.Digital

    val options = listOf(
        OptionData(label = "Physical", isSelected = isPhysical, onClick = onClickPhy),
        OptionData(label = "Digital", isSelected = isDigital, onClick = onClickDig)
    )

    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        options.forEach { option ->
            Row(
                modifier = Modifier
                    .selectable(
                        selected = option.isSelected,
                        onClick = option.onClick,
                        role = Role.RadioButton
                    )
                    .padding(vertical = 4.dp, horizontal = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = option.isSelected,
                    onClick = null
                )
                Text(
                    text = option.label,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
        }
    }
}