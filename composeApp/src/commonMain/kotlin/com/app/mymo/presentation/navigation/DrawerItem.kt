package com.app.mymo.presentation.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector

sealed class DrawerItem(
    val route: String,
    val title: String,
    val icon: ImageVector
) {
    data object Home : DrawerItem(
        route = Screen.Home.route,
        title = "Inicio",
        icon = Icons.Default.Home
    )

    data object Settings : DrawerItem(
        route = Screen.Settings.route,
        title = "Configuración",
        icon = Icons.Default.Settings
    )

    companion object {
        fun getAll() = listOf(Home, Settings)
    }
}
