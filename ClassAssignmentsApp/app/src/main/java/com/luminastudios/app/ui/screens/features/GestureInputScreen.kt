package com.luminastudios.app.ui.screens.features

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import com.luminastudios.app.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GestureInputScreen(onBack: () -> Unit) {
    var lastInteraction by remember { mutableStateOf("Try interacting below") }
    var inputMethod by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Week 8: Input & Gestures", color = WarmCream) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = WarmCream)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = DeepCharcoal)
            )
        },
        containerColor = DeepCharcoal
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Text("Class-Based Input Handling Simulation", color = GoldAmber, style = MaterialTheme.typography.titleMedium)

            // Keyboard Simulation
            OutlinedTextField(
                value = inputMethod,
                onValueChange = { 
                    inputMethod = it
                    lastInteraction = "Keyboard: Typed '$it'"
                },
                label = { Text("Keyboard Input") },
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = GoldAmber,
                    unfocusedBorderColor = BorderColor,
                    focusedTextColor = WarmCream,
                    unfocusedTextColor = WarmCream
                )
            )

            // Touch Gestures Box
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .background(CardSurface, RoundedCornerShape(16.dp))
                    .pointerInput(Unit) {
                        detectTapGestures(
                            onTap = { lastInteraction = "Touch: Tap detected" },
                            onDoubleTap = { lastInteraction = "Touch: Double Tap detected" },
                            onLongPress = { lastInteraction = "Touch: Long Press detected" }
                        )
                    },
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Gesture Area", color = MutedText)
                    Text("(Tap, Double Tap, or Long Press)", style = MaterialTheme.typography.labelSmall, color = MutedText)
                }
            }

            // Event Log
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MutedSurface)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Interaction Log:", color = GoldAmber, style = MaterialTheme.typography.labelMedium)
                    Spacer(Modifier.height(8.dp))
                    Text(lastInteraction, color = WarmCream, style = MaterialTheme.typography.bodyLarge)
                }
            }
        }
    }
}
