package com.luminastudios.app.ui.screens.week8

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Week 8 Assignment: Handling User Input and Events
 * Requirements:
 * - Keyboard Input Handling
 * - Touch Gesture Handling (Tap, Swipe, Long Press)
 * - Class-Based Design Approach (Simulated via helper class)
 * - Event Logging
 */
@Composable
fun Week8App() {
    var eventLog by remember { mutableStateOf("Ready for user input...") }
    val eventHandler = remember { EventHandler { eventLog = it } }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Week 8: Input & Events", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(16.dp))
        
        Text("Class-Based Event Handler (OOP)", color = MaterialTheme.colorScheme.primary)
        Spacer(Modifier.height(8.dp))
        
        // Keyboard Input Simulation
        OutlinedTextField(
            value = "",
            onValueChange = { eventHandler.onKeyPress(it) },
            label = { Text("Keyboard Input Controller") },
            modifier = Modifier.fillMaxWidth()
        )
        
        Spacer(Modifier.height(24.dp))
        
        // Gesture Area
        Text("Gesture Recognition Area:", fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(8.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(16.dp))
                .pointerInput(Unit) {
                    detectTapGestures(
                        onTap = { eventHandler.onTap() },
                        onDoubleTap = { eventHandler.onDoubleTap() },
                        onLongPress = { eventHandler.onLongPress() }
                    )
                },
            contentAlignment = Alignment.Center
        ) {
            Text("TAP / DOUBLE TAP / LONG PRESS", color = Color.Gray, fontSize = 12.sp)
        }
        
        Spacer(Modifier.height(24.dp))
        
        // Event Log
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Interaction Log:", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                Spacer(Modifier.height(8.dp))
                Text(eventLog, fontSize = 16.sp)
            }
        }
    }
}

/**
 * Class-based design as required by Week 8 Notes
 */
class EventHandler(private val onUpdate: (String) -> Unit) {
    fun onKeyPress(key: String) {
        onUpdate("Event: Key Pressed -> $key")
    }
    
    fun onTap() {
        onUpdate("Event: Single Tap detected")
    }
    
    fun onDoubleTap() {
        onUpdate("Event: Double Tap detected")
    }
    
    fun onLongPress() {
        onUpdate("Event: Long Press detected")
    }
}
