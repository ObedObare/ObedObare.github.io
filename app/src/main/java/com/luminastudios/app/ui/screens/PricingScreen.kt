package com.luminastudios.app.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.luminastudios.app.navigation.Screen
import com.luminastudios.app.ui.theme.*

@Composable
fun PricingScreen(navController: NavController) {
    val categories = listOf("Wedding", "Portrait", "Event", "Commercial", "Nature")
    var selectedCategory by remember { mutableStateOf("Wedding") }

    val packages = remember(selectedCategory) {
        getPackagesForCategory(selectedCategory)
    }

    Box(modifier = Modifier.fillMaxSize().background(DeepCharcoal)) {
        // Gradient background
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color(0xFF1A1814), DeepCharcoal)
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            PricingHeader()

            // Category Selector
            LazyRow(
                contentPadding = PaddingValues(horizontal = 24.dp, vertical = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(categories) { cat ->
                    FilterChip(
                        selected = selectedCategory == cat,
                        onClick = { selectedCategory = cat },
                        label = { Text(cat) },
                        shape = RoundedCornerShape(20.dp),
                        colors = FilterChipDefaults.filterChipColors(
                            containerColor = MutedSurface,
                            labelColor = MutedText,
                            selectedContainerColor = GoldAmber,
                            selectedLabelColor = DeepCharcoal
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = selectedCategory == cat,
                            borderColor = BorderColor,
                            selectedBorderColor = Color.Transparent
                        )
                    )
                }
            }

            // Packages List
            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(start = 24.dp, end = 24.dp, bottom = 100.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                items(packages) { pkg ->
                    PackageCard(pkg, navController)
                }
            }
        }
    }
}

@Composable
fun PricingHeader() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp)
    ) {
        Text(
            "PRICING",
            style = MaterialTheme.typography.labelMedium,
            color = GoldAmber,
            letterSpacing = 2.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            "Professional Packages",
            style = MaterialTheme.typography.headlineLarge,
            color = WarmCream,
            fontWeight = FontWeight.Bold
        )
        Text(
            "Choose a curated experience tailored to your unique story and requirements.",
            style = MaterialTheme.typography.bodyMedium,
            color = MutedText,
            modifier = Modifier.padding(top = 8.dp)
        )
    }
}

@Composable
fun PackageCard(pkg: PricingPackage, navController: NavController) {
    val isPremium = pkg.isPremium
    
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .border(
                width = if (isPremium) 2.dp else 1.dp,
                brush = if (isPremium) {
                    Brush.linearGradient(listOf(GoldAmber, Color(0xFFFFA000)))
                } else {
                    Brush.linearGradient(listOf(BorderColor, BorderColor))
                },
                shape = RoundedCornerShape(28.dp)
            ),
        color = CardSurface,
    ) {
        Column(
            modifier = Modifier.padding(24.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        pkg.name.uppercase(),
                        style = MaterialTheme.typography.labelLarge,
                        color = if (isPremium) GoldAmber else MutedText,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )
                    Text(
                        pkg.price,
                        style = MaterialTheme.typography.headlineMedium,
                        color = WarmCream,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
                if (isPremium) {
                    Surface(
                        color = GoldAmber.copy(alpha = 0.1f),
                        shape = CircleShape,
                        modifier = Modifier.size(40.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(Icons.Default.Star, contentDescription = null, tint = GoldAmber, modifier = Modifier.size(20.dp))
                        }
                    }
                }
            }
            
            Spacer(Modifier.height(16.dp))
            HorizontalDivider(color = BorderColor.copy(alpha = 0.5f))
            Spacer(Modifier.height(16.dp))

            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                pkg.features.forEach { feature ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Default.Check,
                            contentDescription = null,
                            tint = GoldAmber,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(12.dp))
                        Text(
                            feature,
                            style = MaterialTheme.typography.bodyMedium,
                            color = WarmCream.copy(alpha = 0.8f)
                        )
                    }
                }
            }

            Spacer(Modifier.height(24.dp))

            Button(
                onClick = { navController.navigate(Screen.BookingForm.createRoute(1, pkg.name)) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isPremium) GoldAmber else MutedSurface,
                    contentColor = if (isPremium) DeepCharcoal else WarmCream
                ),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text(
                    "Choose ${pkg.name}",
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

data class PricingPackage(
    val name: String,
    val price: String,
    val features: List<String>,
    val isPremium: Boolean = false
)

fun getPackagesForCategory(category: String): List<PricingPackage> {
    return when (category) {
        "Wedding" -> listOf(
            PricingPackage("Bronze", "KES 25,000", listOf("4 Hours Coverage", "100 Edited Photos", "Online Gallery", "1 Photographer")),
            PricingPackage("Silver", "KES 45,000", listOf("6 Hours Coverage", "200 Edited Photos", "Personalized USB", "Engagment Session")),
            PricingPackage("Gold", "KES 75,000", listOf("8 Hours Coverage", "350 Edited Photos", "A3 Photo Book", "2 Photographers"), true),
            PricingPackage("Platinum", "KES 120,000", listOf("Full Day Coverage", "500 Edited Photos", "Linen Photo Book", "Drone Shots")),
            PricingPackage("Diamond", "KES 200,000", listOf("3 Day Coverage", "Unlimited Photos", "Handcrafted Album", "Full Video Highlight"))
        )
        "Portrait" -> listOf(
            PricingPackage("Basic", "KES 5,000", listOf("45 Mins Session", "10 Retouched Photos", "1 Look", "Digital Delivery")),
            PricingPackage("Standard", "KES 8,500", listOf("1.5 Hours Session", "25 Retouched Photos", "2 Looks", "Print Discounts")),
            PricingPackage("Executive", "KES 15,000", listOf("3 Hours Session", "50 Retouched Photos", "Professional Studio", "Style Consultation"), true),
            PricingPackage("Celebrity", "KES 35,000", listOf("Full Day Session", "100 Retouched Photos", "Makeup Artist Included", "All RAW Files")),
            PricingPackage("Legacy", "KES 60,000", listOf("Family/Group Session", "Fine Art Prints", "Handcrafted Frame", "VIP Location Access"))
        )
        "Event" -> listOf(
            PricingPackage("Quick", "KES 12,000", listOf("2 Hours Coverage", "50 Best Shots", "Fast 24h Delivery", "Mobile Optimized")),
            PricingPackage("Half Day", "KES 22,000", listOf("5 Hours Coverage", "150 Best Shots", "Social Media Edits", "1 Photographer")),
            PricingPackage("Standard", "KES 40,000", listOf("8 Hours Coverage", "300 Best Shots", "Video Highlights", "Next Day Preview"), true),
            PricingPackage("Premium", "KES 70,000", listOf("12 Hours Coverage", "500 Best Shots", "Full Event Recap", "2 Photographers")),
            PricingPackage("Ultimate", "KES 130,000", listOf("Multi-Day Coverage", "Full Media Team", "Live Screen Casting", "Instant Print Station"))
        )
        "Commercial" -> listOf(
            PricingPackage("Starter", "KES 15,000", listOf("Product Shoot (10 Items)", "White Background", "Web Optimized", "Licensing Incl.")),
            PricingPackage("Standard", "KES 35,000", listOf("Product + Lifestyle", "Model Coordination", "Usage Rights (1 Year)", "High Res Files")),
            PricingPackage("Business", "KES 65,000", listOf("Team Portraits", "Office/Facility Interior", "Brand Story Video", "Full Buyout Rights"), true),
            PricingPackage("Agency", "KES 120,000", listOf("Creative Direction", "Multi-Location Shoot", "Full Marketing Assets", "Dedicated Retoucher")),
            PricingPackage("Campaign", "KES 250,000", listOf("Global Usage Rights", "Billboard Ready Assets", "TV Commercial Clip", "Full Creative Crew"))
        )
        "Nature" -> listOf(
            PricingPackage("Explorer", "KES 8,000", listOf("2 Hours Trail Walk", "20 Nature Captures", "Flora/Fauna Detail", "Nature Prints")),
            PricingPackage("Wildlife", "KES 18,000", listOf("Day Safari Coverage", "Long Lens Equipment", "Animal Behavior Tracking", "Digital Album")),
            PricingPackage("Landscape", "KES 30,000", listOf("Sunrise/Sunset Sessions", "Tripod Techniques", "Fine Art Editing", "Panorama Prints"), true),
            PricingPackage("Expedition", "KES 85,000", listOf("3 Day Camping Trip", "Professional Guide", "Drone Landscape Art", "Physical Photo Book")),
            PricingPackage("Masterclass", "KES 150,000", listOf("Private Mentorship", "Premium Prints (10)", "Exhibition Support", "Gear Insurance Incl."))
        )
        else -> emptyList()
    }
}
