package com.luminastudios.app.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.pager.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.luminastudios.app.data.FeaturedEvent
import com.luminastudios.app.data.SampleData
import com.luminastudios.app.data.TrendingStyle
import com.luminastudios.app.data.local.UserPreferences
import com.luminastudios.app.data.remote.UserRepository
import com.luminastudios.app.navigation.Screen
import com.luminastudios.app.ui.theme.*
import kotlinx.coroutines.launch
import kotlin.math.absoluteValue

@Composable
fun HomeScreen(navController: NavController) {
    val context = LocalContext.current
    val userPrefs = remember { UserPreferences(context) }
    val userRepo = remember { UserRepository() }
    val scope = rememberCoroutineScope()

    val userName by remember { mutableStateOf(userPrefs.getUserName()) }
    val listState = rememberLazyListState()
    
    val showHeaderShadow by remember {
        derivedStateOf { listState.firstVisibleItemIndex > 0 || listState.firstVisibleItemScrollOffset > 100 }
    }

    Box(modifier = Modifier.fillMaxSize().background(DeepCharcoal)) {
        // Parallax Background
        Box(
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    translationY = -listState.firstVisibleItemScrollOffset * 0.4f
                }
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                drawCircle(
                    color = GoldAmber.copy(alpha = 0.05f),
                    radius = size.width,
                    center = androidx.compose.ui.geometry.Offset(size.width * 0.8f, 0f)
                )
            }
        }

        LazyColumn(
            state = listState,
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(top = 180.dp, bottom = 110.dp)
        ) {
            item {
                FeaturedPager(SampleData.featuredEvents)
                Spacer(Modifier.height(32.dp))
            }

            item {
                AnimatedSection(index = 1, listState = listState) {
                    Text(
                        "Quick Access",
                        style = MaterialTheme.typography.titleMedium.copy(
                            color = MutedGold, 
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.sp
                        ),
                        modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp)
                    )
                    QuickActionsGrid(navController)
                }
                Spacer(Modifier.height(32.dp))
            }

            item {
                AnimatedSection(index = 2, listState = listState) {
                    SectionHeader("Explore Excellence", "Filter")
                    CategoriesScrollRow()
                }
                Spacer(Modifier.height(28.dp))
            }

            item {
                AnimatedSection(index = 3, listState = listState) {
                    PremiumSpotlight(navController)
                }
                Spacer(Modifier.height(32.dp))
            }

            item {
                SectionHeader("Elite Professionals", "View All")
            }

            itemsIndexed(SampleData.photographers) { index, p ->
                AnimatedSection(index = index + 4, listState = listState) {
                    HomePhotographerCard(p) {
                        navController.navigate(Screen.PhotographerProfile.createRoute(p.id))
                    }
                }
            }
        }

        HeaderOverlay(
            userName = userName ?: "Creative",
            isScrolled = showHeaderShadow,
            onProfileClick = {
                scope.launch {
                    userRepo.signOut()
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Home.route) { inclusive = true }
                    }
                }
            }
        )
    }
}

@Composable
fun AnimatedSection(
    index: Int,
    listState: LazyListState,
    content: @Composable () -> Unit
) {
    val isVisible by remember {
        derivedStateOf {
            val layoutInfo = listState.layoutInfo
            val visibleItemsInfo = layoutInfo.visibleItemsInfo
            visibleItemsInfo.any { it.index == index }
        }
    }

    val alpha by animateFloatAsState(
        targetValue = if (isVisible) 1f else 0f,
        animationSpec = tween(durationMillis = 600, delayMillis = 100),
        label = "AlphaAnim"
    )

    val translateY by animateFloatAsState(
        targetValue = if (isVisible) 0f else 50f,
        animationSpec = spring(stiffness = Spring.StiffnessLow),
        label = "TranslationAnim"
    )

    Box(
        modifier = Modifier
            .graphicsLayer {
                this.alpha = alpha
                this.translationY = translateY
            }
    ) {
        content()
    }
}

@Composable
fun HeaderOverlay(userName: String, isScrolled: Boolean, onProfileClick: () -> Unit) {
    val height by animateDpAsState(if (isScrolled) 120.dp else 190.dp, label = "HeaderHeight")
    val glassAlpha by animateFloatAsState(if (isScrolled) 0.9f else 0f, label = "GlassAlpha")

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(height),
        color = DeepCharcoal.copy(alpha = glassAlpha),
        shadowElevation = if (isScrolled) 16.dp else 0.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(horizontal = 24.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.SpaceEvenly
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        "LUMINA STUDIOS",
                        style = MaterialTheme.typography.labelSmall,
                        color = GoldAmber,
                        letterSpacing = 5.sp,
                        fontWeight = FontWeight.Black
                    )
                    Text(
                        if (isScrolled) "Hello, $userName" else "Welcome back,\n$userName",
                        style = if (isScrolled) MaterialTheme.typography.headlineSmall else MaterialTheme.typography.headlineMedium,
                        color = WarmCream,
                        fontWeight = FontWeight.Bold,
                        lineHeight = 32.sp
                    )
                }
                
                Box(
                    modifier = Modifier
                        .size(if (isScrolled) 44.dp else 56.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.linearGradient(
                                colors = listOf(GoldAmber, SoftGold)
                            )
                        )
                        .padding(2.dp)
                ) {
                    AsyncImage(
                        model = "https://images.unsplash.com/photo-1531746020798-e6953c6e8e04?w=100&h=100&fit=crop",
                        contentDescription = null,
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(CircleShape)
                            .clickable { onProfileClick() },
                        contentScale = ContentScale.Crop
                    )
                }
            }

            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .graphicsLayer {
                        alpha = if (isScrolled) 0.8f else 1f
                        scaleX = if (isScrolled) 0.98f else 1f
                    },
                shape = RoundedCornerShape(20.dp),
                color = CardSurface.copy(alpha = 0.6f),
                border = BorderStroke(1.dp, BorderColor.copy(alpha = 0.4f))
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Search, contentDescription = null, tint = GoldAmber, modifier = Modifier.size(22.dp))
                    Spacer(Modifier.width(12.dp))
                    Text(
                        "Find your next masterpiece...",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MutedText
                    )
                    Spacer(Modifier.weight(1f))
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(MutedSurface)
                            .clickable { },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Settings, contentDescription = null, tint = GoldAmber, modifier = Modifier.size(16.dp))
                    }
                }
            }
        }
    }
}

@Composable
fun FeaturedPager(events: List<FeaturedEvent>) {
    val pagerState = rememberPagerState(pageCount = { events.size })
    
    Column {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 32.dp),
            pageSpacing = 16.dp
        ) { page ->
            val event = events[page]
            val pageOffset = (
                (pagerState.currentPage - page) + pagerState.currentPageOffsetFraction
            ).absoluteValue

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .clip(RoundedCornerShape(32.dp))
                    .graphicsLayer {
                        alpha = 1f - (pageOffset * 0.3f).coerceIn(0f, 1f)
                        scaleY = 1f - (pageOffset * 0.1f).coerceIn(0f, 1f)
                        rotationY = pageOffset * 10f
                    }
            ) {
                AsyncImage(
                    event.imageUrl,
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer {
                            translationX = -pageOffset * 100f
                        }
                )
                
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.9f)),
                                startY = 300f
                            )
                        )
                )
                
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(24.dp)
                ) {
                    Surface(
                        color = GoldAmber,
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.padding(bottom = 12.dp)
                    ) {
                        Text(
                            event.label.uppercase(),
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = DeepCharcoal,
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 10.sp,
                                letterSpacing = 1.sp
                            ),
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    Text(
                        event.title,
                        style = MaterialTheme.typography.headlineSmall.copy(
                            color = WarmCream,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 24.sp
                        )
                    )
                }
            }
        }
        
        Spacer(Modifier.height(16.dp))
        
        Row(
            Modifier
                .height(8.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            repeat(events.size) { iteration ->
                val color = if (pagerState.currentPage == iteration) GoldAmber else MutedGold.copy(alpha = 0.3f)
                val width by animateDpAsState(if (pagerState.currentPage == iteration) 24.dp else 8.dp, label = "IndicatorWidth")
                
                Box(
                    modifier = Modifier
                        .padding(2.dp)
                        .clip(CircleShape)
                        .background(color)
                        .size(width = width, height = 8.dp)
                )
            }
        }
    }
}

@Composable
fun QuickActionsGrid(navController: NavController) {
    val actions = listOf(
        Triple("✨", "Direct Book", Screen.BookingForm.createRoute(0)), // Use 0 for "Not Selected"
        Triple("📋", "Bookings", Screen.AdminBookings.route),
        Triple("💰", "Pricing", Screen.Pricing.route),
        Triple("🌐", "Network", Screen.Networking.route),
        Triple("📸", "Gear", Screen.Hardware.route),
        Triple("💬", "Inbox", "messages")
    )

    LazyRow(
        contentPadding = PaddingValues(horizontal = 24.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(actions) { (icon, label, route) ->
            Surface(
                modifier = Modifier
                    .width(100.dp)
                    .height(120.dp)
                    .clickable { navController.navigate(route) },
                shape = RoundedCornerShape(28.dp),
                color = CardSurface,
                border = BorderStroke(1.dp, Brush.linearGradient(listOf(BorderColor, Color.White.copy(alpha = 0.1f))))
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .clip(CircleShape)
                            .background(
                                Brush.radialGradient(
                                    colors = listOf(MutedSurface, DeepCharcoal)
                                )
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(icon, fontSize = 28.sp)
                    }
                    Spacer(Modifier.height(12.dp))
                    Text(
                        label,
                        style = MaterialTheme.typography.labelSmall,
                        color = WarmCream,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
fun PremiumSpotlight(navController: NavController) {
    val p = SampleData.photographers.first()
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp)
            .height(260.dp)
            .clip(RoundedCornerShape(40.dp))
            .clickable { navController.navigate(Screen.PhotographerProfile.createRoute(p.id)) }
    ) {
        AsyncImage(
            model = "https://images.unsplash.com/photo-1542038784456-1ea8e935640e?w=800&h=500&fit=crop",
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.8f))
                    )
                )
        )

        Surface(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(20.dp)
                .height(100.dp),
            shape = RoundedCornerShape(24.dp),
            color = Color.Black.copy(alpha = 0.4f),
            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.2f))
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("ELITE SELECTION", color = GoldAmber, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Black, letterSpacing = 2.sp)
                    Text(p.name, color = WarmCream, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.ExtraBold)
                    Text("Exclusive ${p.specialty} Master", color = MutedText, style = MaterialTheme.typography.bodySmall)
                }
                IconButton(
                    onClick = { navController.navigate(Screen.PhotographerProfile.createRoute(p.id)) },
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(GoldAmber)
                ) {
                    Icon(Icons.Default.ArrowForward, contentDescription = null, tint = DeepCharcoal)
                }
            }
        }
    }
}

@Composable
fun HomePhotographerCard(p: com.luminastudios.app.data.Photographer, onClick: () -> Unit) {
    var isFavorite by remember { mutableStateOf(false) }
    
    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 12.dp)
            .graphicsLayer {
                shadowElevation = 8f
                shape = RoundedCornerShape(32.dp)
                clip = true
            },
        colors = CardDefaults.cardColors(containerColor = CardSurface),
        border = BorderStroke(1.dp, Brush.linearGradient(listOf(BorderColor, MutedSurface)))
    ) {
        Column {
            Box {
                AsyncImage(
                    model = p.imageUrl,
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp),
                    contentScale = ContentScale.Crop
                )
                
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Surface(
                        color = Color.Black.copy(alpha = 0.6f),
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.1f))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Default.Star, null, tint = GoldAmber, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(p.rating.toString(), color = WarmCream, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                    
                    IconButton(
                        onClick = { isFavorite = !isFavorite },
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(Color.Black.copy(alpha = 0.4f))
                    ) {
                        Icon(
                            if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = null,
                            tint = if (isFavorite) RedAccent else WarmCream,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
            Row(
                modifier = Modifier.padding(24.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(p.name, style = MaterialTheme.typography.headlineSmall, color = WarmCream, fontWeight = FontWeight.ExtraBold)
                    Text(p.specialty.uppercase(), style = MaterialTheme.typography.labelSmall, color = MutedGold, letterSpacing = 1.sp)
                    Spacer(Modifier.height(8.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.LocationOn, null, tint = MutedText, modifier = Modifier.size(14.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(p.location, style = MaterialTheme.typography.bodySmall, color = MutedText)
                    }
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text("STARTING", style = MaterialTheme.typography.labelSmall, color = MutedText, letterSpacing = 1.sp)
                    Text("KES ${"%,d".format(p.priceKes)}", style = MaterialTheme.typography.titleLarge, color = GoldAmber, fontWeight = FontWeight.Black)
                }
            }
        }
    }
}

@Composable
fun CategoriesScrollRow() {
    val categories = listOf("All", "Wedding", "Portrait", "Event", "Street", "Commercial")
    LazyRow(
        contentPadding = PaddingValues(horizontal = 24.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(categories) { cat ->
            Surface(
                modifier = Modifier.clickable { },
                shape = RoundedCornerShape(16.dp),
                color = MutedSurface,
                border = BorderStroke(1.dp, BorderColor.copy(alpha = 0.4f))
            ) {
                Text(
                    cat,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                    color = WarmCream,
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    }
}

@Composable
fun SectionHeader(title: String, actionText: String) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Bottom
    ) {
        Text(title, style = MaterialTheme.typography.titleLarge, color = WarmCream, fontWeight = FontWeight.Bold)
        Text(actionText, style = MaterialTheme.typography.labelLarge, color = GoldAmber, fontWeight = FontWeight.SemiBold)
    }
}
