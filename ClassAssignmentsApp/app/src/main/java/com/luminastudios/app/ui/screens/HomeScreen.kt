package com.luminastudios.app.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.luminastudios.app.data.SampleData
import com.luminastudios.app.data.local.UserPreferences
import com.luminastudios.app.navigation.Screen
import com.luminastudios.app.ui.theme.*

@Composable
fun HomeScreen(navController: NavController) {
    val context = LocalContext.current
    val userPrefs = remember { UserPreferences(context) }
    val userName by remember { mutableStateOf(userPrefs.getUserName()) }

    val categories = listOf("All", "Wedding", "Portrait", "Event", "Commercial", "Nature")
    var selectedCategory by remember { mutableStateOf("All") }

    Column(modifier = Modifier.fillMaxSize().background(DeepCharcoal)) {
        // Header
        Row(
            modifier = Modifier.fillMaxWidth().statusBarsPadding().padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text("Good morning", style = MaterialTheme.typography.bodyMedium.copy(color = MutedText))
                Text("$userName 👋", style = MaterialTheme.typography.headlineMedium.copy(color = WarmCream))
                Text("📍 Nairobi, Kenya", style = MaterialTheme.typography.bodyMedium.copy(color = MutedText))
            }
            Box(
                modifier = Modifier.size(44.dp).clip(CircleShape)
                    .border(2.dp, GoldAmber, CircleShape)
            ) {
                AsyncImage("https://images.unsplash.com/photo-1531746020798-e6953c6e8e04?w=80&h=80&fit=crop",
                    contentDescription = "Profile", contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
            }
        }

        LazyColumn(modifier = Modifier.weight(1f), contentPadding = PaddingValues(bottom = 16.dp)) {
            // Search
            item {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)
                        .background(MutedSurface, RoundedCornerShape(16.dp))
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("🔍 ", style = MaterialTheme.typography.bodyLarge.copy(color = MutedText))
                    Text("Search photographers, styles…", style = MaterialTheme.typography.bodyLarge.copy(color = MutedText))
                }
            }

            // Featured Banner
            item {
                Box(
                    modifier = Modifier.fillMaxWidth().padding(16.dp).height(140.dp)
                        .clip(RoundedCornerShape(20.dp))
                ) {
                    AsyncImage(
                        "https://images.unsplash.com/photo-1509023464722-18d996393ca8?w=700&h=300&fit=crop",
                        contentDescription = "Masai Mara", contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Column(
                        modifier = Modifier.align(Alignment.BottomStart).padding(16.dp)
                    ) {
                        Text("FEATURED", style = MaterialTheme.typography.labelSmall.copy(color = GoldAmber))
                        Text("Masai Mara Safari Sessions", style = MaterialTheme.typography.headlineMedium.copy(color = WarmCream))
                        Text("From KES 55,000 · 3 spots left", style = MaterialTheme.typography.bodyMedium.copy(color = WarmCream))
                    }
                }
            }

            // Categories
            item {
                LazyRow(contentPadding = PaddingValues(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(
                            selected = false,
                            onClick = { navController.navigate(Screen.StudentAdmin.route) },
                            label = { Text("🎓 Students") }
                        )
                    }
                    item {
                        FilterChip(
                            selected = false,
                            onClick = { navController.navigate(Screen.Hardware.route) },
                            label = { Text("📸 Hardware") }
                        )
                    }
                    item {
                        FilterChip(
                            selected = false,
                            onClick = { navController.navigate(Screen.Gestures.route) },
                            label = { Text("🖐 Gestures") }
                        )
                    }
                    item {
                        FilterChip(
                            selected = false,
                            onClick = { navController.navigate(Screen.Advanced.route) },
                            label = { Text("🚀 Advanced") }
                        )
                    }
                    items(categories) { cat ->
                        FilterChip(
                            selected = selectedCategory == cat,
                            onClick = { selectedCategory = cat },
                            label = { Text(cat) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = GoldAmber,
                                selectedLabelColor = DeepCharcoal
                            )
                        )
                    }
                }
                Spacer(Modifier.height(12.dp))
            }

            item {
                Text("Top Photographers", style = MaterialTheme.typography.titleLarge.copy(color = WarmCream),
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp))
            }

            items(SampleData.photographers) { p ->
                Card(
                    onClick = { navController.navigate(Screen.PhotographerProfile.createRoute(p.id)) },
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp),
                    colors = CardDefaults.cardColors(containerColor = CardSurface),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                        AsyncImage(p.imageUrl, contentDescription = p.name, contentScale = ContentScale.Crop,
                            modifier = Modifier.size(72.dp).clip(RoundedCornerShape(12.dp)))
                        Spacer(Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(p.name, style = MaterialTheme.typography.titleLarge.copy(color = WarmCream))
                            Text(p.specialty, style = MaterialTheme.typography.bodyMedium.copy(color = MutedText))
                            Text("📍 ${p.location}", style = MaterialTheme.typography.bodyMedium.copy(color = MutedText))
                            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                Text("★ ${p.rating} (${p.reviewCount})", style = MaterialTheme.typography.bodyMedium.copy(color = GoldAmber))
                                Text("KES ${"%,d".format(p.priceKes)}", style = MaterialTheme.typography.bodyMedium.copy(color = GoldAmber, fontWeight = FontWeight.Bold))
                            }
                        }
                    }
                }
            }
        }

        // Bottom nav
        NavigationBar(containerColor = CardSurface) {
            listOf("🏠 Home" to true, "🔍 Discover" to false, "📅 Bookings" to false, "💬 Messages" to false).forEach { (label, active) ->
                NavigationBarItem(
                    selected = active, onClick = {
                        if (label.contains("Bookings")) navController.navigate(Screen.MyBookings.route)
                    },
                    icon = { Text(label.split(" ")[0]) },
                    label = { Text(label.split(" ")[1]) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = GoldAmber, selectedTextColor = GoldAmber,
                        unselectedIconColor = MutedText, unselectedTextColor = MutedText,
                        indicatorColor = MutedSurface
                    )
                )
            }
        }
    }
}
