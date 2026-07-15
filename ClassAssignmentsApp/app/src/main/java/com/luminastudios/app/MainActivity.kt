package com.luminastudios.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.luminastudios.app.navigation.LuminaNavGraph
import com.luminastudios.app.ui.theme.LuminaStudiosTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LuminaStudiosTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    // Redevelopment: Final Integrated App (Weeks 1-11)
                    com.luminastudios.app.ui.screens.final_app.FinalIntegratedApp()
                }
            }
        }
    }
}
