package com.app.mymo

import androidx.compose.ui.window.ComposeUIViewController
import com.app.mymo.core.di.initKoin

fun MainViewController() = ComposeUIViewController(
    configure = {
        initKoin()
    }
) {
    App()
}