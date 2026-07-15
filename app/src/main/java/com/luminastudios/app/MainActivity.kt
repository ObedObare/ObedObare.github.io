package com.luminastudios.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import android.content.Intent
import com.luminastudios.app.data.remote.SupabaseConfig
import io.github.jan.supabase.auth.handleDeeplinks
import com.luminastudios.app.ui.MainScaffold
import com.luminastudios.app.ui.theme.LuminaStudiosTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        SupabaseConfig.client.handleDeeplinks(intent)
        enableEdgeToEdge()
        setContent {
            LuminaStudiosTheme {
                MainScaffold()
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        SupabaseConfig.client.handleDeeplinks(intent)
    }
}
