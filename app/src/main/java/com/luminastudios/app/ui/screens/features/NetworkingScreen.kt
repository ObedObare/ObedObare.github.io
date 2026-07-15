package com.luminastudios.app.ui.screens.features

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.luminastudios.app.ui.theme.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NetworkingScreen(onBack: () -> Unit) {
    var isLoading by remember { mutableStateOf(false) }
    var networkData by remember { mutableStateOf<List<PhotoJson>>(emptyList()) }
    var statusMessage by remember { mutableStateOf("Ready to sync with server...") }
    val scope = rememberCoroutineScope()

    suspend fun fetchPhotos() {
        isLoading = true
        statusMessage = "Connecting to Lumina Cloud API..."
        delay(1500)
        statusMessage = "Parsing JSON response..."
        delay(1000)
        networkData = listOf(
            PhotoJson("IMG_001", "Sunset Wedding", "Karen", "5.4 MB"),
            PhotoJson("IMG_002", "Portrait Session", "Westlands", "3.2 MB"),
            PhotoJson("IMG_003", "Corporate Event", "Nairobi CBD", "12.8 MB")
        )
        isLoading = false
        statusMessage = "Gallery synchronized!"
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Cloud Sync", color = WarmCream) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = WarmCream)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = DeepCharcoal)
            )
        },
        containerColor = DeepCharcoal
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            Text(statusMessage, color = GoldAmber, fontSize = 14.sp)
            
            Spacer(Modifier.height(16.dp))
            
            Button(
                onClick = { 
                    networkData = emptyList()
                    scope.launch { fetchPhotos() } 
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = !isLoading,
                colors = ButtonDefaults.buttonColors(containerColor = GoldAmber)
            ) {
                if (isLoading) CircularProgressIndicator(modifier = Modifier.size(24.dp), color = DeepCharcoal)
                else Text("Sync Gallery (GET /photos)", color = DeepCharcoal)
            }
            
            Spacer(Modifier.height(24.dp))
            
            if (networkData.isEmpty() && !isLoading) {
                Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Text("Tap sync to retrieve remote photo data", color = MutedText)
                }
            } else {
                LazyColumn(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(networkData) { photo ->
                        Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = CardSurface)) {
                            Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Refresh, contentDescription = null, tint = GoldAmber)
                                Spacer(Modifier.width(16.dp))
                                Column {
                                    Text(photo.title, fontWeight = FontWeight.Bold, color = WarmCream)
                                    Text("${photo.location} | ${photo.sizeInfo}", fontSize = 14.sp, color = MutedText)
                                    Text("ID: ${photo.id}", fontSize = 10.sp, color = MutedText)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

data class PhotoJson(val id: String, val title: String, val location: String, val sizeInfo: String)
