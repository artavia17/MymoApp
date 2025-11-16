package com.app.mymo.presentation.navigation

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.app.mymo.presentation.screens.home.HomeScreen
import com.app.mymo.presentation.screens.settings.SettingsScreen
import com.app.mymo.presentation.screens.scandetail.ScanDetailScreen
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NavigationGraph() {
    val navController = rememberNavController()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: Screen.Home.route

    // Determinar si la pantalla actual es una pantalla de detalle
    val isDetailScreen = currentRoute?.startsWith("scan_detail/") == true

    if (isDetailScreen) {
        // Pantalla de detalle sin drawer
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route
        ) {
            composable(
                route = Screen.Home.route,
                exitTransition = {
                    slideOutHorizontally(
                        targetOffsetX = { -it },
                        animationSpec = tween(300)
                    )
                },
                popEnterTransition = {
                    slideInHorizontally(
                        initialOffsetX = { -it },
                        animationSpec = tween(300)
                    )
                }
            ) {
                HomeScreen(
                    onScanClick = { scanId ->
                        navController.navigate(Screen.ScanDetail.createRoute(scanId))
                    }
                )
            }
            composable(
                route = Screen.Settings.route,
                exitTransition = {
                    slideOutHorizontally(
                        targetOffsetX = { -it },
                        animationSpec = tween(300)
                    )
                },
                popEnterTransition = {
                    slideInHorizontally(
                        initialOffsetX = { -it },
                        animationSpec = tween(300)
                    )
                }
            ) {
                SettingsScreen()
            }
            composable(
                route = Screen.ScanDetail.route,
                arguments = listOf(
                    navArgument("scanId") { type = NavType.StringType }
                ),
                enterTransition = {
                    slideInHorizontally(
                        initialOffsetX = { it },
                        animationSpec = tween(300)
                    )
                },
                popExitTransition = {
                    slideOutHorizontally(
                        targetOffsetX = { it },
                        animationSpec = tween(300)
                    )
                }
            ) { backStackEntry ->
                val scanId = backStackEntry.arguments?.getString("scanId") ?: ""
                ScanDetailScreen(
                    scanId = scanId,
                    onBackClick = { navController.popBackStack() }
                )
            }
        }
    } else {
        // Pantallas principales con drawer
        ModalNavigationDrawer(
            drawerState = drawerState,
            drawerContent = {
                DrawerContent(
                    currentRoute = currentRoute,
                    onItemClick = { item ->
                        scope.launch { drawerState.close() }
                        navController.navigate(item.route) {
                            popUpTo(Screen.Home.route) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    onCloseDrawer = { scope.launch { drawerState.close() } }
                )
            }
        ) {
            Scaffold(
                topBar = {
                    AppTopBar(
                        title = getScreenTitle(currentRoute),
                        onMenuClick = {
                            scope.launch {
                                drawerState.open()
                            }
                        }
                    )
                }
            ) { paddingValues ->
                NavHost(
                    navController = navController,
                    startDestination = Screen.Home.route,
                    modifier = Modifier.padding(paddingValues)
                ) {
                    composable(
                        route = Screen.Home.route,
                        exitTransition = {
                            slideOutHorizontally(
                                targetOffsetX = { -it },
                                animationSpec = tween(300)
                            )
                        },
                        popEnterTransition = {
                            slideInHorizontally(
                                initialOffsetX = { -it },
                                animationSpec = tween(300)
                            )
                        }
                    ) {
                        HomeScreen(
                            onScanClick = { scanId ->
                                navController.navigate(Screen.ScanDetail.createRoute(scanId))
                            }
                        )
                    }
                    composable(
                        route = Screen.Settings.route,
                        exitTransition = {
                            slideOutHorizontally(
                                targetOffsetX = { -it },
                                animationSpec = tween(300)
                            )
                        },
                        popEnterTransition = {
                            slideInHorizontally(
                                initialOffsetX = { -it },
                                animationSpec = tween(300)
                            )
                        }
                    ) {
                        SettingsScreen()
                    }
                    composable(
                        route = Screen.ScanDetail.route,
                        arguments = listOf(
                            navArgument("scanId") { type = NavType.StringType }
                        ),
                        enterTransition = {
                            slideInHorizontally(
                                initialOffsetX = { it },
                                animationSpec = tween(300)
                            )
                        },
                        popExitTransition = {
                            slideOutHorizontally(
                                targetOffsetX = { it },
                                animationSpec = tween(300)
                            )
                        }
                    ) { backStackEntry ->
                        val scanId = backStackEntry.arguments?.getString("scanId") ?: ""
                        ScanDetailScreen(
                            scanId = scanId,
                            onBackClick = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }
}

private fun getScreenTitle(route: String): String {
    return when (route) {
        Screen.Home.route -> "Inicio"
        Screen.Settings.route -> "Configuración"
        else -> "Mymo App"
    }
}
