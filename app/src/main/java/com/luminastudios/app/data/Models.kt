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
    val yearsExperience: Int = 5,
    val bio: String = "Passionate photographer capturing life's most precious moments.",
    val equipment: List<String> = listOf("Canon EOS R5", "24-70mm f/2.8", "85mm f/1.2"),
    val portfolioPreview: List<String> = emptyList()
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
    val paymentMethod: PaymentMethod,
    val transactionId: String = "TXN-${System.currentTimeMillis() % 1000000}",
    val timestamp: Long = System.currentTimeMillis()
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

data class FeaturedEvent(
    val id: Int,
    val title: String,
    val subtitle: String,
    val label: String,
    val priceInfo: String,
    val imageUrl: String
)

data class TrendingStyle(
    val id: Int,
    val name: String,
    val imageUrl: String,
    val photographerCount: Int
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
        Photographer(
            1, "Abby", "Wedding & Editorial", "Westlands, Nairobi", "Nairobi", 4.9, 128, 35_000, 
            "https://images.unsplash.com/photo-1531746020798-e6953c6e8e04?w=400&h=500&fit=crop",
            bio = "International award-winning wedding photographer with an editorial eye for detail.",
            equipment = listOf("Sony A7R IV", "35mm f/1.4 GM", "50mm f/1.2 GM"),
            portfolioPreview = listOf(
                "https://images.unsplash.com/photo-1519741497674-611481863552?w=300&h=300&fit=crop",
                "https://images.unsplash.com/photo-1511285560929-80b456fea0bc?w=300&h=300&fit=crop",
                "https://images.unsplash.com/photo-1522673607200-1648832cee98?w=300&h=300&fit=crop"
            )
        ),
        Photographer(
            2, "Mike", "Portrait & Fashion", "Old Town, Mombasa", "Mombasa", 4.8, 94, 22_000, 
            "https://images.unsplash.com/photo-1542038784456-1ea8e935640e?w=400&h=500&fit=crop",
            bio = "Fashion enthusiast capturing bold and expressive portraits that tell a unique story.",
            equipment = listOf("Nikon Z9", "85mm f/1.2", "105mm f/2.8 Macro"),
            portfolioPreview = listOf(
                "https://images.unsplash.com/photo-1509631179647-0177331693ae?w=300&h=300&fit=crop",
                "https://images.unsplash.com/photo-1524504388940-b1c1722653e1?w=300&h=300&fit=crop",
                "https://images.unsplash.com/photo-1539109132314-d49c02d722c4?w=300&h=300&fit=crop"
            )
        ),
        Photographer(
            3, "Eugene", "Nature & Wildlife", "Lakeside, Kisumu", "Kisumu", 5.0, 47, 28_500, 
            "https://images.unsplash.com/photo-1441974231531-c6227db76b6e?w=400&h=500&fit=crop",
            bio = "Wildlife explorer dedicated to showcasing the raw beauty of Kenya's diverse landscapes.",
            equipment = listOf("Canon R3", "400mm f/2.8", "600mm f/4"),
            portfolioPreview = listOf(
                "https://images.unsplash.com/photo-1547721064-362bc634f19b?w=300&h=300&fit=crop",
                "https://images.unsplash.com/photo-1470770841072-f978cf4d019e?w=300&h=300&fit=crop",
                "https://images.unsplash.com/photo-1475924156734-496f6cac6ec1?w=300&h=300&fit=crop"
            )
        ),
        Photographer(
            4, "Obed", "Corporate & Events", "Kilimani, Nairobi", "Nairobi", 4.7, 63, 26_000, 
            "https://images.unsplash.com/photo-1499951360447-b19be8fe80f5?w=400&h=500&fit=crop",
            bio = "Specializing in corporate branding and large-scale event photography with precision.",
            equipment = listOf("Fujifilm GFX 100S", "32-64mm f/4", "110mm f/2"),
            portfolioPreview = listOf(
                "https://images.unsplash.com/photo-1515187029135-18ee286d815b?w=300&h=300&fit=crop",
                "https://images.unsplash.com/photo-1505373630103-7d8f710f4f96?w=300&h=300&fit=crop",
                "https://images.unsplash.com/photo-1491438590914-bc09fcaaf77a?w=300&h=300&fit=crop"
            )
        )
    )

    val bookings = listOf(
        Booking("LK-2025-0814", 1, "Abby", "Wedding", "2025-08-14", "Karen", "Nairobi", 8, 37_750, BookingStatus.UPCOMING, PaymentMethod.MPESA),
        Booking("LK-2025-0720", 2, "Mike", "Portrait", "2025-07-20", "Mombasa Old Town", "Mombasa", 4, 23_100, BookingStatus.COMPLETED, PaymentMethod.CARD),
        Booking("LK-2025-0610", 3, "Eugene", "Nature", "2025-06-10", "Masai Mara", "Narok", 8, 57_750, BookingStatus.COMPLETED, PaymentMethod.MPESA),
        Booking("LK-2025-0512", 4, "Obed", "Corporate", "2025-05-12", "Westlands", "Nairobi", 6, 29_400, BookingStatus.CANCELLED, PaymentMethod.BANK_TRANSFER)
    )

    val kenyanLocations = listOf(
        "Nairobi CBD", "Westlands", "Karen", "Kilimani", "Lavington",
        "Mombasa Old Town", "Diani Beach", "Nyali",
        "Kisumu Lakeside", "Nakuru", "Eldoret",
        "Masai Mara", "Amboseli", "Tsavo"
    )

    val featuredEvents = listOf(
        FeaturedEvent(1, "Masai Mara Safari Sessions", "Limited spots for golden hour shoots", "FEATURED", "From KES 55,000", "https://images.unsplash.com/photo-1509023464722-18d996393ca8?w=800&h=400&fit=crop"),
        FeaturedEvent(2, "Diani Beach Wedding Expo", "Connect with award-winning photographers", "EVENT", "Early Bird KES 15,000", "https://images.unsplash.com/photo-1544124499-58912cbddaad?w=800&h=400&fit=crop"),
        FeaturedEvent(3, "Nairobi Street Editorial", "Urban fashion photography workshop", "WORKSHOP", "Entry KES 5,000", "https://images.unsplash.com/photo-1517732359359-51f709b41ef7?w=800&h=400&fit=crop")
    )

    val trendingStyles = listOf(
        TrendingStyle(1, "Afro-Futuristic", "https://images.unsplash.com/photo-1523910088395-dce257a4d5bb?w=300&h=400&fit=crop", 12),
        TrendingStyle(2, "Savannah Dusk", "https://images.unsplash.com/photo-1516026672322-bc52d61a55d5?w=300&h=400&fit=crop", 8),
        TrendingStyle(3, "Urban Swahili", "https://images.unsplash.com/photo-1520156154332-680459345203?w=300&h=400&fit=crop", 15),
        TrendingStyle(4, "Vintage Coastal", "https://images.unsplash.com/photo-1533105079780-92b9be482077?w=300&h=400&fit=crop", 10)
    )
}
