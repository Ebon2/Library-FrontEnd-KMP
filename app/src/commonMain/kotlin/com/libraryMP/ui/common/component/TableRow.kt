package com.libraryMP.ui.common.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun TableRow(
    itemList: List<String>,
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.onSurface,
    style: TextStyle = MaterialTheme.typography.bodyLarge
) {
    Row(
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
    ) {
        itemList.forEach { item ->
            Text(
                text = item,
                style = style,
                color = color,
                textAlign = TextAlign.Start,
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 4.dp, vertical = 8.dp)
            )
        }
    }
}

@Composable
fun SelectableTableRow(
    itemList: List<String>,
    onClick: () -> Unit,
    isSelected: Boolean,
    modifier: Modifier = Modifier,
    textColorNoSelected: Color = MaterialTheme.colorScheme.onSurface,
    backgroundColorNoSelected: Color = MaterialTheme.colorScheme.surface,
    textColorSelected: Color = MaterialTheme.colorScheme.onPrimaryContainer,
    backgroundColorSelected: Color = MaterialTheme.colorScheme.primaryContainer,
    style: TextStyle = MaterialTheme.typography.bodyLarge
) {
    val textColor = if (isSelected) textColorSelected else textColorNoSelected
    val backgroundColor = if (isSelected) backgroundColorSelected else backgroundColorNoSelected

    Surface(
        color = backgroundColor,
        modifier = modifier
            .clickable(
                role = Role.Button,
                onClick = onClick
            )
    ) {
        TableRow(
            itemList = itemList,
            color = textColor,
            style = style,
            modifier = Modifier.fillMaxWidth()
        )
    }
}