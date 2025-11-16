package com.app.mymo.presentation.screens.settings

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import org.koin.compose.koinInject

@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel = koinInject()
) {
    val darkModeEnabled by viewModel.darkModeEnabled.collectAsState()

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        ListItem(
            headlineContent = { Text("Modo Oscuro") },
            supportingContent = { Text("Tema oscuro de la aplicación") },
            leadingContent = {
                Icon(Icons.Default.DarkMode, contentDescription = null)
            },
            trailingContent = {
                Switch(
                    checked = darkModeEnabled,
                    onCheckedChange = { viewModel.toggleDarkMode(it) }
                )
            }
        )
    }
}
