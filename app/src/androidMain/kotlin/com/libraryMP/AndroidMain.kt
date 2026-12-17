package com.libraryMP

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.libraryMP.di.initKoin
import com.libraryMP.ui.graphics.AppTheme
import com.libraryMP.ui.nav.BaseViewNav
import com.libraryMP.ui.nav.ScaffoldLayout
import io.ktor.client.engine.cio.CIO
import org.koin.android.ext.koin.androidContext

class AndroidMain : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        initKoin(
            httpDependency = { CIO.create() },
            appDeclaration = {
                androidContext(this@AndroidMain.applicationContext)
            }
        )

        setContent {
            AppTheme(
                useDarkTheme = true
            ) {
                ScaffoldLayout() { paddingValues ->
                    BaseViewNav(paddingValues)
                }
            }
        }
    }
}