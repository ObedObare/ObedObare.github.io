package com.luminastudios.app.ui.screens.admin

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.luminastudios.app.data.local.LuminaDatabaseHelper
import com.luminastudios.app.data.remote.BookingRepository
import com.luminastudios.app.data.remote.RemoteBooking
import com.luminastudios.app.data.remote.UserRepository
import com.luminastudios.app.ui.theme.*
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookingManagementScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val dbHelper = remember { LuminaDatabaseHelper(context) }
    val remoteRepo = remember { BookingRepository() }
    val userRepo = remember { UserRepository() }
    val scope = rememberCoroutineScope()
    
    var bookings by remember { mutableStateOf(listOf<BookingData>()) }
    var remoteBookings by remember { mutableStateOf(listOf<RemoteBooking>()) }
    var showAddDialog by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(false) }

    fun refreshBookings() {
        // Local refresh
        val cursor = dbHelper.getAllBookings()
        val list = mutableListOf<BookingData>()
        if (cursor.moveToFirst()) {
            do {
                list.add(BookingData(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getString(3),
                    cursor.getString(4)
                ))
            } while (cursor.moveToNext())
        }
        cursor.close()
        bookings = list

        // Remote refresh
        scope.launch {
            try {
                remoteBookings = remoteRepo.getBookings()
            } catch (e: Exception) {
                // Handle error
            }
        }
    }

    LaunchedEffect(Unit) {
        refreshBookings()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Lumina Admin: Bookings", color = WarmCream) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = WarmCream)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = DeepCharcoal)
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showAddDialog = true }, containerColor = GoldAmber) {
                Icon(Icons.Default.Add, "Add Booking", tint = DeepCharcoal)
            }
        },
        containerColor = DeepCharcoal
    ) { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp)) {
            if (bookings.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("No local bookings recorded.", color = MutedText)
                }
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(bookings) { booking ->
                        Card(colors = CardDefaults.cardColors(containerColor = CardSurface)) {
                            Column(modifier = Modifier.padding(16.dp).fillMaxWidth()) {
                                Text(booking.client, style = MaterialTheme.typography.titleMedium, color = WarmCream)
                                Text("${booking.service} · ${booking.location}", color = GoldAmber)
                                Text("Date: ${booking.date}", color = MutedText, style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                }
            }
        }

        if (showAddDialog) {
            AddBookingDialog(
                onDismiss = { showAddDialog = false },
                onAdd = { client, service, loc, date ->
                    scope.launch {
                        isLoading = true
                        try {
                            // Save locally (Logbook Requirement)
                            dbHelper.addBooking(client, service, loc, date)
                            
                            // Save to Supabase (User Requirement)
                            userRepo.getCurrentUser()?.id?.let { userId ->
                                remoteRepo.saveBooking(RemoteBooking(
                                    user_id = userId,
                                    client_name = client,
                                    service_type = service,
                                    location = loc,
                                    date = date
                                ))
                            }
                            refreshBookings()
                        } catch (e: Exception) {
                            // Handle error
                        } finally {
                            isLoading = false
                            showAddDialog = false
                        }
                    }
                }
            )
        }
    }
}

@Composable
fun AddBookingDialog(onDismiss: () -> Unit, onAdd: (String, String, String, String) -> Unit) {
    var client by remember { mutableStateOf("") }
    var service by remember { mutableStateOf("Photography") }
    var location by remember { mutableStateOf("") }
    var date by remember { mutableStateOf("2025-08-14") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Log Local Booking") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                TextField(value = client, onValueChange = { client = it }, label = { Text("Client Name") })
                TextField(value = service, onValueChange = { service = it }, label = { Text("Service (Photo/Video)") })
                TextField(value = location, onValueChange = { location = it }, label = { Text("Location") })
                TextField(value = date, onValueChange = { date = it }, label = { Text("Date") })
            }
        },
        confirmButton = {
            Button(onClick = { onAdd(client, service, location, date) }) { Text("Save") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}

data class BookingData(val id: Int, val client: String, val service: String, val location: String, val date: String)
