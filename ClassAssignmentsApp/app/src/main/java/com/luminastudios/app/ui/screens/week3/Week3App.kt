package com.luminastudios.app.ui.screens.week3

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Week 3 Assignment: Build a Complete UI Prototype
 * Requirements:
 * - 5 Screens minimum (Splash, Login, Home, Profile, Settings)
 * - Navigation working
 * - Responsive design
 * - Modern UI
 */
@Composable
fun Week3App() {
    var currentScreen by remember { mutableStateOf("splash") }
    
    LaunchedEffect(currentScreen) {
        if (currentScreen == "splash") {
            kotlinx.coroutines.delay(2000)
            currentScreen = "login"
        }
    }

    Scaffold(
        bottomBar = {
            if (currentScreen != "splash" && currentScreen != "login") {
                BottomNavigationBar(currentScreen) { currentScreen = it }
            }
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding)) {
            when (currentScreen) {
                "splash" -> SplashScreen()
                "login" -> LoginScreen(onLogin = { currentScreen = "home" })
                "home" -> HomeScreen()
                "profile" -> ProfileScreen()
                "settings" -> SettingsScreen()
            }
        }
    }
}

@Composable
fun SplashScreen() {
    Box(
        modifier = Modifier.fillMaxSize().background(Color(0xFF6200EE)),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(Icons.Default.Star, contentDescription = null, tint = Color.White, modifier = Modifier.size(100.dp))
            Spacer(Modifier.height(16.dp))
            Text("Student Pro", color = Color.White, fontSize = 32.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun LoginScreen(onLogin: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Welcome Back", fontSize = 32.sp, fontWeight = FontWeight.Bold)
        Text("Sign in to continue", color = Color.Gray)
        
        Spacer(Modifier.height(48.dp))
        
        OutlinedTextField(value = "", onValueChange = {}, label = { Text("Email") }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(16.dp))
        OutlinedTextField(value = "", onValueChange = {}, label = { Text("Password") }, modifier = Modifier.fillMaxWidth())
        
        Spacer(Modifier.height(32.dp))
        
        Button(onClick = onLogin, modifier = Modifier.fillMaxWidth().height(56.dp), shape = RoundedCornerShape(12.dp)) {
            Text("Login")
        }
    }
}

@Composable
fun HomeScreen() {
    val tasks = listOf("Math Assignment", "Research Paper", "App Dev Lab", "Database Quiz")
    
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Recent Tasks", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(16.dp))
        
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(tasks) { task ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.List, contentDescription = null)
                        Spacer(Modifier.width(16.dp))
                        Text(task, fontSize = 18.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun ProfileScreen() {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Surface(modifier = Modifier.size(120.dp), shape = RoundedCornerShape(60.dp), color = Color.LightGray) {
            Icon(Icons.Default.Person, contentDescription = null, modifier = Modifier.padding(24.dp))
        }
        Spacer(Modifier.height(16.dp))
        Text("Obed Obare", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text("obed.obare@student.com", color = Color.Gray)
        
        Spacer(Modifier.height(32.dp))
        
        HorizontalDivider()
        ProfileItem("Student ID", "BIT-123-456")
        ProfileItem("Course", "Bachelor of IT")
        ProfileItem("Semester", "7")
    }
}

@Composable
fun ProfileItem(label: String, value: String) {
    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, fontWeight = FontWeight.Medium)
        Text(value, color = Color.Gray)
    }
}

@Composable
fun SettingsScreen() {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Settings", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(16.dp))
        
        ListItem(headlineContent = { Text("Notifications") }, trailingContent = { Switch(checked = true, onCheckedChange = {}) })
        ListItem(headlineContent = { Text("Dark Mode") }, trailingContent = { Switch(checked = false, onCheckedChange = {}) })
        ListItem(headlineContent = { Text("Language") }, trailingContent = { Text("English", color = Color.Gray) })
    }
}

@Composable
fun BottomNavigationBar(currentScreen: String, onNavigate: (String) -> Unit) {
    NavigationBar {
        NavigationBarItem(
            selected = currentScreen == "home",
            onClick = { onNavigate("home") },
            icon = { Icon(Icons.Default.Home, null) },
            label = { Text("Home") }
        )
        NavigationBarItem(
            selected = currentScreen == "profile",
            onClick = { onNavigate("profile") },
            icon = { Icon(Icons.Default.Person, null) },
            label = { Text("Profile") }
        )
        NavigationBarItem(
            selected = currentScreen == "settings",
            onClick = { onNavigate("settings") },
            icon = { Icon(Icons.Default.Settings, null) },
            label = { Text("Settings") }
        )
    }
}
