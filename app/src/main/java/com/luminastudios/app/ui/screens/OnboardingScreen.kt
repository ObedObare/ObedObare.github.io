package com.luminastudios.app.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.luminastudios.app.ui.theme.*
import kotlinx.coroutines.launch

data class OnboardingPage(val imageUrl: String, val title: String, val body: String)

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun OnboardingScreen(onNavigate: () -> Unit) {
    val pages = listOf(
        OnboardingPage(
            "https://images.unsplash.com/photo-1531746020798-e6953c6e8e04?w=600&h=700&fit=crop",
            "Discover Top Photographers",
            "Browse vetted professionals across Nairobi, Mombasa, Kisumu and all 47 counties."
        ),
        OnboardingPage(
            "https://images.unsplash.com/photo-1542038784456-1ea8e935640e?w=600&h=700&fit=crop",
            "Book in Minutes",
            "Select your session, preferred dates and pay securely via M-Pesa — all in one place."
        ),
        OnboardingPage(
            "https://images.unsplash.com/photo-1499951360447-b19be8fe80f5?w=600&h=700&fit=crop",
            "Receive Your Memories",
            "Download edited photos directly from the app or order premium prints delivered in Kenya."
        )
    )

    val pagerState = rememberPagerState { pages.size }
    val scope = rememberCoroutineScope()

    Box(modifier = Modifier.fillMaxSize().background(DeepCharcoal)) {
        HorizontalPager(state = pagerState, modifier = Modifier.fillMaxSize()) { page ->
            val p = pages[page]
            Box(modifier = Modifier.fillMaxSize()) {
                AsyncImage(
                    model = p.imageUrl, contentDescription = p.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxWidth().height(480.dp)
                )
                Box(
                    modifier = Modifier.fillMaxSize().background(
                        Brush.verticalGradient(
                            0.4f to Color.Transparent,
                            1.0f to DeepCharcoal
                        )
                    )
                )
            }
        }

        Column(
            modifier = Modifier.align(Alignment.BottomCenter).padding(horizontal = 28.dp, vertical = 40.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Dots
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                repeat(pages.size) { i ->
                    Box(
                        modifier = Modifier
                            .height(4.dp)
                            .width(if (i == pagerState.currentPage) 28.dp else 8.dp)
                            .clip(CircleShape)
                            .background(if (i == pagerState.currentPage) GoldAmber else BorderColor)
                    )
                }
            }

            Spacer(Modifier.height(20.dp))
            Text(
                pages[pagerState.currentPage].title,
                style = MaterialTheme.typography.headlineLarge.copy(color = WarmCream)
            )
            Spacer(Modifier.height(12.dp))
            Text(
                pages[pagerState.currentPage].body,
                style = MaterialTheme.typography.bodyLarge.copy(color = MutedText),
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(32.dp))

            Button(
                onClick = {
                    if (pagerState.currentPage < pages.size - 1) {
                        scope.launch { pagerState.animateScrollToPage(pagerState.currentPage + 1) }
                    } else {
                        onNavigate()
                    }
                },
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = RoundedCornerShape(50),
                colors = ButtonDefaults.buttonColors(containerColor = GoldAmber)
            ) {
                Text(
                    if (pagerState.currentPage < pages.size - 1) "Next" else "Create Account",
                    color = DeepCharcoal,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}
