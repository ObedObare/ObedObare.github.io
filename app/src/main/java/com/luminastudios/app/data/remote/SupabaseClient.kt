package com.luminastudios.app.data.remote

import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.postgrest.Postgrest
import kotlin.time.Duration.Companion.seconds

object SupabaseConfig {
    const val URL = "https://maasnqsesvahmrbshmfn.supabase.co"
    const val ANON_KEY = "sb_publishable_sllBPA5XvnAYJPvxd4Q81w_dt5EnIwW"

    val client = createSupabaseClient(
        supabaseUrl = URL,
        supabaseKey = ANON_KEY
    ) {
        requestTimeout = 30.seconds
        install(Auth) {
            scheme = "lumina"
            host = "auth-callback"
        }
        install(Postgrest)
    }
}
