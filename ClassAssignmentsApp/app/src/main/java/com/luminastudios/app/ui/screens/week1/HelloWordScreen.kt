package com.luminastudios.app.ui.screens.week1

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Week 1 Assignment: 
 * - Change App Title
 * - Change Background Color
 * - Change Font Size
 * - Add Button
 */
@Composable
fun HelloWorldScreen() {
    var title by remember { mutableStateOf("Hello World Mobile App") }
    var bgColor by remember { mutableStateOf(Color(0xFFE3F2FD)) } // Light Blue
    var fontSize by remember { mutableFloatStateOf(24f) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(bgColor),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = title,
            fontSize = fontSize.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )
        
        Spacer(modifier = Modifier.height(32.dp))
        
        Button(onClick = {
            title = "Lumina Studios - Week 1"
            bgColor = Color(0xFFF1F8E9) // Light Green
            fontSize = 32f
        }) {
            Text("Complete Week 1 Task")
        }
    }
}
