package com.app.mymo

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.app.mymo.core.theme.MymoAppTheme
import com.app.mymo.presentation.navigation.NavigationGraph
import com.app.mymo.presentation.screens.settings.SettingsViewModel
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.koinInject

@Composable
@Preview
fun App() {
    val settingsViewModel: SettingsViewModel = koinInject()
    val darkModeEnabled by settingsViewModel.darkModeEnabled.collectAsState()

    MymoAppTheme(darkTheme = darkModeEnabled) {
        NavigationGraph()
    }
}