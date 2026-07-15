package com.luminastudios.app.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.luminastudios.app.data.SampleData
import com.luminastudios.app.ui.theme.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IndividualChatScreen(chatId: String, chatType: String, navController: NavController) {
    val scope = rememberCoroutineScope()
    val listState = rememberLazyListState()
    var messageText by remember { mutableStateOf("") }
    
    // UI state for confirmations
    var showSentConfirmation by remember { mutableStateOf(false) }
    
    val chatPartner = remember {
        when (chatType) {
            "AI" -> ChatPartner("Lumina AI", "🤖", "Concierge Bot", true)
            "SOCIAL" -> ChatPartner("Instagram Support", "📸", "Social Media", false)
            else -> {
                val p = SampleData.photographers.find { it.id.toString() == chatId } ?: SampleData.photographers.first()
                ChatPartner(p.name, p.imageUrl, p.specialty, false)
            }
        }
    }

    val messages = remember { mutableStateListOf<AdvancedMessage>() }

    // Initial message
    LaunchedEffect(Unit) {
        if (messages.isEmpty()) {
            messages.add(AdvancedMessage(
                "Hello! How can I help you with your ${chatPartner.specialty} today?",
                false,
                MessageStatus.RECEIVED
            ))
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        if (chatPartner.isIcon) {
                            Surface(color = GoldAmber, shape = CircleShape, modifier = Modifier.size(40.dp)) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(chatPartner.image, fontSize = 20.sp)
                                }
                            }
                        } else {
                            AsyncImage(
                                model = chatPartner.image,
                                contentDescription = null,
                                modifier = Modifier.size(40.dp).clip(CircleShape),
                                contentScale = ContentScale.Crop
                            )
                        }
                        Spacer(Modifier.width(12.dp))
                        Column {
                            Text(chatPartner.name, style = MaterialTheme.typography.titleMedium, color = WarmCream)
                            Text("Online", style = MaterialTheme.typography.labelSmall, color = GreenAccent)
                        }
                    }
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = WarmCream)
                    }
                },
                actions = {
                    IconButton(onClick = { }) { Icon(Icons.Default.MoreVert, null, tint = WarmCream) }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = DeepCharcoal)
            )
        },
        containerColor = DeepCharcoal
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding)) {
            Column(modifier = Modifier.fillMaxSize()) {
                LazyColumn(
                    state = listState,
                    modifier = Modifier.weight(1f).padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(top = 16.dp, bottom = 16.dp)
                ) {
                    items(messages) { msg ->
                        AdvancedChatBubble(msg)
                    }
                }

                // Input Bar
                Surface(
                    color = CardSurface,
                    modifier = Modifier.fillMaxWidth().navigationBarsPadding().padding(16.dp).clip(RoundedCornerShape(28.dp)),
                    border = BorderStroke(1.dp, BorderColor)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(modifier = Modifier.weight(1f)) {
                            if (messageText.isEmpty()) Text("Type a message...", color = MutedText)
                            BasicTextField(
                                value = messageText,
                                onValueChange = { messageText = it },
                                textStyle = MaterialTheme.typography.bodyLarge.copy(color = WarmCream),
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                        IconButton(
                            onClick = {
                                if (messageText.isNotBlank()) {
                                    val newMsg = AdvancedMessage(messageText, true, MessageStatus.SENDING)
                                    messages.add(newMsg)
                                    val currentText = messageText
                                    messageText = ""
                                    
                                    scope.launch {
                                        delay(500)
                                        // Update status to SENT
                                        val index = messages.indexOf(newMsg)
                                        if (index != -1) messages[index] = newMsg.copy(status = MessageStatus.SENT)
                                        showSentConfirmation = true
                                        delay(1000)
                                        showSentConfirmation = false
                                        
                                        // Simulate reply
                                        delay(1000)
                                        if (chatType == "AI") {
                                            messages.add(AdvancedMessage(
                                                LuminaKnowledgeBase.getResponse(currentText),
                                                false,
                                                MessageStatus.RECEIVED
                                            ))
                                        } else {
                                            messages.add(AdvancedMessage(
                                                "Received your message! I'll get back to you shortly.",
                                                false,
                                                MessageStatus.RECEIVED
                                            ))
                                        }
                                    }
                                }
                            },
                            colors = IconButtonDefaults.iconButtonColors(contentColor = GoldAmber)
                        ) {
                            Icon(Icons.Default.Send, null)
                        }
                    }
                }
            }

            // Floating Confirmation Message
            AnimatedVisibility(
                visible = showSentConfirmation,
                enter = fadeIn() + slideInVertically { -it },
                exit = fadeOut() + slideOutVertically { -it },
                modifier = Modifier.align(Alignment.TopCenter).padding(top = 16.dp)
            ) {
                Surface(
                    color = GreenAccent.copy(alpha = 0.9f),
                    shape = RoundedCornerShape(20.dp),
                    tonalElevation = 8.dp
                ) {
                    Row(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.CheckCircle, null, tint = DeepCharcoal, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("Message Sent", color = DeepCharcoal, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }
                }
            }
        }
    }

    // Auto-scroll
    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) listState.animateScrollToItem(messages.size - 1)
    }
}

enum class MessageStatus { SENDING, SENT, DELIVERED, READ, RECEIVED }

data class AdvancedMessage(
    val text: String,
    val isUser: Boolean,
    val status: MessageStatus,
    val time: String = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())
)

data class ChatPartner(
    val name: String,
    val image: String,
    val specialty: String,
    val isIcon: Boolean
)

@Composable
fun AdvancedChatBubble(msg: AdvancedMessage) {
    val alignment = if (msg.isUser) Alignment.CenterEnd else Alignment.CenterStart
    val bgColor = if (msg.isUser) GoldAmber else MutedSurface
    val txtColor = if (msg.isUser) DeepCharcoal else WarmCream
    val shape = if (msg.isUser) {
        RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp, bottomStart = 20.dp, bottomEnd = 4.dp)
    } else {
        RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp, bottomStart = 4.dp, bottomEnd = 20.dp)
    }

    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = alignment) {
        Column(horizontalAlignment = if (msg.isUser) Alignment.End else Alignment.Start) {
            Surface(
                color = bgColor,
                shape = shape,
                modifier = Modifier.widthIn(max = 280.dp),
                border = if (!msg.isUser) BorderStroke(1.dp, BorderColor) else null
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(text = msg.text, color = txtColor, style = MaterialTheme.typography.bodyLarge)
                    Spacer(Modifier.height(4.dp))
                    Row(
                        modifier = Modifier.align(Alignment.End),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(msg.time, style = MaterialTheme.typography.labelSmall, color = txtColor.copy(alpha = 0.6f))
                        if (msg.isUser) {
                            Spacer(Modifier.width(4.dp))
                            Icon(
                                imageVector = when(msg.status) {
                                    MessageStatus.SENDING -> Icons.Default.Info
                                    MessageStatus.SENT -> Icons.Default.Check
                                    else -> Icons.Default.CheckCircle // Delivered/Read
                                },
                                contentDescription = null,
                                modifier = Modifier.size(12.dp),
                                tint = txtColor.copy(alpha = 0.7f)
                            )
                        }
                    }
                }
            }
        }
    }
}
