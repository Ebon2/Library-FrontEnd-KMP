package com.libraryMP

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.libraryMP.di.initKoin
import com.libraryMP.ui.graphics.AppTheme
import com.libraryMP.ui.nav.MainAppNav
import io.ktor.client.engine.cio.CIO

fun main()  = application {
    initKoin(httpDependency = { CIO.create() })

    Window(
        onCloseRequest = ::exitApplication,
        title = "Desktop",
    ) {
        AppTheme(
            useDarkTheme = true
        ) {
            MainAppNav()
        }
    }
}