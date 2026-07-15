package com.luminastudios.app.ui.screens.final_app

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.*
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.luminastudios.app.ui.screens.week3.SplashScreen
import com.luminastudios.app.ui.screens.week2.LoginScreen
import com.luminastudios.app.ui.screens.week4_5.Week4_5App
import com.luminastudios.app.ui.screens.week6_7.Week6_7App
import com.luminastudios.app.ui.screens.week8.Week8App
import com.luminastudios.app.ui.screens.week9.Week9App

/**
 * Week 10-11 Assignment: Comprehensive Integration & Testing
 * Final redevelopment combining all weekly tasks into one app.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FinalIntegratedApp() {
    var currentScreen by remember { mutableStateOf("splash") }
    
    LaunchedEffect(currentScreen) {
        if (currentScreen == "splash") {
            kotlinx.coroutines.delay(2000)
            currentScreen = "login"
        }
    }

    Scaffold(
        topBar = {
            if (currentScreen != "splash" && currentScreen != "login") {
                TopAppBar(
                    title = { Text("Logbook Complete", color = Color.White) },
                    actions = {
                        IconButton(onClick = { currentScreen = "login" }) {
                            Icon(Icons.AutoMirrored.Filled.ExitToApp, null, tint = Color.White)
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primary)
                )
            }
        },
        bottomBar = {
            if (currentScreen != "splash" && currentScreen != "login") {
                NavigationBar {
                    NavigationBarItem(
                        selected = currentScreen == "database",
                        onClick = { currentScreen = "database" },
                        icon = { Icon(Icons.Default.List, null) },
                        label = { Text("Data") }
                    )
                    NavigationBarItem(
                        selected = currentScreen == "networking",
                        onClick = { currentScreen = "networking" },
                        icon = { Icon(Icons.Default.Refresh, null) },
                        label = { Text("Net") }
                    )
                    NavigationBarItem(
                        selected = currentScreen == "events",
                        onClick = { currentScreen = "events" },
                        icon = { Icon(Icons.Default.Notifications, null) },
                        label = { Text("Events") }
                    )
                    NavigationBarItem(
                        selected = currentScreen == "hardware",
                        onClick = { currentScreen = "hardware" },
                        icon = { Icon(Icons.Default.CheckCircle, null) },
                        label = { Text("HW") }
                    )
                }
            }
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding)) {
            when (currentScreen) {
                "splash" -> SplashScreen()
                "login" -> LoginScreen(onLogin = { currentScreen = "database" }, onNavigateToRegister = {})
                "database" -> Week4_5App()
                "networking" -> Week6_7App()
                "events" -> Week8App()
                "hardware" -> Week9App()
            }
        }
    }
}
