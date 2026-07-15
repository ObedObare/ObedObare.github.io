package com.luminastudios.app.data

// Data models for Lumina Studios Kenya

data class Photographer(
    val id: Int,
    val name: String,
    val specialty: String,
    val location: String,
    val county: String,
    val rating: Double,
    val reviewCount: Int,
    val priceKes: Int,
    val imageUrl: String,
    val verified: Boolean = true,
    val yearsExperience: Int = 5
)

data class Booking(
    val id: String,
    val photographerId: Int,
    val photographerName: String,
    val sessionType: String,
    val dateIso: String,
    val locationName: String,
    val county: String,
    val durationHours: Int,
    val amountKes: Int,
    val status: BookingStatus,
    val paymentMethod: PaymentMethod
)

data class ChatMessage(
    val id: String,
    val bookingId: String,
    val senderId: String,
    val text: String,
    val timestampMs: Long,
    val isDelivered: Boolean = true
)

data class DeliverablePhoto(
    val id: String,
    val bookingId: String,
    val fileName: String,
    val url: String,
    val sizeBytes: Long,
    val isFavourite: Boolean = false,
    val isDownloaded: Boolean = false
)

data class Package(
    val name: String,
    val durationHours: Int,
    val priceKes: Int,
    val editedPhotoCount: Int,
    val isPopular: Boolean = false
)

enum class BookingStatus { UPCOMING, COMPLETED, CANCELLED, PENDING }

enum class PaymentMethod { MPESA, CARD, BANK_TRANSFER }

enum class SessionType(val displayName: String, val basePriceKes: Int) {
    WEDDING("Wedding", 35_000),
    PORTRAIT("Portrait", 18_000),
    EVENT("Event", 22_000),
    COMMERCIAL("Commercial", 28_000),
    NATURE("Nature & Wildlife", 28_500),
    FASHION("Fashion", 25_000)
}

// Sample Kenya data
object SampleData {
    val photographers = listOf(
        Photographer(1, "Kioni Mwangi", "Wedding & Editorial", "Westlands, Nairobi", "Nairobi", 4.9, 128, 35_000, "https://images.unsplash.com/photo-1531746020798-e6953c6e8e04?w=400&h=500&fit=crop"),
        Photographer(2, "Samuel Ochieng", "Portrait & Fashion", "Old Town, Mombasa", "Mombasa", 4.8, 94, 22_000, "https://images.unsplash.com/photo-1542038784456-1ea8e935640e?w=400&h=500&fit=crop"),
        Photographer(3, "Zawadi Akinyi", "Nature & Wildlife", "Lakeside, Kisumu", "Kisumu", 5.0, 47, 28_500, "https://images.unsplash.com/photo-1441974231531-c6227db76b6e?w=400&h=500&fit=crop"),
        Photographer(4, "Brian Mutua", "Corporate & Events", "Kilimani, Nairobi", "Nairobi", 4.7, 63, 26_000, "https://images.unsplash.com/photo-1499951360447-b19be8fe80f5?w=400&h=500&fit=crop")
    )

    val bookings = listOf(
        Booking("LK-2025-0814", 1, "Kioni Mwangi", "Wedding", "2025-08-14", "Karen", "Nairobi", 8, 37_750, BookingStatus.UPCOMING, PaymentMethod.MPESA),
        Booking("LK-2025-0720", 2, "Samuel Ochieng", "Portrait", "2025-07-20", "Mombasa Old Town", "Mombasa", 4, 23_100, BookingStatus.COMPLETED, PaymentMethod.CARD),
        Booking("LK-2025-0610", 3, "Zawadi Akinyi", "Nature", "2025-06-10", "Masai Mara", "Narok", 8, 57_750, BookingStatus.COMPLETED, PaymentMethod.MPESA),
        Booking("LK-2025-0512", 4, "Brian Mutua", "Corporate", "2025-05-12", "Westlands", "Nairobi", 6, 29_400, BookingStatus.CANCELLED, PaymentMethod.BANK_TRANSFER)
    )

    val kenyanLocations = listOf(
        "Nairobi CBD", "Westlands", "Karen", "Kilimani", "Lavington",
        "Mombasa Old Town", "Diani Beach", "Nyali",
        "Kisumu Lakeside", "Nakuru", "Eldoret",
        "Masai Mara", "Amboseli", "Tsavo"
    )
}
