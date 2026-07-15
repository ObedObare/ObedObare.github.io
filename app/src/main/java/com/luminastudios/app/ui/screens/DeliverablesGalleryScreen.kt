package com.luminastudios.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.luminastudios.app.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DeliverablesGalleryScreen(bookingId: String, onBack: () -> Unit) {
    val photos = listOf(
        "https://images.unsplash.com/photo-1531746020798-e6953c6e8e04?w=600&h=700&fit=crop",
        "https://images.unsplash.com/photo-1509023464722-18d996393ca8?w=600&h=500&fit=crop",
        "https://images.unsplash.com/photo-1542038784456-1ea8e935640e?w=600&h=700&fit=crop",
        "https://images.unsplash.com/photo-1441974231531-c6227db76b6e?w=600&h=500&fit=crop",
        "https://images.unsplash.com/photo-1499951360447-b19be8fe80f5?w=600&h=700&fit=crop",
        "https://images.unsplash.com/photo-1518770660439-4636190af475?w=600&h=500&fit=crop",
        "https://images.unsplash.com/photo-1529156069898-49953e39b3ac?w=600&h=700&fit=crop",
        "https://images.unsplash.com/photo-1488590528505-98d2b5aba04b?w=600&h=500&fit=crop"
    )

    val selected = remember { mutableStateSetOf<Int>() }

    Column(modifier = Modifier.fillMaxSize().background(DeepCharcoal)) {
        TopAppBar(
            title = { Column {
                Text("My Photos", color = WarmCream)
                Text("Wedding · 14 Aug 2025 · Booking $bookingId", style = MaterialTheme.typography.bodyMedium, color = MutedText)
            }},
            navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = WarmCream) }},
            colors = TopAppBarDefaults.topAppBarColors(containerColor = DeepCharcoal)
        )

        // Progress
        Card(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp),
            colors = CardDefaults.cardColors(containerColor = CardSurface), shape = RoundedCornerShape(12.dp)) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Delivery Progress", style = MaterialTheme.typography.bodyLarge.copy(color = WarmCream))
                    Text("8 / 250 ready", style = MaterialTheme.typography.labelSmall.copy(color = GoldAmber))
                }
                Spacer(Modifier.height(8.dp))
                LinearProgressIndicator(progress = { 0.032f }, modifier = Modifier.fillMaxWidth().height(4.dp).clip(RoundedCornerShape(2.dp)),
                    color = GoldAmber, trackColor = BorderColor)
                Text("Final delivery by 20 Aug 2025 · Nairobi time",
                    style = MaterialTheme.typography.bodyMedium.copy(color = MutedText), modifier = Modifier.padding(top = 4.dp))
            }
        }

        if (selected.isNotEmpty()) {
            Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp)
                .background(CardSurface, RoundedCornerShape(12.dp)).padding(12.dp),
                horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text("${selected.size} selected", style = MaterialTheme.typography.bodyLarge.copy(color = GoldAmber))
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    TextButton(onClick = {}) { Text("⬇ Download", color = WarmCream) }
                    TextButton(onClick = { selected.clear() }) { Text("Clear", color = MutedText) }
                }
            }
        }

        LazyVerticalGrid(columns = GridCells.Fixed(2), modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(12.dp), horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)) {
            itemsIndexed(photos) { i, url ->
                Box(modifier = Modifier.fillMaxWidth().aspectRatio(if (i % 3 == 0) 0.75f else 1f).clip(RoundedCornerShape(12.dp))) {
                    AsyncImage(url, contentDescription = "KM_${"%04d".format(i + 1)}.jpg", contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize())
                    if (selected.contains(i)) {
                        Box(modifier = Modifier.fillMaxSize().background(GoldAmber.copy(alpha = 0.3f)))
                        Box(modifier = Modifier.align(Alignment.TopStart).padding(6.dp)
                            .size(22.dp).background(GoldAmber, RoundedCornerShape(50)),
                            contentAlignment = Alignment.Center) {
                            Text("✓", color = DeepCharcoal, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        }

        Button(onClick = {},
            modifier = Modifier.fillMaxWidth().height(56.dp).padding(horizontal = 16.dp, vertical = 4.dp),
            shape = RoundedCornerShape(50), colors = ButtonDefaults.buttonColors(containerColor = GoldAmber)) {
            Text("⬇  Download All (36.7 MB)", color = DeepCharcoal, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.height(12.dp))
    }
}

private fun <T> mutableStateSetOf(vararg elements: T) = mutableStateListOf(*elements).toHashSet().let {
    object : AbstractMutableSet<T>() {
        private val delegate = androidx.compose.runtime.mutableStateListOf(*elements)
        override fun add(element: T) = delegate.add(element)
        override fun iterator() = delegate.iterator()
        override val size get() = delegate.size
    }
}
