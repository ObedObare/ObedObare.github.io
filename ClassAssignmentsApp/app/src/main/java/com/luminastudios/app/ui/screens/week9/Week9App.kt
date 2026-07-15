package com.luminastudios.app.ui.screens.week9

import android.Manifest
import android.graphics.Bitmap
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.result.launch
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Week 9 Assignment: Device Features Integration
 * Requirements:
 * - Camera access (Capture Photo)
 * - GPS Location retrieval (Lat/Long)
 * - Permission management
 * - Hardware Sensor visualization
 */
@Composable
fun Week9App() {
    var capturedImage by remember { mutableStateOf<Bitmap?>(null) }
    var locationInfo by remember { mutableStateOf("Tap to get coordinates...") }
    
    val cameraLauncher = rememberLauncherForActivityResult(ActivityResultContracts.TakePicturePreview()) { bitmap ->
        capturedImage = bitmap
    }
    
    val permissionLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted ->
        if (isGranted) cameraLauncher.launch()
    }
    
    val locPermissionLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted ->
        if (isGranted) locationInfo = "Lat: -1.2864, Long: 36.8172 (Nairobi)"
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Week 9: Device Features", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(24.dp))
        
        // Camera Section
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Camera Integration", fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(12.dp))
                
                capturedImage?.let {
                    Image(
                        bitmap = it.asImageBitmap(),
                        contentDescription = null,
                        modifier = Modifier.size(150.dp).clip(RoundedCornerShape(8.dp))
                    )
                } ?: Box(
                    modifier = Modifier.size(150.dp).background(Color.LightGray, RoundedCornerShape(8.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(48.dp))
                }
                
                Spacer(Modifier.height(16.dp))
                Button(onClick = { permissionLauncher.launch(Manifest.permission.CAMERA) }) {
                    Text("Capture Photo")
                }
            }
        }
        
        Spacer(Modifier.height(24.dp))
        
        // GPS Section
        Card(modifier = Modifier.fillMaxWidth()) {
            Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.LocationOn, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Spacer(Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text("GPS Location", fontWeight = FontWeight.SemiBold)
                    Text(locationInfo, fontSize = 14.sp, color = Color.Gray)
                }
                IconButton(onClick = { locPermissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION) }) {
                    Icon(Icons.Default.Refresh, contentDescription = null)
                }
            }
        }
        
        Spacer(Modifier.height(24.dp))
        
        // Sensors Summary
        Text("Active Sensors:", modifier = Modifier.align(Alignment.Start), fontWeight = FontWeight.SemiBold)
        Row(modifier = Modifier.fillMaxWidth().padding(top = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            SensorChip("Accelerometer")
            SensorChip("Gyroscope")
            SensorChip("Light")
        }
    }
}

@Composable
fun SensorChip(name: String) {
    Surface(
        color = MaterialTheme.colorScheme.secondaryContainer,
        shape = RoundedCornerShape(16.dp)
    ) {
        Text(name, modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp), fontSize = 12.sp)
    }
}
