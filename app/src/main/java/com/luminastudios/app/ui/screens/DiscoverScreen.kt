package com.luminastudios.app.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.luminastudios.app.data.Photographer
import com.luminastudios.app.data.SampleData
import com.luminastudios.app.navigation.Screen
import com.luminastudios.app.ui.theme.*

@Composable
fun DiscoverScreen(navController: NavController) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedFilter by remember { mutableStateOf("All") }
    val filters = listOf("All", "Top Rated", "Available Now", "Nairobi", "Coastal")

    val listState = rememberLazyListState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepCharcoal)
            .statusBarsPadding()
    ) {
        // Advanced Header
        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Discover Pros",
                    style = MaterialTheme.typography.headlineLarge.copy(
                        color = WarmCream,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = (-0.5).sp
                    )
                )
                IconButton(
                    onClick = { /* Map Toggle */ },
                    modifier = Modifier.background(CardSurface, CircleShape)
                ) {
                    Text("🗺", fontSize = 20.sp)
                }
            }
            
            Spacer(Modifier.height(16.dp))
            
            // Search Bar
            Surface(
                color = CardSurface,
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, BorderColor),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("🔍", fontSize = 18.sp)
                    Spacer(Modifier.width(12.dp))
                    Box(modifier = Modifier.weight(1f)) {
                        if (searchQuery.isEmpty()) {
                            Text("Try \"Wedding in Nairobi\"...", color = MutedText)
                        }
                        BasicTextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            textStyle = MaterialTheme.typography.bodyLarge.copy(color = WarmCream),
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }

        // Horizontal Filters
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(filters) { filter ->
                FilterChip(
                    selected = selectedFilter == filter,
                    onClick = { selectedFilter = filter },
                    label = { Text(filter) },
                    shape = RoundedCornerShape(12.dp),
                    colors = FilterChipDefaults.filterChipColors(
                        containerColor = CardSurface,
                        labelColor = MutedText,
                        selectedContainerColor = GoldAmber,
                        selectedLabelColor = DeepCharcoal
                    ),
                    border = FilterChipDefaults.filterChipBorder(
                        borderColor = BorderColor,
                        selectedBorderColor = Color.Transparent,
                        enabled = true,
                        selected = selectedFilter == filter
                    )
                )
            }
        }

        // Main Feed
        LazyColumn(
            state = listState,
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            items(SampleData.photographers) { photographer ->
                AdvancedPhotographerCard(photographer) {
                    navController.navigate(Screen.PhotographerProfile.createRoute(photographer.id))
                }
            }
        }
    }
}

@Composable
fun AdvancedPhotographerCard(p: Photographer, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = CardSurface),
        border = BorderStroke(1.dp, BorderColor)
    ) {
        Column {
            // Hero Image with Glassmorphic Tag
            Box(modifier = Modifier.height(220.dp)) {
                AsyncImage(
                    model = p.imageUrl,
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                
                // Top Overlays
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Surface(
                        color = DeepCharcoal.copy(alpha = 0.6f),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.clip(RoundedCornerShape(10.dp))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("★", color = GoldAmber, fontSize = 12.sp)
                            Spacer(Modifier.width(4.dp))
                            Text(p.rating.toString(), color = WarmCream, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        }
                    }
                    
                    if (p.verified) {
                        Surface(
                            color = GoldAmber,
                            shape = CircleShape,
                            modifier = Modifier.size(24.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text("✓", color = DeepCharcoal, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                            }
                        }
                    }
                }
                
                // Mini Portfolio Preview Overlap
                Row(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    p.portfolioPreview.take(3).forEach { url ->
                        AsyncImage(
                            model = url,
                            contentDescription = null,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .border(1.5.dp, WarmCream.copy(alpha = 0.5f), RoundedCornerShape(8.dp))
                        )
                    }
                }
            }

            // Details Section
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            p.name,
                            style = MaterialTheme.typography.headlineSmall.copy(
                                color = WarmCream,
                                fontWeight = FontWeight.Bold
                            )
                        )
                        Text(
                            p.specialty,
                            style = MaterialTheme.typography.bodyMedium.copy(color = GoldAmber)
                        )
                    }
                    Text(
                        "KES ${"%,d".format(p.priceKes)}",
                        style = MaterialTheme.typography.titleLarge.copy(
                            color = WarmCream,
                            fontWeight = FontWeight.ExtraBold
                        )
                    )
                }

                Spacer(Modifier.height(8.dp))
                
                Text(
                    p.bio,
                    style = MaterialTheme.typography.bodySmall.copy(color = MutedText),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(Modifier.height(12.dp))
                
                // Gear & Stats
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    InfoTag("📸 ${p.equipment.firstOrNull() ?: "Pro Gear"}")
                    InfoTag("⌛ ${p.yearsExperience}yr Exp")
                }

                Spacer(Modifier.height(16.dp))
                
                Button(
                    onClick = onClick,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = WarmCream),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Explore Full Portfolio", color = DeepCharcoal, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun InfoTag(text: String) {
    Surface(
        color = MutedSurface,
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(1.dp, BorderColor)
    ) {
        Text(
            text,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            style = MaterialTheme.typography.labelSmall.copy(color = MutedText)
        )
    }
}
