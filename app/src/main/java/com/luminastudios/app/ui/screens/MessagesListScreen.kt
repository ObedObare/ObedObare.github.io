package com.luminastudios.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.luminastudios.app.data.SampleData
import com.luminastudios.app.navigation.Screen
import com.luminastudios.app.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MessagesListScreen(navController: NavController) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { 
                    Text(
                        "MESSAGES", 
                        style = MaterialTheme.typography.titleMedium, 
                        color = WarmCream,
                        letterSpacing = 4.sp,
                        fontWeight = FontWeight.Black
                    ) 
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = DeepCharcoal)
            )
        },
        containerColor = DeepCharcoal
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // AI Assistant Section
            item {
                MessageSectionHeader("AI Concierge")
                UnifiedMessageCard(
                    title = "Lumina AI",
                    subtitle = "Ask me anything about photography...",
                    icon = "🤖",
                    isIcon = true,
                    status = "Always Active",
                    onClick = { navController.navigate(Screen.Chat.createRoute("AI", "AI")) }
                )
            }

            // Social Media Channels
            item {
                MessageSectionHeader("Social Channels")
            }
            item {
                Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    SocialMiniCard("Instagram", "📸", Color(0xFFE1306C)) { 
                        navController.navigate(Screen.Chat.createRoute("INSTA", "SOCIAL")) 
                    }
                    SocialMiniCard("WhatsApp", "💬", Color(0xFF25D366)) { 
                        navController.navigate(Screen.Chat.createRoute("WA", "SOCIAL")) 
                    }
                    SocialMiniCard("Facebook", "👥", Color(0xFF4267B2)) { 
                        navController.navigate(Screen.Chat.createRoute("FB", "SOCIAL")) 
                    }
                }
            }

            // Direct Messages
            item {
                MessageSectionHeader("Direct Messages")
            }
            items(SampleData.photographers) { p ->
                UnifiedMessageCard(
                    title = p.name,
                    subtitle = "Hey! Looking forward to our session in ${p.location}.",
                    icon = p.imageUrl,
                    isIcon = false,
                    status = "10:45 AM",
                    onClick = { navController.navigate(Screen.Chat.createRoute(p.id.toString(), "DIRECT")) }
                )
            }
            
            item { Spacer(Modifier.height(80.dp)) }
        }
    }
}

@Composable
fun MessageSectionHeader(title: String) {
    Text(
        text = title.uppercase(),
        style = MaterialTheme.typography.labelMedium,
        color = GoldAmber,
        letterSpacing = 2.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(vertical = 8.dp)
    )
}

@Composable
fun UnifiedMessageCard(
    title: String,
    subtitle: String,
    icon: String,
    isIcon: Boolean,
    status: String,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        color = CardSurface,
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, BorderColor.copy(alpha = 0.5f))
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (isIcon) {
                Surface(
                    color = GoldAmber.copy(alpha = 0.1f),
                    shape = CircleShape,
                    modifier = Modifier.size(56.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(icon, fontSize = 28.sp)
                    }
                }
            } else {
                AsyncImage(
                    model = icon,
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(56.dp)
                        .clip(CircleShape)
                )
            }
            
            Spacer(Modifier.width(16.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                    Text(title, style = MaterialTheme.typography.titleMedium, color = WarmCream, fontWeight = FontWeight.Bold)
                    Text(status, style = MaterialTheme.typography.labelSmall, color = MutedText)
                }
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MutedText,
                    maxLines = 1,
                    overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
fun SocialMiniCard(name: String, icon: String, color: Color, onClick: () -> Unit) {
    Surface(
        modifier = Modifier
            .width(110.dp)
            .clickable(onClick = onClick),
        color = CardSurface,
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, color.copy(alpha = 0.3f))
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Surface(color = color.copy(alpha = 0.1f), shape = CircleShape, modifier = Modifier.size(40.dp)) {
                Box(contentAlignment = Alignment.Center) {
                    Text(icon, fontSize = 20.sp)
                }
            }
            Spacer(Modifier.height(8.dp))
            Text(name, style = MaterialTheme.typography.labelMedium, color = WarmCream)
        }
    }
}
