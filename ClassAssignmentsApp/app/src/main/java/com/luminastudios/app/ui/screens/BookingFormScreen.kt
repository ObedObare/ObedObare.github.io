package com.luminastudios.app.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.luminastudios.app.data.SampleData
import com.luminastudios.app.data.SessionType
import com.luminastudios.app.navigation.Screen
import com.luminastudios.app.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookingFormScreen(photographerId: Int, navController: NavController) {
    var step by remember { mutableStateOf(1) }
    var sessionType by remember { mutableStateOf(SessionType.WEDDING) }
    var location by remember { mutableStateOf("Karen") }
    var hours by remember { mutableIntStateOf(4) }

    val subtotal = sessionType.basePriceKes.toLong() * hours / 4
    val platformFee = (subtotal * 0.05).toLong()
    val total = subtotal + platformFee

    Column(modifier = Modifier.fillMaxSize().background(DeepCharcoal)) {
        TopAppBar(
            title = { Column {
                Text("Book a Session", color = WarmCream)
                Text("Kioni Mwangi · Step $step of 2", style = MaterialTheme.typography.bodyMedium, color = MutedText)
            }},
            navigationIcon = { IconButton(onClick = { if (step == 1) navController.popBackStack() else step = 1 }) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = WarmCream)
            }},
            colors = TopAppBarDefaults.topAppBarColors(containerColor = DeepCharcoal)
        )

        // Progress
        Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            repeat(2) { i ->
                Box(modifier = Modifier.weight(1f).height(4.dp)
                    .background(if (i < step) GoldAmber else BorderColor, RoundedCornerShape(2.dp)))
            }
        }

        Column(modifier = Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(16.dp)) {
            if (step == 1) {
                Text("Session Type", style = MaterialTheme.typography.titleLarge.copy(color = WarmCream))
                Spacer(Modifier.height(12.dp))
                SessionType.entries.chunked(2).forEach { row ->
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        row.forEach { type ->
                            Card(
                                onClick = { sessionType = type },
                                modifier = Modifier.weight(1f),
                                colors = CardDefaults.cardColors(containerColor = if (sessionType == type) CardSurface else MutedSurface),
                                border = if (sessionType == type) BorderStroke(1.dp, GoldAmber) else null,
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Text(type.displayName, color = WarmCream, fontWeight = FontWeight.Medium, style = MaterialTheme.typography.bodyLarge)
                                    Text("KES ${"%,d".format(type.basePriceKes)}", color = GoldAmber, style = MaterialTheme.typography.bodyMedium)
                                }
                            }
                        }
                    }
                    Spacer(Modifier.height(8.dp))
                }

                Spacer(Modifier.height(16.dp))
                Text("Location", style = MaterialTheme.typography.titleLarge.copy(color = WarmCream))
                Spacer(Modifier.height(8.dp))
                SampleData.kenyanLocations.chunked(3).forEach { row ->
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        row.forEach { loc ->
                            FilterChip(selected = location == loc, onClick = { location = loc }, label = { Text(loc) },
                                colors = FilterChipDefaults.filterChipColors(selectedContainerColor = GoldAmber, selectedLabelColor = DeepCharcoal))
                        }
                    }
                    Spacer(Modifier.height(4.dp))
                }

                Spacer(Modifier.height(16.dp))
                Text("Duration: $hours hours", style = MaterialTheme.typography.titleLarge.copy(color = WarmCream))
                Slider(value = hours.toFloat(), onValueChange = { hours = it.toInt().let { v -> if (v % 2 == 0) v else v + 1 } },
                    valueRange = 2f..12f, steps = 4,
                    colors = SliderDefaults.colors(thumbColor = GoldAmber, activeTrackColor = GoldAmber))

            } else {
                // Payment step
                Card(colors = CardDefaults.cardColors(containerColor = CardSurface), shape = RoundedCornerShape(16.dp)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Booking Summary", style = MaterialTheme.typography.titleLarge.copy(color = WarmCream))
                        Spacer(Modifier.height(12.dp))
                        listOf(
                            "Session" to sessionType.displayName,
                            "Location" to "$location, Kenya",
                            "Duration" to "$hours hours",
                            "Subtotal" to "KES ${"%,d".format(subtotal)}",
                            "Platform fee (5%)" to "KES ${"%,d".format(platformFee)}"
                        ).forEach { (k, v) ->
                            Row(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text(k, color = MutedText, style = MaterialTheme.typography.bodyMedium)
                                Text(v, color = WarmCream, style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                        HorizontalDivider(color = BorderColor)
                        Row(modifier = Modifier.fillMaxWidth().padding(top = 8.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Total", color = WarmCream, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge)
                            Text("KES ${"%,d".format(total)}", color = GoldAmber, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge)
                        }
                    }
                }
                Spacer(Modifier.height(16.dp))
                Text("Pay With", style = MaterialTheme.typography.titleLarge.copy(color = WarmCream))
                Spacer(Modifier.height(8.dp))
                listOf("M-Pesa · +254 7XX XXX XXX" to true, "Visa / Mastercard •••• 4892" to false, "Bank Transfer (Equity, KCB)" to false).forEach { (label, selected) ->
                    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        colors = CardDefaults.cardColors(containerColor = if (selected) CardSurface else MutedSurface),
                        border = if (selected) BorderStroke(1.dp, if (label.contains("M-Pesa")) MPesaGreen else GoldAmber) else null,
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(label, color = WarmCream, modifier = Modifier.padding(14.dp), style = MaterialTheme.typography.bodyLarge)
                    }
                }
            }
        }

        Button(
            onClick = { if (step == 1) step = 2 else navController.navigate(Screen.MyBookings.route) },
            modifier = Modifier.fillMaxWidth().height(56.dp).padding(horizontal = 16.dp, vertical = 4.dp),
            shape = RoundedCornerShape(50),
            colors = ButtonDefaults.buttonColors(containerColor = GoldAmber)
        ) {
            Text(if (step == 1) "Continue to Payment" else "Confirm & Pay KES ${"%,d".format(total)}", color = DeepCharcoal, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.height(12.dp))
    }
}
