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
    object BookingForm     : Screen("booking/{id}") {
        fun createRoute(id: Int) = "booking/$id"
    }
    object MyBookings      : Screen("mybookings")
    object Chat            : Screen("chat/{bookingId}") {
        fun createRoute(bookingId: String) = "chat/$bookingId"
    }
    object Gallery         : Screen("gallery/{bookingId}") {
        fun createRoute(bookingId: String) = "gallery/$bookingId"
    }
    object StudentAdmin    : Screen("student_admin")
    object Hardware        : Screen("hardware")
    object Gestures        : Screen("gestures")
    object Advanced        : Screen("advanced")
}

@Composable
fun LuminaNavGraph() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Screen.Splash.route) {

        composable(Screen.Splash.route) {
            SplashScreen(onNavigate = { navController.navigate(Screen.Onboarding.route) })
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
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStackEntry ->
            BookingFormScreen(
                photographerId = backStackEntry.arguments?.getInt("id") ?: 1,
                navController = navController
            )
        }

        composable(Screen.MyBookings.route) {
            MyBookingsScreen(navController = navController)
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

        composable(Screen.StudentAdmin.route) {
            com.luminastudios.app.ui.screens.admin.StudentManagementScreen(onBack = { navController.popBackStack() })
        }

        composable(Screen.Hardware.route) {
            com.luminastudios.app.ui.screens.features.HardwareIntegrationScreen(onBack = { navController.popBackStack() })
        }

        composable(Screen.Gestures.route) {
            com.luminastudios.app.ui.screens.features.GestureInputScreen(onBack = { navController.popBackStack() })
        }

        composable(Screen.Advanced.route) {
            com.luminastudios.app.ui.screens.features.AdvancedFeaturesScreen(onBack = { navController.popBackStack() })
        }
    }
}
