package com.luminastudios.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.luminastudios.app.data.local.UserPreferences
import com.luminastudios.app.ui.theme.*

@Composable
fun LoginScreen(onNavigate: () -> Unit) {
    val context = LocalContext.current
    val userPrefs = remember { UserPreferences(context) }
    
    var tab by remember { mutableStateOf(0) }
    var phone by remember { mutableStateOf("+254 ") }
    var password by remember { mutableStateOf("") }
    var name by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(DeepCharcoal, CardSurface)))
            .padding(top = 56.dp, start = 28.dp, end = 28.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // ... (rest of the logo part) ...
        // Logo
        Text("📸", style = MaterialTheme.typography.displayLarge)
        Text("Lumina Studios", style = MaterialTheme.typography.headlineLarge.copy(color = WarmCream))
        Text("Kenya's Photography Platform", style = MaterialTheme.typography.bodyMedium.copy(color = MutedText))

        Spacer(Modifier.height(28.dp))

        // Tab switcher
        TabRow(
            selectedTabIndex = tab,
            containerColor = MutedSurface,
            contentColor = GoldAmber,
            modifier = Modifier.clip(RoundedCornerShape(12.dp))
        ) {
            listOf("Sign In", "Sign Up").forEachIndexed { i, label ->
                Tab(selected = tab == i, onClick = { tab = i }, text = {
                    Text(label, color = if (tab == i) GoldAmber else MutedText)
                })
            }
        }

        Spacer(Modifier.height(24.dp))

        if (tab == 1) {
            OutlinedTextField(
                value = name, onValueChange = { name = it },
                label = { Text("Full Name") }, placeholder = { Text("e.g. Amina Wanjiku") },
                modifier = Modifier.fillMaxWidth(),
                colors = fieldColors()
            )
            Spacer(Modifier.height(12.dp))
        }

        OutlinedTextField(
            value = phone, onValueChange = { phone = it },
            label = { Text("Phone Number (+254)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            modifier = Modifier.fillMaxWidth(),
            colors = fieldColors()
        )
        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = password, onValueChange = { password = it },
            label = { Text("Password") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth(),
            colors = fieldColors()
        )

        if (tab == 0) {
            Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.CenterEnd) {
                TextButton(onClick = {}) {
                    Text("Forgot password?", color = GoldAmber, style = MaterialTheme.typography.bodyMedium)
                }
            }
        }

        Spacer(Modifier.height(20.dp))
        Button(
            onClick = {
                if (tab == 1 && name.isNotBlank()) {
                    userPrefs.setUserName(name)
                }
                onNavigate()
            },
            modifier = Modifier.fillMaxWidth().height(52.dp),
            shape = RoundedCornerShape(50),
            colors = ButtonDefaults.buttonColors(containerColor = GoldAmber)
        ) {
            Text(
                if (tab == 0) "Sign In" else "Create Account",
                color = DeepCharcoal, fontWeight = FontWeight.SemiBold
            )
        }

        Spacer(Modifier.height(20.dp))
        Text("🇰🇪  Serving Kenya since 2022 · All prices in KES",
            style = MaterialTheme.typography.bodyMedium.copy(color = MutedText))
    }
}

@Composable
private fun fieldColors() = OutlinedTextFieldDefaults.colors(
    focusedBorderColor = GoldAmber,
    unfocusedBorderColor = BorderColor,
    focusedLabelColor = GoldAmber,
    cursorColor = GoldAmber,
    focusedTextColor = WarmCream,
    unfocusedTextColor = WarmCream
)
