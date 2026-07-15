package com.luminastudios.app.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.luminastudios.app.data.BookingStatus
import com.luminastudios.app.data.SampleData
import com.luminastudios.app.ui.theme.*
import com.luminastudios.app.utils.ReceiptGenerator
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookingDetailsScreen(bookingId: String, navController: NavController) {
    val context = LocalContext.current
    val booking = remember {
        SampleData.bookings.find { it.id == bookingId } ?: SampleData.bookings.first()
    }
    
    val photographer = remember {
        SampleData.photographers.find { it.id == booking.photographerId } ?: SampleData.photographers.first()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Booking Details", color = WarmCream) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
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
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(24.dp)
        ) {
            // Status Header
            StatusHeader(booking.status, booking.id)
            
            Spacer(Modifier.height(32.dp))

            // Booking Timeline
            Text("Booking Timeline", color = WarmCream, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(16.dp))
            BookingTimeline(booking.status)
            
            Spacer(Modifier.height(32.dp))

            // Session Summary
            Surface(
                color = CardSurface,
                shape = RoundedCornerShape(24.dp),
                border = BorderStroke(1.dp, BorderColor)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text("Session Summary", color = GoldAmber, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(16.dp))
                    
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        AsyncImage(
                            model = photographer.imageUrl,
                            contentDescription = null,
                            modifier = Modifier.size(60.dp).clip(CircleShape),
                            contentScale = ContentScale.Crop
                        )
                        Spacer(Modifier.width(16.dp))
                        Column {
                            Text(photographer.name, color = WarmCream, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                            Text(booking.sessionType, color = MutedText, style = MaterialTheme.typography.bodySmall)
                        }
                    }
                    
                    Spacer(Modifier.height(20.dp))
                    HorizontalDivider(color = BorderColor.copy(alpha = 0.5f))
                    Spacer(Modifier.height(20.dp))
                    
                    DetailRow(Icons.Default.DateRange, "Date & Time", "${booking.dateIso} at 10:00 AM")
                    DetailRow(Icons.Default.LocationOn, "Location", "${booking.locationName}, ${booking.county}")
                    DetailRow(Icons.Default.ThumbUp, "Duration", "${booking.durationHours} Hours Session")
                    DetailRow(Icons.Default.Send, "Payment Method", booking.paymentMethod.name.replace("_", " "))
                    DetailRow(Icons.Default.Info, "Transaction ID", booking.transactionId)
                }
            }

            Spacer(Modifier.height(24.dp))

            // Pricing Breakdown
            Surface(
                color = CardSurface,
                shape = RoundedCornerShape(24.dp),
                border = BorderStroke(1.dp, BorderColor)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text("Payment Details", color = GoldAmber, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(16.dp))
                    
                    val subtotal = booking.amountKes / 1.05
                    val fee = booking.amountKes - subtotal
                    
                    SummaryRow("Session Fee", "KES ${"%,d".format(subtotal.toInt())}")
                    SummaryRow("Platform Fee (5%)", "KES ${"%,d".format(fee.toInt())}")
                    
                    Spacer(Modifier.height(12.dp))
                    HorizontalDivider(color = BorderColor.copy(alpha = 0.5f))
                    Spacer(Modifier.height(12.dp))
                    
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Total Amount Paid", color = WarmCream, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                        Text("KES ${"%,d".format(booking.amountKes)}", color = GoldAmber, fontWeight = FontWeight.ExtraBold, style = MaterialTheme.typography.titleLarge)
                    }
                }
            }

            Spacer(Modifier.height(32.dp))

            Button(
                onClick = { ReceiptGenerator.generateReceipt(context, booking) },
                modifier = Modifier.fillMaxWidth().height(60.dp),
                shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(containerColor = GoldAmber)
            ) {
                Icon(Icons.Default.KeyboardArrowDown, null, tint = DeepCharcoal)
                Spacer(Modifier.width(12.dp))
                Text("Download Full Receipt", color = DeepCharcoal, fontWeight = FontWeight.ExtraBold)
            }
            
            Spacer(Modifier.height(16.dp))
            
            OutlinedButton(
                onClick = { /* Navigation to Support or Chat */ },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(1.dp, BorderColor)
            ) {
                Text("Contact Support", color = WarmCream, fontWeight = FontWeight.Bold)
            }
            
            Spacer(Modifier.height(40.dp))
        }
    }
}

@Composable
fun BookingTimeline(status: BookingStatus) {
    val steps = listOf(
        "Booked" to BookingStatus.PENDING,
        "Paid" to BookingStatus.UPCOMING,
        "Confirmed" to BookingStatus.UPCOMING,
        "Completed" to BookingStatus.COMPLETED
    )

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top
    ) {
        steps.forEachIndexed { index, (label, stepStatus) ->
            val isActive = when(status) {
                BookingStatus.PENDING -> index <= 0
                BookingStatus.UPCOMING -> index <= 2
                BookingStatus.COMPLETED -> index <= 3
                BookingStatus.CANCELLED -> false
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.weight(1f)) {
                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .clip(CircleShape)
                        .background(if (isActive) GoldAmber else MutedSurface)
                        .border(1.dp, if (isActive) GoldAmber else BorderColor, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    if (isActive) {
                        Icon(Icons.Default.Check, null, tint = DeepCharcoal, modifier = Modifier.size(14.dp))
                    }
                }
                Spacer(Modifier.height(8.dp))
                Text(
                    label,
                    color = if (isActive) WarmCream else MutedText,
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = if (isActive) FontWeight.Bold else FontWeight.Normal
                )
            }
            
            if (index < steps.size - 1) {
                Box(
                    modifier = Modifier
                        .height(2.dp)
                        .weight(0.5f)
                        .padding(top = 11.dp)
                        .background(if (isActive && index < 2) GoldAmber else MutedSurface)
                )
            }
        }
    }
}

@Composable
fun StatusHeader(status: BookingStatus, id: String) {
    val (color, label) = when(status) {
        BookingStatus.UPCOMING -> GreenAccent to "Confirmed"
        BookingStatus.COMPLETED -> GoldAmber to "Completed"
        BookingStatus.CANCELLED -> RedAccent to "Cancelled"
        BookingStatus.PENDING -> Color.Gray to "Pending"
    }
    
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
        Surface(
            color = color.copy(alpha = 0.1f),
            shape = RoundedCornerShape(50),
            border = BorderStroke(1.dp, color.copy(alpha = 0.5f))
        ) {
            Text(
                label.uppercase(),
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp),
                color = color,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp
            )
        }
        Spacer(Modifier.height(8.dp))
        Text(id, color = MutedText, style = MaterialTheme.typography.labelMedium)
    }
}

@Composable
fun DetailRow(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, null, tint = GoldAmber, modifier = Modifier.size(18.dp))
        Spacer(Modifier.width(12.dp))
        Column {
            Text(label, color = MutedText, style = MaterialTheme.typography.labelSmall)
            Text(value, color = WarmCream, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
        }
    }
}
