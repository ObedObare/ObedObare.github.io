package com.luminastudios.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.luminastudios.app.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PortfolioGridScreen(photographerId: Int, onBack: () -> Unit) {
    val tags = listOf("All", "Wedding", "Portrait", "Nature", "Event")
    var selectedTag by remember { mutableStateOf("All") }

    val images = listOf(
        "https://images.unsplash.com/photo-1531746020798-e6953c6e8e04?w=600&h=800&fit=crop",
        "https://images.unsplash.com/photo-1509023464722-18d996393ca8?w=600&h=400&fit=crop",
        "https://images.unsplash.com/photo-1542038784456-1ea8e935640e?w=600&h=700&fit=crop",
        "https://images.unsplash.com/photo-1441974231531-c6227db76b6e?w=600&h=800&fit=crop",
        "https://images.unsplash.com/photo-1499951360447-b19be8fe80f5?w=600&h=400&fit=crop",
        "https://images.unsplash.com/photo-1518770660439-4636190af475?w=600&h=700&fit=crop",
        "https://images.unsplash.com/photo-1529156069898-49953e39b3ac?w=600&h=800&fit=crop",
        "https://images.unsplash.com/photo-1488590528505-98d2b5aba04b?w=600&h=400&fit=crop",
        "https://images.unsplash.com/photo-1504711434969-e33886168f5c?w=600&h=700&fit=crop"
    )

    Column(modifier = Modifier.fillMaxSize().background(DeepCharcoal)) {
        TopAppBar(
            title = { Column {
                Text("Portfolio", color = WarmCream)
                Text("Kioni Mwangi · 340 photos", style = MaterialTheme.typography.bodyMedium, color = MutedText)
            }},
            navigationIcon = { IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = WarmCream)
            }},
            colors = TopAppBarDefaults.topAppBarColors(containerColor = DeepCharcoal)
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(images) { url ->
                AsyncImage(url, contentDescription = "Portfolio photo",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxWidth().aspectRatio(if (images.indexOf(url) % 3 == 0) 0.75f else 1f)
                        .clip(RoundedCornerShape(12.dp))
                )
            }
        }
    }
}
