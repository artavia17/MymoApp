package com.app.mymo.presentation.navigation

sealed class Screen(val route: String) {
    data object Home : Screen("home")
    data object Profile : Screen("profile")
    data object Settings : Screen("settings")
    data object Notifications : Screen("notifications")
    data object Favorites : Screen("favorites")
    data object ScanDetail : Screen("scan_detail/{scanId}") {
        fun createRoute(scanId: String) = "scan_detail/$scanId"
    }
}
