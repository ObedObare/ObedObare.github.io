package com.luminastudios.app.ui.screens.features

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.luminastudios.app.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdvancedFeaturesScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val sensorManager = remember { context.getSystemService(Context.SENSOR_SERVICE) as SensorManager }
    
    var lightLevel by remember { mutableFloatStateOf(0f) }
    var proximity by remember { mutableFloatStateOf(0f) }
    
    val sensorListener = remember {
        object : SensorEventListener {
            override fun onSensorChanged(event: SensorEvent?) {
                event?.let {
                    when (it.sensor.type) {
                        Sensor.TYPE_LIGHT -> lightLevel = it.values[0]
                        Sensor.TYPE_PROXIMITY -> proximity = it.values[0]
                    }
                }
            }
            override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
        }
    }

    DisposableEffect(Unit) {
        val lightSensor = sensorManager.getDefaultSensor(Sensor.TYPE_LIGHT)
        val proximitySensor = sensorManager.getDefaultSensor(Sensor.TYPE_PROXIMITY)
        
        sensorManager.registerListener(sensorListener, lightSensor, SensorManager.SENSOR_DELAY_UI)
        sensorManager.registerListener(sensorListener, proximitySensor, SensorManager.SENSOR_DELAY_UI)
        
        onDispose {
            sensorManager.unregisterListener(sensorListener)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Week 9: Sensors & Hardware", color = WarmCream) },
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
            modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Real-time Device Sensors", color = GoldAmber, style = MaterialTheme.typography.titleMedium)
            
            SensorCard(
                title = "Light Sensor",
                value = "${lightLevel.toInt()} lux",
                description = "Measures ambient light intensity"
            )
            
            SensorCard(
                title = "Proximity Sensor",
                value = if (proximity < 5) "NEAR" else "FAR",
                description = "Detects objects close to the screen"
            )

            Spacer(Modifier.height(24.dp))
            
            Text("Weekly Integration Status", color = GoldAmber, style = MaterialTheme.typography.titleMedium)
            
            LinearProgressIndicator(
                progress = { 1.0f },
                modifier = Modifier.fillMaxWidth().height(8.dp),
                color = GoldAmber,
                trackColor = BorderColor
            )
            
            Text("Weeks 1-11 Fully Integrated", color = WarmCream)
            
            Card(
                colors = CardDefaults.cardColors(containerColor = CardSurface),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("✓ UI & Navigation (W1-3)", color = GreenAccent)
                    Text("✓ SQLite & Data (W4-7)", color = GreenAccent)
                    Text("✓ Gestures & Input (W8)", color = GreenAccent)
                    Text("✓ Hardware & Sensors (W9)", color = GreenAccent)
                    Text("✓ Testing & Refinement (W10-11)", color = GreenAccent)
                }
            }
        }
    }
}

@Composable
fun SensorCard(title: String, value: String, description: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = CardSurface)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(title, color = GoldAmber, style = MaterialTheme.typography.labelLarge)
                Text(description, color = MutedText, style = MaterialTheme.typography.bodySmall)
            }
            Text(value, color = WarmCream, style = MaterialTheme.typography.headlineSmall)
        }
    }
}
