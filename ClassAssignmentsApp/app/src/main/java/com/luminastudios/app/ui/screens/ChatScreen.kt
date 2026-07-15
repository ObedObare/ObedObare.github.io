package com.luminastudios.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.luminastudios.app.ui.theme.*

data class Message(val text: String, val isMe: Boolean, val time: String)

@Composable
fun ChatScreen(bookingId: String, onBack: () -> Unit) {
    var input by remember { mutableStateOf("") }
    val messages = remember {
        mutableStateListOf(
            Message("Habari! Thanks for booking your wedding session 📸", false, "9:02 AM"),
            Message("Hi Kioni! Excited to work with you. We're planning Karen Blixen Museum.", true, "9:14 AM"),
            Message("Wonderful choice! Golden hour around 5 PM is breathtaking there.", false, "9:17 AM"),
            Message("Yes! Should we schedule a pre-shoot visit next Saturday?", true, "9:20 AM"),
            Message("Saturday 10 AM works perfectly! I'll bring my light meter 🌟", false, "9:22 AM")
        )
    }

    Column(modifier = Modifier.fillMaxSize().background(DeepCharcoal)) {
        // Header
        Row(modifier = Modifier.fillMaxWidth().statusBarsPadding().padding(8.dp),
            verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = WarmCream) }
            AsyncImage("https://images.unsplash.com/photo-1531746020798-e6953c6e8e04?w=80&h=80&fit=crop",
                contentDescription = "Kioni", contentScale = ContentScale.Crop,
                modifier = Modifier.size(40.dp).clip(CircleShape).border(2.dp, GoldAmber, CircleShape))
            Spacer(Modifier.width(10.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text("Kioni Mwangi", style = MaterialTheme.typography.titleLarge.copy(color = WarmCream))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(modifier = Modifier.size(6.dp).background(GreenAccent, CircleShape))
                    Spacer(Modifier.width(4.dp))
                    Text("Online · Booking $bookingId", style = MaterialTheme.typography.bodyMedium.copy(color = GreenAccent))
                }
            }
        }

        HorizontalDivider(color = BorderColor)

        LazyColumn(modifier = Modifier.weight(1f), contentPadding = PaddingValues(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(messages) { msg ->
                Row(horizontalArrangement = if (msg.isMe) Arrangement.End else Arrangement.Start,
                    modifier = Modifier.fillMaxWidth()) {
                    Box(modifier = Modifier.widthIn(max = 280.dp).background(
                        if (msg.isMe) GoldAmber else CardSurface,
                        RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp,
                            bottomStart = if (msg.isMe) 16.dp else 4.dp,
                            bottomEnd = if (msg.isMe) 4.dp else 16.dp)
                    ).padding(12.dp)) {
                        Text(msg.text, color = if (msg.isMe) DeepCharcoal else WarmCream,
                            style = MaterialTheme.typography.bodyLarge)
                    }
                }
            }
        }

        // Input
        Row(modifier = Modifier.fillMaxWidth().background(CardSurface).padding(8.dp),
            verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(
                value = input, onValueChange = { input = it },
                placeholder = { Text("Type a message…", color = MutedText) },
                modifier = Modifier.weight(1f), shape = RoundedCornerShape(24.dp),
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = GoldAmber, unfocusedBorderColor = BorderColor,
                    focusedTextColor = WarmCream, unfocusedTextColor = WarmCream)
            )
            Spacer(Modifier.width(8.dp))
            IconButton(
                onClick = { if (input.isNotBlank()) { messages.add(Message(input, true, "Now")); input = "" } },
                modifier = Modifier.background(if (input.isNotBlank()) GoldAmber else MutedSurface, CircleShape)
            ) {
                Icon(Icons.AutoMirrored.Filled.Send, "Send", tint = if (input.isNotBlank()) DeepCharcoal else MutedText)
            }
        }
    }
}

@Composable
private fun Modifier.border(width: androidx.compose.ui.unit.Dp, color: Color, shape: androidx.compose.ui.graphics.Shape) =
    this.clip(shape).background(color).padding(width).clip(shape)
