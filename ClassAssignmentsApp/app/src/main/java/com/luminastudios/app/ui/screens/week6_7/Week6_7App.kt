package com.luminastudios.app.ui.screens.week6_7

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * Week 6-7 Assignment: Networking and Advanced Storage
 * Requirements:
 * - Client-Server Architecture (Simulated)
 * - JSON Data Format
 * - Networking Workflow (Fetch Data)
 * - CRUD operations visualization
 */
@Composable
fun Week6_7App() {
    var isLoading by remember { mutableStateOf(false) }
    var networkData by remember { mutableStateOf<List<StudentJson>>(emptyList()) }
    var statusMessage by remember { mutableStateOf("Ready to fetch data from API...") }
    val scope = rememberCoroutineScope()

    // Simulated API Fetch
    suspend fun fetchStudents() {
        isLoading = true
        statusMessage = "Connecting to server (REST API)..."
        delay(1500)
        statusMessage = "Parsing JSON response..."
        delay(1000)
        networkData = listOf(
            StudentJson("BIT001", "John Mwangi", "BIT", 3),
            StudentJson("BIT002", "Mary Atieno", "BBIT", 2),
            StudentJson("BIT003", "Samuel Kamau", "CS", 4)
        )
        isLoading = false
        statusMessage = "Data synchronized successfully!"
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Week 6-7: Networking & JSON", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Text(statusMessage, color = MaterialTheme.colorScheme.primary, fontSize = 14.sp)
        
        Spacer(Modifier.height(16.dp))
        
        Button(
            onClick = { 
                networkData = emptyList()
                statusMessage = "Initiating GET /students..."
                scope.launch { fetchStudents() } 
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = !isLoading
        ) {
            if (isLoading) CircularProgressIndicator(modifier = Modifier.size(24.dp), color = Color.White)
            else Text("Fetch Students (GET)")
        }
        
        Spacer(Modifier.height(24.dp))
        
        Text("Network Response (JSON Objects):", fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(8.dp))
        
        if (networkData.isEmpty() && !isLoading) {
            Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                Text("Click fetch to simulate network request", color = Color.Gray)
            }
        } else {
            LazyColumn(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(networkData) { student ->
                    JsonStudentCard(student)
                }
            }
        }
        
        Spacer(Modifier.height(16.dp))
        
        Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text("Networking Concept Evidence:", fontWeight = FontWeight.Bold)
                Text("• Protocol: HTTP/1.1", fontSize = 12.sp)
                Text("• Format: Application/JSON", fontSize = 12.sp)
                Text("• Architecture: Client-Server", fontSize = 12.sp)
            }
        }
    }
}

@Composable
fun JsonStudentCard(student: StudentJson) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Refresh, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
            Spacer(Modifier.width(16.dp))
            Column {
                Text(student.name, fontWeight = FontWeight.Bold)
                Text("Reg: ${student.regno} | ${student.course}", fontSize = 14.sp)
                Text("Raw JSON: {\"name\":\"${student.name}\", ...}", fontSize = 10.sp, color = Color.Gray)
            }
        }
    }
}

data class StudentJson(val regno: String, val name: String, val course: String, val year: Int)
