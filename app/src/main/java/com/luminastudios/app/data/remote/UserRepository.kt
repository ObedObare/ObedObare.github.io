package com.luminastudios.app.data.remote

import android.util.Log
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.Google
import io.github.jan.supabase.auth.providers.builtin.Email
import io.github.jan.supabase.auth.providers.builtin.OTP
import io.github.jan.supabase.auth.OtpType
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put

@Serializable
data class UserProfile(
    val id: String,
    val full_name: String,
    val phone: String? = null
)

class UserRepository {
    private val client = SupabaseConfig.client
    private val TAG = "UserRepository"

    suspend fun signUp(email: String, password: String, fullName: String) {
        Log.d(TAG, "Attempting sign up for email: $email")
        try {
            // Use the redirect URL configured in SupabaseConfig
            val redirectUrl = "lumina://auth-callback"
            client.auth.signUpWith(Email, redirectUrl = redirectUrl) {
                this.email = email
                this.password = password
                data = buildJsonObject {
                    put("full_name", fullName)
                }
            }
            Log.d(TAG, "Sign up successful for email: $email")
        } catch (e: Exception) {
            Log.e(TAG, "Sign up failed: ${e.message}", e)
            
            // If rate limited, we might want to inform the user specifically
            if (e.message?.contains("rate limit", ignoreCase = true) == true) {
                throw Exception("Email rate limit reached. Please try again in a few minutes or use a different email.")
            }
            throw e
        }
    }

    suspend fun signIn(email: String, password: String) {
        Log.d(TAG, "Attempting sign in for email: $email")
        try {
            client.auth.signInWith(Email) {
                this.email = email
                this.password = password
            }
            Log.d(TAG, "Sign in successful for email: $email")
        } catch (e: Exception) {
            Log.e(TAG, "Sign in failed: ${e.message}", e)
            throw e
        }
    }

    // Alternative: Magic Link / OTP if email/password is blocked by rate limits
    suspend fun sendMagicLink(email: String) {
        Log.d(TAG, "Sending magic link to: $email")
        try {
            client.auth.signInWith(OTP) {
                this.email = email
            }
        } catch (e: Exception) {
            Log.e(TAG, "Magic link failed: ${e.message}")
            throw e
        }
    }

    suspend fun signInWithPhone(phone: String, fullName: String? = null) {
        Log.d(TAG, "Sending OTP to: $phone")
        try {
            client.auth.signInWith(OTP) {
                this.phone = phone
                createUser = true // Ensure user is created if they don't exist
                if (fullName != null) {
                    data = buildJsonObject {
                        put("full_name", fullName)
                    }
                }
            }
        } catch (e: Exception) {
            Log.e(TAG, "Phone sign in failed: ${e.message}")
            throw e
        }
    }

    suspend fun verifyPhoneOtp(phone: String, otp: String) {
        Log.d(TAG, "Verifying OTP for: $phone")
        try {
            client.auth.verifyPhoneOtp(
                type = OtpType.Phone.SMS,
                phone = phone,
                token = otp
            )
        } catch (e: Exception) {
            Log.e(TAG, "OTP verification failed: ${e.message}")
            throw e
        }
    }

    suspend fun signInWithGoogle() {
        Log.d(TAG, "Attempting Google Sign In")
        try {
            client.auth.signInWith(Google)
        } catch (e: Exception) {
            Log.e(TAG, "Google sign in failed: ${e.message}")
            throw e
        }
    }

    suspend fun signOut() {
        Log.d(TAG, "Attempting sign out")
        try {
            client.auth.signOut()
            Log.d(TAG, "Sign out successful")
        } catch (e: Exception) {
            Log.e(TAG, "Sign out failed: ${e.message}", e)
            throw e
        }
    }

    fun getCurrentUser() = client.auth.currentUserOrNull()
}
