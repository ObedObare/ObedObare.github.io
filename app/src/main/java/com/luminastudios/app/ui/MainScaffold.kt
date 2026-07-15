package com.luminastudios.app.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.luminastudios.app.navigation.Screen
import com.luminastudios.app.ui.screens.*
import com.luminastudios.app.ui.screens.admin.*
import com.luminastudios.app.ui.screens.features.*
import com.luminastudios.app.ui.theme.GoldAmber
import com.luminastudios.app.ui.theme.MutedSurface
import com.luminastudios.app.ui.theme.MutedText
import com.luminastudios.app.ui.theme.CardSurface

@Composable
fun MainScaffold() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    // Define routes that should show the bottom bar
    val bottomBarRoutes = listOf(
        Screen.Home.route, 
        "discover", 
        "ai_assistant", 
        Screen.Pricing.route,
        Screen.MyBookings.route, 
        "messages",
        "socials"
    )
    val showBottomBar = currentDestination?.route in bottomBarRoutes

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(containerColor = CardSurface) {
                    val items = listOf(
                        Triple("🏠", "Home", Screen.Home.route),
                        Triple("🔍", "Discover", "discover"),
                        Triple("🤖", "AI", "ai_assistant"),
                        Triple("💰", "Pricing", Screen.Pricing.route),
                        Triple("📅", "Bookings", Screen.MyBookings.route),
                        Triple("💬", "Messages", "messages"),
                        Triple("🌐", "Socials", "socials")
                    )
                    
                    items.forEach { (icon, label, route) ->
                        val selected = currentDestination?.hierarchy?.any { it.route == route } == true
                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                navController.navigate(route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = { Text(icon) },
                            label = { Text(label) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = GoldAmber,
                                selectedTextColor = GoldAmber,
                                unselectedIconColor = MutedText,
                                unselectedTextColor = MutedText,
                                indicatorColor = MutedSurface
                            )
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            NavHost(navController = navController, startDestination = Screen.Splash.route) {
                // Auth Flow
                composable(Screen.Splash.route) {
                    SplashScreen(
                        onNavigateToHome = { navController.navigate(Screen.Home.route) { popUpTo(Screen.Splash.route) { inclusive = true } } },
                        onNavigateToAuth = { navController.navigate(Screen.Onboarding.route) { popUpTo(Screen.Splash.route) { inclusive = true } } }
                    )
                }
                composable(Screen.Onboarding.route) { OnboardingScreen(onNavigate = { navController.navigate(Screen.Login.route) }) }
                composable(Screen.Login.route) { LoginScreen(onNavigate = { navController.navigate(Screen.Home.route) { popUpTo(0) } }) }
                
                // Dashboard Tabs
                composable(Screen.Home.route) { HomeScreen(navController = navController) }
                composable("discover") { DiscoverScreen(navController = navController) }
                composable("ai_assistant") { AiAssistantScreen(navController = navController) }
                composable(Screen.Pricing.route) { PricingScreen(navController = navController) }
                composable(Screen.MyBookings.route) { MyBookingsScreen(navController = navController) }
                composable("messages") { MessagesListScreen(navController = navController) }
                composable("socials") { SocialsScreen(navController = navController) }
                
                // Detailed Screens
                composable(
                    Screen.PhotographerProfile.route,
                    arguments = listOf(navArgument("id") { type = NavType.IntType })
                ) { backStackEntry ->
                    PhotographerProfileScreen(
                        photographerId = backStackEntry.arguments?.getInt("id") ?: 1,
                        navController = navController
                    )
                }

                composable(
                    Screen.Portfolio.route,
                    arguments = listOf(navArgument("id") { type = NavType.IntType })
                ) { backStackEntry ->
                    PortfolioGridScreen(
                        photographerId = backStackEntry.arguments?.getInt("id") ?: 1,
                        onBack = { navController.popBackStack() }
                    )
                }

                composable(
                    Screen.BookingForm.route,
                    arguments = listOf(navArgument("id") { type = NavType.IntType })
                ) { backStackEntry ->
                    BookingFormScreen(
                        photographerId = backStackEntry.arguments?.getInt("id") ?: 1,
                        navController = navController
                    )
                }

                composable(
                    Screen.Chat.route,
                    arguments = listOf(navArgument("bookingId") { type = NavType.StringType })
                ) { backStackEntry ->
                    ChatScreen(
                        bookingId = backStackEntry.arguments?.getString("bookingId") ?: "",
                        onBack = { navController.popBackStack() }
                    )
                }

                composable(
                    Screen.Gallery.route,
                    arguments = listOf(navArgument("bookingId") { type = NavType.StringType })
                ) { backStackEntry ->
                    DeliverablesGalleryScreen(
                        bookingId = backStackEntry.arguments?.getString("bookingId") ?: "",
                        onBack = { navController.popBackStack() }
                    )
                }

                // Logbook Modules
                composable(Screen.AdminBookings.route) {
                    BookingManagementScreen(onBack = { navController.popBackStack() })
                }

                composable(Screen.Networking.route) {
                    NetworkingScreen(onBack = { navController.popBackStack() })
                }

                composable(Screen.Gestures.route) {
                    GestureInputScreen(onBack = { navController.popBackStack() })
                }

                composable(Screen.Hardware.route) {
                    HardwareIntegrationScreen(onBack = { navController.popBackStack() })
                }
            }
        }
    }
}
