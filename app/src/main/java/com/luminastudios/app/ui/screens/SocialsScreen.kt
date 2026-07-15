package com.luminastudios.app.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.luminastudios.app.ui.theme.*

@Composable
fun SocialsScreen(navController: NavController) {
    val context = LocalContext.current
    val scrollState = rememberScrollState()

    Box(modifier = Modifier.fillMaxSize().background(DeepCharcoal)) {
        // Background Glow
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.radialGradient(
                        colors = listOf(GoldAmber.copy(alpha = 0.05f), Color.Transparent),
                        center = androidx.compose.ui.geometry.Offset(200f, 200f),
                        radius = 800f
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .statusBarsPadding()
        ) {
            SocialsHeader()

            // Main Social Platforms
            SocialSectionHeader("Connect with Us")
            SocialPlatformsGrid(onPlatformClick = { url ->
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
                context.startActivity(intent)
            })

            // Community Spotlight
            SocialSectionHeader("Community Spotlight")
            CommunitySpotlight()

            // Support & Feedback
            SocialSectionHeader("Direct Support")
            SupportActions(onActionClick = { uri ->
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(uri))
                context.startActivity(intent)
            })

            Spacer(Modifier.height(100.dp))
        }
    }
}

@Composable
fun SocialsHeader() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp)
    ) {
        Text(
            "COMMUNITY",
            style = MaterialTheme.typography.labelMedium,
            color = GoldAmber,
            letterSpacing = 2.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            "Join the Lumina Hub",
            style = MaterialTheme.typography.headlineLarge,
            color = WarmCream,
            fontWeight = FontWeight.Bold
        )
        Text(
            "Stay inspired, learn from the pros, and share your journey with Kenya's largest photography community.",
            style = MaterialTheme.typography.bodyMedium,
            color = MutedText,
            modifier = Modifier.padding(top = 8.dp)
        )
    }
}

@Composable
fun SocialPlatformsGrid(onPlatformClick: (String) -> Unit) {
    val platforms = listOf(
        SocialPlatform(
            "Instagram", 
            "Daily Portfolios", 
            "12k+ Followers", 
            "https://instagram.com/luminastudios", 
            Color(0xFFE1306C), 
            "📸"
        ),
        SocialPlatform(
            "Facebook", 
            "Join Discussions", 
            "Community Group", 
            "https://facebook.com/luminastudios", 
            Color(0xFF4267B2), 
            "👥"
        ),
        SocialPlatform(
            "YouTube", 
            "Masterclasses", 
            "Free Tutorials", 
            "https://youtube.com/@luminastudios", 
            Color(0xFFFF0000), 
            "🎬"
        ),
        SocialPlatform(
            "X (Twitter)", 
            "Industry News", 
            "Latest Updates", 
            "https://twitter.com/luminastudios", 
            Color(0xFF1DA1F2), 
            "🐦"
        )
    )

    Column(
        modifier = Modifier.padding(horizontal = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        platforms.chunked(2).forEach { rowItems ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                rowItems.forEach { platform ->
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .height(140.dp)
                            .clickable { onPlatformClick(platform.url) },
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = CardSurface),
                        border = BorderStroke(1.dp, BorderColor.copy(alpha = 0.5f))
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(16.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(platform.icon, fontSize = 24.sp)
                                Box(
                                    modifier = Modifier
                                        .size(8.dp)
                                        .clip(CircleShape)
                                        .background(platform.brandColor)
                                )
                            }
                            Column {
                                Text(
                                    platform.name,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = WarmCream,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    platform.stat,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = platform.brandColor
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CommunitySpotlight() {
    val spotlights = listOf(
        "https://images.unsplash.com/photo-1542038784456-1ea8e935640e?w=400&h=400&fit=crop",
        "https://images.unsplash.com/photo-1499951360447-b19be8fe80f5?w=400&h=400&fit=crop",
        "https://images.unsplash.com/photo-1531746020798-e6953c6e8e04?w=400&h=400&fit=crop",
        "https://images.unsplash.com/photo-1519741497674-611481863552?w=400&h=400&fit=crop"
    )

    LazyRow(
        contentPadding = PaddingValues(horizontal = 24.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(spotlights) { imageUrl ->
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .border(1.dp, BorderColor, RoundedCornerShape(20.dp))
            ) {
                AsyncImage(
                    model = imageUrl,
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                listOf(Color.Transparent, Color.Black.copy(alpha = 0.5f))
                            )
                        )
                )
                Icon(
                    Icons.Default.PlayArrow,
                    contentDescription = null,
                    tint = WarmCream.copy(alpha = 0.8f),
                    modifier = Modifier.align(Alignment.Center).size(32.dp)
                )
            }
        }
    }
}

@Composable
fun SupportActions(onActionClick: (String) -> Unit) {
    Column(
        modifier = Modifier.padding(horizontal = 24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        SupportCard(
            title = "Chat on WhatsApp",
            subtitle = "Immediate help from our team",
            icon = Icons.Default.Call,
            color = Color(0xFF25D366),
            onClick = { onActionClick("https://wa.me/254700000000") }
        )
        SupportCard(
            title = "Email Official Support",
            subtitle = "For inquiries and partnerships",
            icon = Icons.Default.Email,
            color = GoldAmber,
            onClick = { onActionClick("mailto:hello@luminastudios.co.ke") }
        )
    }
}

@Composable
fun SupportCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    color: Color,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(20.dp),
        color = CardSurface,
        border = BorderStroke(1.dp, BorderColor.copy(alpha = 0.5f))
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                modifier = Modifier.size(44.dp),
                shape = CircleShape,
                color = color.copy(alpha = 0.1f)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(20.dp))
                }
            }
            Spacer(Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleMedium, color = WarmCream)
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MutedText)
            }
            Icon(Icons.Default.KeyboardArrowRight, contentDescription = null, tint = MutedText)
        }
    }
}

@Composable
private fun SocialSectionHeader(title: String) {
    Text(
        title,
        style = MaterialTheme.typography.titleLarge,
        color = WarmCream,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(horizontal = 24.dp, vertical = 16.dp)
    )
}

data class SocialPlatform(
    val name: String,
    val desc: String,
    val stat: String,
    val url: String,
    val brandColor: Color,
    val icon: String
)
