package com.luminastudios.app.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.luminastudios.app.ui.theme.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds

data class ChatMessage(
    val text: String,
    val isUser: Boolean,
    val timestamp: Long = System.currentTimeMillis()
)

object LuminaKnowledgeBase {
    private val data = mapOf(
        "wedding" to "Lumina Studios offers premium Wedding packages starting from KES 35,000. This includes full day coverage, edited digital photos, and a custom photo album.",
        "portrait" to "Our Portrait sessions start at KES 18,000. Perfect for personal branding, professional headshots, or creative fashion shoots.",
        "commercial" to "Commercial and Corporate branding shoots start from KES 28,000. We provide high-end imagery for websites, ads, and annual reports.",
        "event" to "Event coverage for parties, launches, or corporate gatherings starts at KES 22,000 per session.",
        "price" to "Our rates are competitive: Portraits (18k+), Events (22k+), Commercial (28k+), and Weddings (35k+).",
        "location" to "We operate across Kenya! Our main hubs are in Nairobi, Mombasa, and Kisumu. We also travel for safari sessions in Masai Mara.",
        "mpesa" to "Booking is easy! You can pay via M-Pesa Till Number 554433. A 30% deposit confirms your slot.",
        "pay" to "We accept M-Pesa, Credit Cards, and Direct Bank Transfers. Deposits are required to secure bookings.",
        "equipment" to "Lumina pros use industry-standard gear including Sony A7R IV, Nikon Z9, and Canon R3 systems with prime lenses.",
        "book" to "You can book directly through the app! Go to 'Discover', choose a photographer, and hit the 'Book' button.",
        "help" to "I can help with pricing, location availability, booking steps, and service details. Just ask about weddings, portraits, or payments!"
    )

    fun getResponse(query: String): String {
        val q = query.lowercase()
        for ((key, value) in data) {
            if (q.contains(key)) return value
        }
        return "That's a great question! While I'm still learning the specifics of that request, I can tell you all about our Wedding, Portrait, and Event services. Try asking about 'Pricing' or 'M-Pesa payment'!"
    }
}

@Composable
fun AiAssistantScreen(navController: NavController) {
    var query by remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()
    val listState = rememberLazyListState()
    
    val messages = remember { mutableStateListOf(
        ChatMessage("Jambo! I am Lumina AI, your personal photography concierge. How can I assist you today?", false)
    ) }

    var isTyping by remember { mutableStateOf(false) }

    val quickActions = listOf(
        "Wedding Packages", "Nairobi Rates", "M-Pesa Payment", "Our Gear"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepCharcoal)
            .statusBarsPadding()
    ) {
        // Advanced AI Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                color = GoldAmber,
                shape = CircleShape,
                modifier = Modifier.size(40.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text("🤖", fontSize = 20.sp)
                }
            }
            Spacer(Modifier.width(12.dp))
            Column {
                Text(
                    "Lumina Concierge",
                    style = MaterialTheme.typography.titleLarge.copy(
                        color = WarmCream,
                        fontWeight = FontWeight.Bold
                    )
                )
                Text(
                    "Always online • Powered by Lumina AI",
                    style = MaterialTheme.typography.bodySmall.copy(color = GreenAccent)
                )
            }
        }

        HorizontalDivider(color = BorderColor, thickness = 0.5.dp)

        // Chat Feed
        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(top = 20.dp, bottom = 20.dp)
        ) {
            items(messages) { msg ->
                ChatBubble(msg)
            }

            if (isTyping) {
                item {
                    TypingIndicator()
                }
            }
        }

        // Suggestions
        if (messages.size < 4 && !isTyping) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                quickActions.forEach { action ->
                    Surface(
                        color = CardSurface,
                        shape = RoundedCornerShape(20.dp),
                        border = BorderStroke(1.dp, BorderColor),
                        modifier = Modifier.clickable {
                            handleSend(action, messages, { isTyping = it }, { query = "" }, scope)
                        }
                    ) {
                        Text(
                            action,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            style = MaterialTheme.typography.labelMedium.copy(color = GoldAmber)
                        )
                    }
                }
            }
        }

        // Premium Input Bar
        Surface(
            color = CardSurface,
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(16.dp)
                .clip(RoundedCornerShape(24.dp))
                .border(1.dp, BorderColor, RoundedCornerShape(24.dp))
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(modifier = Modifier.weight(1f)) {
                    if (query.isEmpty()) {
                        Text("Ask about services, pricing...", color = MutedText)
                    }
                    BasicTextField(
                        value = query,
                        onValueChange = { query = it },
                        textStyle = MaterialTheme.typography.bodyLarge.copy(color = WarmCream),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                
                IconButton(
                    onClick = {
                        handleSend(query, messages, { isTyping = it }, { query = "" }, scope)
                    },
                    enabled = query.isNotBlank() && !isTyping,
                    colors = IconButtonDefaults.iconButtonColors(
                        contentColor = GoldAmber,
                        disabledContentColor = MutedText
                    )
                ) {
                    Text("🚀", fontSize = 20.sp)
                }
            }
        }
    }
    
    // Auto-scroll logic
    LaunchedEffect(messages.size, isTyping) {
        if (messages.isNotEmpty() || isTyping) {
            listState.animateScrollToItem((messages.size).coerceAtLeast(0))
        }
    }
}

private fun handleSend(
    currentQuery: String,
    messages: MutableList<ChatMessage>,
    setTyping: (Boolean) -> Unit,
    clearQuery: () -> Unit,
    scope: kotlinx.coroutines.CoroutineScope
) {
    if (currentQuery.isBlank()) return
    
    messages.add(ChatMessage(currentQuery, true))
    clearQuery()
    
    scope.launch {
        setTyping(true)
        delay(1500.milliseconds) // Simulation of thinking
        val response = LuminaKnowledgeBase.getResponse(currentQuery)
        messages.add(ChatMessage(response, false))
        setTyping(false)
    }
}

@Composable
fun ChatBubble(msg: ChatMessage) {
    val alignment = if (msg.isUser) Alignment.CenterEnd else Alignment.CenterStart
    val horizontalAlignment = if (msg.isUser) Alignment.End else Alignment.Start
    val bgColor = if (msg.isUser) GoldAmber else MutedSurface
    val txtColor = if (msg.isUser) DeepCharcoal else WarmCream
    val shape = if (msg.isUser) {
        RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp, bottomStart = 16.dp, bottomEnd = 2.dp)
    } else {
        RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp, bottomStart = 2.dp, bottomEnd = 16.dp)
    }

    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = alignment) {
        Column(horizontalAlignment = horizontalAlignment) {
            Surface(
                color = bgColor,
                shape = shape,
                modifier = Modifier.widthIn(max = 280.dp)
            ) {
                Text(
                    text = msg.text,
                    modifier = Modifier.padding(12.dp),
                    style = MaterialTheme.typography.bodyLarge.copy(
                        color = txtColor,
                        lineHeight = 20.sp
                    )
                )
            }
            Text(
                text = if (msg.isUser) "You" else "Lumina AI",
                style = MaterialTheme.typography.labelSmall.copy(color = MutedText),
                modifier = Modifier.padding(top = 4.dp, start = 4.dp, end = 4.dp)
            )
        }
    }
}

@Composable
fun TypingIndicator() {
    val infiniteTransition = rememberInfiniteTransition(label = "typing")
    val alpha by infiniteTransition.animateFloat(
        initialValue = 0.3f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(600, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "alpha"
    )

    Row(
        modifier = Modifier
            .background(MutedSurface, RoundedCornerShape(16.dp))
            .padding(horizontal = 12.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        repeat(3) {
            Box(
                modifier = Modifier
                    .size(6.dp)
                    .clip(CircleShape)
                    .background(GoldAmber.copy(alpha = alpha))
            )
        }
    }
}
