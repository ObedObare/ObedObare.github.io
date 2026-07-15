package com.luminastudios.app.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Warning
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
import com.luminastudios.app.data.SessionType
import com.luminastudios.app.navigation.Screen
import com.luminastudios.app.ui.theme.*
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookingFormScreen(photographerId: Int, packageName: String? = null, navController: NavController) {
    var selectedPhotographer by remember {
        mutableStateOf(SampleData.photographers.find { it.id == photographerId })
    }
    
    val isDirectBooking = photographerId <= 0 || selectedPhotographer == null
    var step by remember { mutableIntStateOf(if (isDirectBooking) 0 else 1) }
    val totalSteps = if (isDirectBooking) 4 else 3
    
    // Payment Status State
    var paymentStatus by remember { mutableStateOf<PaymentStatus?>(null) }
    
    // Form State
    var sessionType by remember { mutableStateOf(SessionType.entries.find { packageName?.contains(it.displayName, ignoreCase = true) == true } ?: SessionType.WEDDING) }
    var location by remember { mutableStateOf("Karen") }
    var hours by remember { mutableIntStateOf(4) }
    
    val datePickerState = rememberDatePickerState(
        initialSelectedDateMillis = System.currentTimeMillis() + 86400000 * 2 // Default to 2 days from now
    )
    
    var selectedPaymentMethod by remember { mutableStateOf("M-Pesa") }

    val subtotal = sessionType.basePriceKes.toLong() * hours / 4
    val platformFee = (subtotal * 0.05).toLong()
    val total = subtotal + platformFee

    if (paymentStatus != null) {
        PaymentStatusOverlay(
            status = paymentStatus!!,
            total = total,
            onDismiss = { paymentStatus = null },
            onViewDetails = {
                navController.navigate(Screen.BookingDetails.createRoute("BK-${System.currentTimeMillis() % 10000}")) {
                    popUpTo(Screen.Home.route)
                }
            }
        )
        return
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Secure Booking", style = MaterialTheme.typography.titleMedium, color = WarmCream)
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            val dotCount = if (isDirectBooking) 4 else 3
                            repeat(dotCount) { i ->
                                val isActive = step >= (if (isDirectBooking) i else i + 1)
                                Box(
                                    modifier = Modifier
                                        .size(if (isActive) 6.dp else 4.dp)
                                        .clip(CircleShape)
                                        .background(if (isActive) GoldAmber else MutedText.copy(alpha = 0.3f))
                                )
                                if (i < dotCount - 1) {
                                    Spacer(Modifier.width(4.dp))
                                }
                            }
                        }
                    }
                },
                navigationIcon = {
                    IconButton(onClick = { 
                        if (step == (if (isDirectBooking) 0 else 1)) navController.popBackStack() else step-- 
                    }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = WarmCream)
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = DeepCharcoal)
            )
        },
        bottomBar = {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = DeepCharcoal,
                tonalElevation = 8.dp,
                shadowElevation = 16.dp
            ) {
                Column(
                    modifier = Modifier
                        .padding(24.dp)
                        .navigationBarsPadding()
                ) {
                    val canContinue = if (step == 0) selectedPhotographer != null else true
                    val isLastStep = step == 3
                    
                    if (!isLastStep) {
                        Button(
                            onClick = { step++ },
                            enabled = canContinue,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(56.dp),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = GoldAmber,
                                disabledContainerColor = MutedSurface
                            )
                        ) {
                            Text(
                                text = when {
                                    isDirectBooking && step == 0 -> "Continue to Session Details"
                                    step == 1 -> "Continue to Schedule"
                                    else -> "Continue to Payment"
                                },
                                color = if (canContinue) DeepCharcoal else MutedText,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    } else {
                        Button(
                            onClick = { 
                                paymentStatus = PaymentStatus.PROCESSING
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(56.dp),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = GoldAmber)
                        ) {
                            Text("Confirm & Pay KES ${"%,d".format(total)}", color = DeepCharcoal, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        },
        containerColor = DeepCharcoal
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
        ) {
            // Photographer Info Header
            selectedPhotographer?.let { BookingPhotographerHeader(it) }

            Spacer(Modifier.height(24.dp))

            AnimatedContent(
                targetState = step,
                transitionSpec = {
                    if (targetState > initialState) {
                        slideInHorizontally { it } + fadeIn() togetherWith slideOutHorizontally { -it } + fadeOut()
                    } else {
                        slideInHorizontally { -it } + fadeIn() togetherWith slideOutHorizontally { it } + fadeOut()
                    }
                },
                label = "StepTransition"
            ) { currentStep ->
                Column(modifier = Modifier.padding(horizontal = 24.dp)) {
                    when (currentStep) {
                        0 -> StepSelectPhotographer(
                            selected = selectedPhotographer,
                            onSelect = { 
                                selectedPhotographer = it 
                                step = 1
                            }
                        )
                        1 -> StepSessionDetails(
                            packageName = packageName,
                            selectedType = sessionType,
                            onTypeChange = { sessionType = it },
                            selectedLocation = location,
                            onLocationChange = { location = it },
                            hours = hours,
                            onHoursChange = { hours = it }
                        )
                        2 -> StepSchedule(datePickerState)
                        3 -> StepPayment(
                            total = total,
                            subtotal = subtotal,
                            fee = platformFee,
                            sessionType = sessionType.displayName,
                            location = location,
                            dateMillis = datePickerState.selectedDateMillis,
                            selectedPayment = selectedPaymentMethod,
                            onPaymentChange = { selectedPaymentMethod = it }
                        )
                    }
                }
            }
            
            Spacer(Modifier.height(100.dp))
        }
    }
}


enum class PaymentStatus { PROCESSING, SUCCESS, FAILED }

@Composable
fun PaymentStatusOverlay(
    status: PaymentStatus,
    total: Long,
    onDismiss: () -> Unit,
    onViewDetails: () -> Unit
) {
    var currentStatus by remember { mutableStateOf(status) }

    LaunchedEffect(status) {
        if (status == PaymentStatus.PROCESSING) {
            kotlinx.coroutines.delay(2000)
            currentStatus = PaymentStatus.SUCCESS
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepCharcoal.copy(alpha = 0.98f))
            .clickable(enabled = false) { },
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(32.dp)
        ) {
            when (currentStatus) {
                PaymentStatus.PROCESSING -> {
                    CircularProgressIndicator(color = GoldAmber, modifier = Modifier.size(64.dp))
                    Spacer(Modifier.height(24.dp))
                    Text("Processing Payment...", color = WarmCream, style = MaterialTheme.typography.headlineSmall)
                    Text("Please wait while we verify your transaction", color = MutedText, textAlign = androidx.compose.ui.text.style.TextAlign.Center)
                }
                PaymentStatus.SUCCESS -> {
                    Surface(
                        color = Color(0xFF00C853).copy(alpha = 0.1f),
                        shape = CircleShape,
                        modifier = Modifier.size(100.dp),
                        border = BorderStroke(2.dp, Color(0xFF00C853))
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(Icons.Default.Notifications, null, tint = Color(0xFF00C853), modifier = Modifier.size(64.dp))
                        }
                    }
                    Spacer(Modifier.height(24.dp))
                    Text("Payment Successful!", color = WarmCream, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                    Text("KES ${"%,d".format(total)} received. Your session is now confirmed.", color = MutedText, textAlign = androidx.compose.ui.text.style.TextAlign.Center)
                    Spacer(Modifier.height(32.dp))
                    Button(
                        onClick = onViewDetails,
                        modifier = Modifier.fillMaxWidth().height(56.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = GoldAmber),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text("View Booking Details", color = DeepCharcoal, fontWeight = FontWeight.Bold)
                    }
                }
                PaymentStatus.FAILED -> {
                    Icon(Icons.Default.Warning, null, tint = RedAccent, modifier = Modifier.size(80.dp))
                    Spacer(Modifier.height(24.dp))
                    Text("Payment Failed", color = WarmCream, style = MaterialTheme.typography.headlineSmall)
                    Text("Something went wrong with your transaction. Please try again.", color = MutedText, textAlign = androidx.compose.ui.text.style.TextAlign.Center)
                    Spacer(Modifier.height(32.dp))
                    Button(
                        onClick = onDismiss,
                        modifier = Modifier.fillMaxWidth().height(56.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = MutedSurface),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text("Try Again", color = WarmCream)
                    }
                }
            }
        }
    }
}

@Composable
fun BookingPhotographerHeader(photographer: com.luminastudios.app.data.Photographer) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp),
        color = CardSurface,
        shape = RoundedCornerShape(24.dp),
        border = BorderStroke(1.dp, BorderColor)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = photographer.imageUrl,
                contentDescription = null,
                modifier = Modifier
                    .size(60.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )
            Spacer(Modifier.width(16.dp))
            Column {
                Text(photographer.name, color = WarmCream, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge)
                Text(photographer.specialty, color = MutedText, style = MaterialTheme.typography.bodyMedium)
            }
            Spacer(Modifier.weight(1f))
            Surface(
                color = GoldAmber.copy(alpha = 0.1f),
                shape = RoundedCornerShape(8.dp)
            ) {
                Row(modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Star, null, tint = GoldAmber, modifier = Modifier.size(14.dp))
                    Spacer(Modifier.width(4.dp))
                    Text(photographer.rating.toString(), color = GoldAmber, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun StepSelectPhotographer(
    selected: com.luminastudios.app.data.Photographer?,
    onSelect: (com.luminastudios.app.data.Photographer) -> Unit
) {
    Text("Choose Your Artist", style = MaterialTheme.typography.headlineSmall, color = WarmCream, fontWeight = FontWeight.Bold)
    Text("Select the professional that best fits your vision", color = MutedText, style = MaterialTheme.typography.bodyMedium)
    
    Spacer(Modifier.height(24.dp))
    
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        SampleData.photographers.forEach { p ->
            val isSelected = selected?.id == p.id
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onSelect(p) },
                color = if (isSelected) GoldAmber.copy(alpha = 0.1f) else MutedSurface,
                shape = RoundedCornerShape(24.dp),
                border = BorderStroke(if (isSelected) 2.dp else 1.dp, if (isSelected) GoldAmber else BorderColor)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    AsyncImage(
                        model = p.imageUrl,
                        contentDescription = null,
                        modifier = Modifier.size(64.dp).clip(RoundedCornerShape(16.dp)),
                        contentScale = ContentScale.Crop
                    )
                    Spacer(Modifier.width(16.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(p.name, color = WarmCream, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                        Text(p.specialty, color = MutedText, style = MaterialTheme.typography.bodySmall)
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Star, null, tint = GoldAmber, modifier = Modifier.size(12.dp))
                            Spacer(Modifier.width(4.dp))
                            Text(p.rating.toString(), color = GoldAmber, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                        }
                    }
                    if (isSelected) {
                        Icon(Icons.Default.Check, null, tint = GoldAmber)
                    }
                }
            }
        }
    }
}

@Composable
fun StepSessionDetails(
    packageName: String?,
    selectedType: com.luminastudios.app.data.SessionType,
    onTypeChange: (com.luminastudios.app.data.SessionType) -> Unit,
    selectedLocation: String,
    onLocationChange: (String) -> Unit,
    hours: Int,
    onHoursChange: (Int) -> Unit
) {
    if (packageName != null) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp),
            color = GoldAmber.copy(alpha = 0.1f),
            shape = RoundedCornerShape(16.dp),
            border = BorderStroke(1.dp, GoldAmber.copy(alpha = 0.3f))
        ) {
            Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Star, contentDescription = null, tint = GoldAmber, modifier = Modifier.size(20.dp))
                Spacer(Modifier.width(12.dp))
                Column {
                    Text("Pre-selected Package", color = GoldAmber, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                    Text(packageName, color = WarmCream, fontWeight = FontWeight.Medium)
                }
            }
        }
    }

    Text("Session Type", style = MaterialTheme.typography.titleLarge, color = WarmCream, fontWeight = FontWeight.Bold)
    Spacer(Modifier.height(16.dp))
    
    com.luminastudios.app.data.SessionType.entries.forEach { type ->
        val isSelected = selectedType == type
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp)
                .clickable { onTypeChange(type) },
            color = if (isSelected) GoldAmber.copy(alpha = 0.05f) else Color.Transparent,
            shape = RoundedCornerShape(20.dp),
            border = BorderStroke(1.dp, if (isSelected) GoldAmber else BorderColor.copy(alpha = 0.5f))
        ) {
            Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(if (isSelected) GoldAmber else MutedSurface),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        when(type) {
                            com.luminastudios.app.data.SessionType.WEDDING -> "💍"
                            com.luminastudios.app.data.SessionType.PORTRAIT -> "👤"
                            com.luminastudios.app.data.SessionType.EVENT -> "🎉"
                            com.luminastudios.app.data.SessionType.COMMERCIAL -> "💼"
                            com.luminastudios.app.data.SessionType.NATURE -> "🌿"
                            com.luminastudios.app.data.SessionType.FASHION -> "👠"
                        },
                        fontSize = 20.sp
                    )
                }
                Spacer(Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(type.displayName, color = WarmCream, fontWeight = FontWeight.Bold)
                    Text("Starting KES ${"%,d".format(type.basePriceKes)}", color = MutedText, style = MaterialTheme.typography.bodySmall)
                }
                RadioButton(
                    selected = isSelected, 
                    onClick = { onTypeChange(type) }, 
                    colors = RadioButtonDefaults.colors(selectedColor = GoldAmber, unselectedColor = MutedText)
                )
            }
        }
    }

    Spacer(Modifier.height(24.dp))
    Text("Select Location", style = MaterialTheme.typography.titleLarge, color = WarmCream, fontWeight = FontWeight.Bold)
    Spacer(Modifier.height(12.dp))
    
    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        items(SampleData.kenyanLocations) { loc ->
            FilterChip(
                selected = selectedLocation == loc,
                onClick = { onLocationChange(loc) },
                label = { Text(loc) },
                shape = RoundedCornerShape(12.dp),
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = GoldAmber,
                    selectedLabelColor = DeepCharcoal,
                    containerColor = MutedSurface,
                    labelColor = MutedText
                ),
                border = FilterChipDefaults.filterChipBorder(borderColor = BorderColor, enabled = true, selected = selectedLocation == loc)
            )
        }
    }

    Spacer(Modifier.height(24.dp))
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Bottom) {
        Text("Duration", style = MaterialTheme.typography.titleLarge, color = WarmCream, fontWeight = FontWeight.Bold)
        Text("$hours Hours", color = GoldAmber, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
    }
    Slider(
        value = hours.toFloat(),
        onValueChange = { onHoursChange(it.toInt()) },
        valueRange = 2f..12f,
        steps = 9,
        colors = SliderDefaults.colors(thumbColor = GoldAmber, activeTrackColor = GoldAmber, inactiveTrackColor = BorderColor)
    )
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StepSchedule(datePickerState: DatePickerState) {
    Text("Choose a Date", style = MaterialTheme.typography.titleLarge, color = WarmCream)
    Spacer(Modifier.height(16.dp))
    
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = CardSurface,
        shape = RoundedCornerShape(24.dp),
        border = BorderStroke(1.dp, BorderColor)
    ) {
        DatePicker(
            state = datePickerState,
            colors = DatePickerDefaults.colors(
                containerColor = Color.Transparent,
                titleContentColor = GoldAmber,
                headlineContentColor = WarmCream,
                weekdayContentColor = MutedText,
                subheadContentColor = MutedText,
                yearContentColor = MutedText,
                currentYearContentColor = GoldAmber,
                selectedYearContentColor = DeepCharcoal,
                selectedYearContainerColor = GoldAmber,
                dayContentColor = WarmCream,
                disabledDayContentColor = MutedText.copy(alpha = 0.3f),
                selectedDayContentColor = DeepCharcoal,
                selectedDayContainerColor = GoldAmber,
                todayContentColor = GoldAmber
            ),
            showModeToggle = false
        )
    }
    
    Spacer(Modifier.height(24.dp))
    Text("Preferred Time", style = MaterialTheme.typography.titleLarge, color = WarmCream)
    Spacer(Modifier.height(12.dp))
    
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        listOf("Morning (8AM - 12PM)", "Afternoon (1PM - 5PM)", "Evening (6PM - 9PM)").forEach { time ->
            Surface(
                modifier = Modifier.weight(1f).height(80.dp).clickable { },
                color = MutedSurface,
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, BorderColor)
            ) {
                Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(8.dp)) {
                    Text(time, color = WarmCream, style = MaterialTheme.typography.bodySmall, textAlign = androidx.compose.ui.text.style.TextAlign.Center)
                }
            }
        }
    }
}

@Composable
fun StepPayment(
    total: Long,
    subtotal: Long,
    fee: Long,
    sessionType: String,
    location: String,
    dateMillis: Long?,
    selectedPayment: String,
    onPaymentChange: (String) -> Unit
) {
    val dateText = dateMillis?.let { 
        SimpleDateFormat("EEE, MMM dd, yyyy", Locale.getDefault()).format(Date(it))
    } ?: "Not selected"

    Text("Review Order", style = MaterialTheme.typography.titleLarge, color = WarmCream)
    Spacer(Modifier.height(16.dp))
    
    Surface(
        color = CardSurface,
        shape = RoundedCornerShape(24.dp),
        border = BorderStroke(1.dp, BorderColor)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            SummaryRow("Session", sessionType)
            SummaryRow("Location", "$location, Kenya")
            SummaryRow("Date", dateText)
            
            HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp), color = BorderColor)
            
            SummaryRow("Subtotal", "KES ${"%,d".format(subtotal)}")
            SummaryRow("Platform Fee (5%)", "KES ${"%,d".format(fee)}")
            
            Spacer(Modifier.height(12.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Total Amount", color = WarmCream, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge)
                Text("KES ${"%,d".format(total)}", color = GoldAmber, fontWeight = FontWeight.ExtraBold, style = MaterialTheme.typography.titleLarge)
            }
        }
    }

    Spacer(Modifier.height(32.dp))
    Text("Payment Method", style = MaterialTheme.typography.titleLarge, color = WarmCream)
    Spacer(Modifier.height(16.dp))
    
    val payments = listOf(
        Triple("M-Pesa", "Mobile Money", Icons.Default.Send),
        Triple("Airtel Money", "Mobile Money", Icons.Default.Send),
        Triple("Card", "Visa / Mastercard", Icons.Default.Lock),
        Triple("Bank Transfer", "Equity / KCB / Coop", Icons.Default.Send)
    )

    payments.forEach { (name, desc, icon) ->
        val isSelected = selectedPayment == name
        val accentColor = when(name) {
            "M-Pesa" -> Color(0xFF00A651)
            "Airtel Money" -> Color(0xFFFF0000)
            else -> GoldAmber
        }
        
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp)
                .clickable { onPaymentChange(name) },
            color = if (isSelected) accentColor.copy(alpha = 0.1f) else MutedSurface,
            shape = RoundedCornerShape(16.dp),
            border = BorderStroke(1.dp, if (isSelected) accentColor else BorderColor)
        ) {
            Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(icon, contentDescription = null, tint = if (isSelected) accentColor else MutedText)
                Spacer(Modifier.width(16.dp))
                Column {
                    Text(name, color = WarmCream, fontWeight = FontWeight.Bold)
                    Text(desc, color = MutedText, style = MaterialTheme.typography.bodySmall)
                }
                Spacer(Modifier.weight(1f))
                if (isSelected) {
                    Icon(Icons.Default.Notifications, contentDescription = null, tint = accentColor)
                }
            }
        }
    }
}

@Composable
fun SummaryRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, color = MutedText, style = MaterialTheme.typography.bodyMedium)
        Text(value, color = WarmCream, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
    }
}
