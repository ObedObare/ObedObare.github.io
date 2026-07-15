package com.luminastudios.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.luminastudios.app.data.Booking
import com.luminastudios.app.data.BookingStatus
import com.luminastudios.app.data.SampleData
import com.luminastudios.app.navigation.Screen
import com.luminastudios.app.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyBookingsScreen(navController: NavController) {
    Column(modifier = Modifier.fillMaxSize().background(DeepCharcoal)) {
        TopAppBar(
            title = { Text("My Bookings", color = WarmCream) },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = DeepCharcoal)
        )

        LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(SampleData.bookings) { booking ->
                BookingCard(
                    booking = booking,
                    navController = navController,
                    onMessage = { navController.navigate(Screen.Chat.createRoute(booking.id)) },
                    onViewPhotos = { navController.navigate(Screen.Gallery.createRoute(booking.id)) }
                )
            }
        }
    }
}

@Composable
fun BookingCard(booking: Booking, navController: NavController, onMessage: () -> Unit, onViewPhotos: () -> Unit) {
    val (statusColor, statusLabel) = when (booking.status) {
        BookingStatus.UPCOMING -> GreenAccent to "Upcoming"
        BookingStatus.COMPLETED -> GoldAmber to "Completed"
        BookingStatus.CANCELLED -> RedAccent to "Cancelled"
        BookingStatus.PENDING -> MutedText to "Pending"
    }

    Card(colors = CardDefaults.cardColors(containerColor = CardSurface), shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                AsyncImage("https://images.unsplash.com/photo-1531746020798-e6953c6e8e04?w=120&h=120&fit=crop",
                    contentDescription = booking.photographerName, contentScale = ContentScale.Crop,
                    modifier = Modifier.size(56.dp).clip(RoundedCornerShape(10.dp)))
                Spacer(Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(booking.photographerName, style = MaterialTheme.typography.titleLarge.copy(color = WarmCream))
                    Text(booking.sessionType, style = MaterialTheme.typography.bodyMedium.copy(color = MutedText))
                    Text(booking.id, style = MaterialTheme.typography.labelSmall.copy(color = MutedText))
                }
                Text(statusLabel, color = statusColor,
                    modifier = Modifier.background(statusColor.copy(alpha = 0.15f), RoundedCornerShape(50))
                        .padding(horizontal = 10.dp, vertical = 4.dp),
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold))
            }
            HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp), color = BorderColor)
            listOf("📅" to "${booking.dateIso} · ${booking.county}", "📍" to "${booking.locationName}, Kenya",
                "💵" to "KES ${"%,d".format(booking.amountKes)}").forEach { (icon, text) ->
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 2.dp)) {
                    Text(icon, style = MaterialTheme.typography.bodyMedium)
                    Spacer(Modifier.width(8.dp))
                    Text(text, style = MaterialTheme.typography.bodyMedium.copy(color = MutedText))
                }
            }
            Spacer(Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = { navController.navigate(Screen.BookingDetails.createRoute(booking.id)) },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(50),
                    colors = ButtonDefaults.buttonColors(containerColor = MutedSurface)
                ) {
                    Text("Details", color = WarmCream)
                }

                when (booking.status) {
                    BookingStatus.UPCOMING -> {
                        OutlinedButton(onClick = onMessage, modifier = Modifier.weight(1f), shape = RoundedCornerShape(50)) {
                            Text("Message", color = WarmCream)
                        }
                        OutlinedButton(onClick = {}, modifier = Modifier.weight(1f), shape = RoundedCornerShape(50),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = RedAccent),
                            border = androidx.compose.foundation.BorderStroke(1.dp, RedAccent.copy(alpha = 0.4f))
                        ) { Text("Cancel") }
                    }
                    BookingStatus.COMPLETED -> {
                        Button(onClick = onViewPhotos, modifier = Modifier.weight(1f), shape = RoundedCornerShape(50),
                            colors = ButtonDefaults.buttonColors(containerColor = GoldAmber)) {
                            Text("View Photos", color = DeepCharcoal, fontWeight = FontWeight.Bold)
                        }
                        OutlinedButton(onClick = {}, modifier = Modifier.weight(1f), shape = RoundedCornerShape(50)) {
                            Text("Review", color = WarmCream)
                        }
                    }
                    else -> {
                        OutlinedButton(onClick = {}, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(50)) {
                            Text("Rebook", color = WarmCream)
                        }
                    }
                }
            }
        }
    }
}
