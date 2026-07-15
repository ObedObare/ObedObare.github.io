package com.luminastudios.app.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.luminastudios.app.R
import com.luminastudios.app.data.remote.UserRepository
import com.luminastudios.app.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onNavigateToHome: () -> Unit, onNavigateToAuth: () -> Unit) {
    val userRepository = remember { UserRepository() }
    
    val alpha by animateFloatAsState(
        targetValue = 1f,
        animationSpec = tween(durationMillis = 1200, easing = EaseOutCubic),
        label = "splash_alpha"
    )

    LaunchedEffect(Unit) {
        delay(2500)
        if (userRepository.getCurrentUser() != null) {
            onNavigateToHome()
        } else {
            onNavigateToAuth()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(DeepCharcoal, Color(0xFF1A1510), DeepCharcoal)
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.alpha(alpha)
        ) {
            // Logo
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(Brush.linearGradient(listOf(GoldAmber, SoftGold, MutedGold))),
                contentAlignment = Alignment.Center
            ) {
                // Use the Lumina Golden Icon in Splash
                androidx.compose.foundation.Image(
                    painter = painterResource(id = com.luminastudios.app.R.mipmap.ic_launcher),
                    contentDescription = "Logo",
                    modifier = Modifier.fillMaxSize().padding(12.dp)
                )
            }

            Spacer(Modifier.height(24.dp))

            Text(
                "Lumina",
                style = MaterialTheme.typography.displayLarge.copy(color = WarmCream)
            )
            Text(
                "STUDIOS",
                style = MaterialTheme.typography.headlineMedium.copy(
                    color = GoldAmber,
                    letterSpacing = 8.sp
                )
            )

            Spacer(Modifier.height(12.dp))
            Text(
                "Nairobi · Mombasa · Kisumu",
                style = MaterialTheme.typography.labelSmall.copy(
                    color = MutedText,
                    letterSpacing = 3.sp
                )
            )

            Spacer(Modifier.height(48.dp))
            Text(
                "Kenya's premier photography\nbooking platform",
                style = MaterialTheme.typography.bodyMedium.copy(color = CardCream),
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(80.dp))
            CircularProgressIndicator(
                color = GoldAmber,
                strokeWidth = 2.dp,
                modifier = Modifier.size(24.dp)
            )
        }
    }
}
