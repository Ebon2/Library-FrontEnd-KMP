package com.libraryMP.ui.common.view

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.libraryMP.ui.graphics.AppTheme
import com.libraryMP.ui.nav.ScaffoldLayout

@Composable
fun PreviewWrapper(
    contentAlignment: Alignment = Alignment.Center,
    isDarkMode: Boolean = false,
    content: @Composable () -> Unit,
) = AppTheme(
    useDarkTheme = isDarkMode
) {
    ScaffoldLayout(
        showBars = false,
        currentDestination = null,
        onClickLoans = { },
        onClickUsers = { },
        onClickBooks = { }
    ) { paddingValues ->
        Box(
            modifier = Modifier.fillMaxSize().padding(paddingValues),
            contentAlignment = contentAlignment,
        ) { content() }
    }
}