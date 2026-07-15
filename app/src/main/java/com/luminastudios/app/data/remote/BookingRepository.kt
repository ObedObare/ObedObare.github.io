package com.luminastudios.app.data.remote

import io.github.jan.supabase.postgrest.postgrest
import kotlinx.serialization.Serializable

@Serializable
data class RemoteBooking(
    val id: Int? = null,
    val user_id: String,
    val client_name: String,
    val service_type: String,
    val location: String,
    val date: String
)

class BookingRepository {
    private val client = SupabaseConfig.client

    suspend fun saveBooking(booking: RemoteBooking) {
        client.postgrest["bookings"].insert(booking)
    }

    suspend fun getBookings(): List<RemoteBooking> {
        return client.postgrest["bookings"].select().decodeList<RemoteBooking>()
    }
}
