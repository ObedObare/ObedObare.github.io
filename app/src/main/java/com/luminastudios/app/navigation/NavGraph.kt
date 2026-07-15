package com.luminastudios.app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.luminastudios.app.ui.screens.*

sealed class Screen(val route: String) {
    object Splash          : Screen("splash")
    object Onboarding      : Screen("onboarding")
    object Login           : Screen("login")
    object Home            : Screen("home")
    object PhotographerProfile : Screen("photographer/{id}") {
        fun createRoute(id: Int) = "photographer/$id"
    }
    object Portfolio       : Screen("portfolio/{id}") {
        fun createRoute(id: Int) = "portfolio/$id"
    }
    object BookingForm     : Screen("booking/{id}?pkgName={pkgName}") {
        fun createRoute(id: Int, packageName: String? = null) = 
            if (packageName != null) "booking/$id?pkgName=$packageName" else "booking/$id"
    }
    object MyBookings      : Screen("mybookings")
    object BookingDetails  : Screen("booking_details/{bookingId}") {
        fun createRoute(bookingId: String) = "booking_details/$bookingId"
    }
    object Messages        : Screen("messages")
    object Chat            : Screen("chat/{chatId}?chatType={chatType}") {
        fun createRoute(chatId: String, chatType: String = "DIRECT") = "chat/$chatId?chatType=$chatType"
    }
    object Gallery         : Screen("gallery/{bookingId}") {
        fun createRoute(bookingId: String) = "gallery/$bookingId"
    }
    object AdminBookings   : Screen("admin_bookings")
    object Networking      : Screen("networking")
    object Gestures        : Screen("gestures")
    object Hardware        : Screen("hardware")
    object WebDashboard    : Screen("web_dashboard")
    object Pricing         : Screen("pricing")
}

@Composable
fun LuminaNavGraph() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Screen.Splash.route) {

        composable(Screen.Splash.route) {
            SplashScreen(
                onNavigateToHome = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                },
                onNavigateToAuth = {
                    navController.navigate(Screen.Onboarding.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Onboarding.route) {
            OnboardingScreen(onNavigate = { navController.navigate(Screen.Login.route) })
        }

        composable(Screen.Login.route) {
            LoginScreen(onNavigate = {
                navController.navigate(Screen.Home.route) {
                    popUpTo(Screen.Splash.route) { inclusive = true }
                }
            })
        }

        composable(Screen.Home.route) {
            HomeScreen(navController = navController)
        }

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
            arguments = listOf(
                navArgument("id") { type = NavType.IntType },
                navArgument("pkgName") { 
                    type = NavType.StringType
                    nullable = true
                    defaultValue = null
                }
            )
        ) { backStackEntry ->
            BookingFormScreen(
                photographerId = backStackEntry.arguments?.getInt("id") ?: 1,
                packageName = backStackEntry.arguments?.getString("pkgName"),
                navController = navController
            )
        }

        composable(Screen.MyBookings.route) {
            MyBookingsScreen(navController = navController)
        }

        composable(
            Screen.BookingDetails.route,
            arguments = listOf(navArgument("bookingId") { type = NavType.StringType })
        ) { backStackEntry ->
            BookingDetailsScreen(
                bookingId = backStackEntry.arguments?.getString("bookingId") ?: "",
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

        composable(Screen.AdminBookings.route) {
            com.luminastudios.app.ui.screens.admin.BookingManagementScreen(onBack = { navController.popBackStack() })
        }

        composable(Screen.Networking.route) {
            com.luminastudios.app.ui.screens.features.NetworkingScreen(onBack = { navController.popBackStack() })
        }

        composable(Screen.Gestures.route) {
            com.luminastudios.app.ui.screens.features.GestureInputScreen(onBack = { navController.popBackStack() })
        }

        composable(Screen.Hardware.route) {
            com.luminastudios.app.ui.screens.features.HardwareIntegrationScreen(onBack = { navController.popBackStack() })
        }

        composable(Screen.WebDashboard.route) {
            WebDashboardScreen(onBack = { navController.popBackStack() })
        }

        composable(Screen.Pricing.route) {
            PricingScreen(navController = navController)
        }

        composable(Screen.Messages.route) {
            MessagesListScreen(navController = navController)
        }

        composable(
            Screen.Chat.route,
            arguments = listOf(
                navArgument("chatId") { type = NavType.StringType },
                navArgument("chatType") { 
                    type = NavType.StringType
                    defaultValue = "DIRECT"
                }
            )
        ) { backStackEntry ->
            IndividualChatScreen(
                chatId = backStackEntry.arguments?.getString("chatId") ?: "",
                chatType = backStackEntry.arguments?.getString("chatType") ?: "DIRECT",
                navController = navController
            )
        }
    }
}
