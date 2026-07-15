package com.luminastudios.app.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.luminastudios.app.data.SampleData
import com.luminastudios.app.navigation.Screen
import com.luminastudios.app.ui.theme.*

@Composable
fun PhotographerProfileScreen(photographerId: Int, navController: NavController) {
    val photographer = SampleData.photographers.find { it.id == photographerId }
        ?: SampleData.photographers.first()

    val sampleImages = listOf(
        "https://images.unsplash.com/photo-1531746020798-e6953c6e8e04?w=300&h=300&fit=crop",
        "https://images.unsplash.com/photo-1509023464722-18d996393ca8?w=300&h=300&fit=crop",
        "https://images.unsplash.com/photo-1542038784456-1ea8e935640e?w=300&h=300&fit=crop",
        "https://images.unsplash.com/photo-1441974231531-c6227db76b6e?w=300&h=300&fit=crop",
        "https://images.unsplash.com/photo-1499951360447-b19be8fe80f5?w=300&h=300&fit=crop",
        "https://images.unsplash.com/photo-1518770660439-4636190af475?w=300&h=300&fit=crop"
    )

    Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).background(DeepCharcoal)) {
        // Hero
        Box(modifier = Modifier.fillMaxWidth().height(280.dp)) {
            AsyncImage(photographer.imageUrl, contentDescription = photographer.name,
                contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
            Box(modifier = Modifier.fillMaxSize().background(
                androidx.compose.ui.graphics.Brush.verticalGradient(
                    0.3f to Color.Transparent, 1f to DeepCharcoal)
            ))
            IconButton(onClick = { navController.popBackStack() },
                modifier = Modifier.align(Alignment.TopStart).statusBarsPadding().padding(8.dp)
                    .background(Color.Black.copy(alpha = 0.5f), CircleShape)
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = WarmCream)
            }

            Row(modifier = Modifier.align(Alignment.BottomStart).padding(16.dp), verticalAlignment = Alignment.Bottom) {
                AsyncImage(photographer.imageUrl, contentDescription = null, contentScale = ContentScale.Crop,
                    modifier = Modifier.size(64.dp).clip(CircleShape).border(3.dp, GoldAmber, CircleShape))
                Spacer(Modifier.width(12.dp))
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(photographer.name, style = MaterialTheme.typography.headlineMedium.copy(color = WarmCream))
                        if (photographer.verified) {
                            Text("✓", color = DeepCharcoal, modifier = Modifier.background(GoldAmber, CircleShape).padding(horizontal = 6.dp, vertical = 2.dp))
                        }
                    }
                    Text("${photographer.specialty} · ${photographer.county}", style = MaterialTheme.typography.bodyMedium.copy(color = WarmCream.copy(alpha = 0.7f)))
                }
            }
        }

        // Stats
        Row(modifier = Modifier.fillMaxWidth().padding(16.dp), horizontalArrangement = Arrangement.SpaceAround) {
            listOf("★ ${photographer.rating}" to "Rating", "${photographer.reviewCount}" to "Reviews", "${photographer.yearsExperience} yrs" to "Experience").forEach { (v, l) ->
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(v, style = MaterialTheme.typography.titleLarge.copy(color = GoldAmber))
                    Text(l, style = MaterialTheme.typography.bodyMedium.copy(color = MutedText))
                }
            }
        }

        // Portfolio preview
        Spacer(Modifier.height(8.dp))
        Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Portfolio", style = MaterialTheme.typography.titleLarge.copy(color = WarmCream))
            TextButton(onClick = { navController.navigate(Screen.Portfolio.createRoute(photographerId)) }) {
                Text("View all", color = GoldAmber)
            }
        }

        LazyVerticalGrid(columns = GridCells.Fixed(3),
            modifier = Modifier.fillMaxWidth().height(220.dp).padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            items(sampleImages) { url ->
                AsyncImage(url, contentDescription = null, contentScale = ContentScale.Crop,
                    modifier = Modifier.aspectRatio(1f).clip(RoundedCornerShape(8.dp)))
            }
        }

        // Book CTA
        Spacer(Modifier.height(24.dp))
        Button(
            onClick = { navController.navigate(Screen.BookingForm.createRoute(photographerId)) },
            modifier = Modifier.fillMaxWidth().height(56.dp).padding(horizontal = 16.dp),
            shape = RoundedCornerShape(50),
            colors = ButtonDefaults.buttonColors(containerColor = GoldAmber)
        ) {
            Text("Book a Session · KES ${"%,d".format(photographer.priceKes)}", color = DeepCharcoal, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold)
        }
        Spacer(Modifier.height(40.dp))
    }
}
