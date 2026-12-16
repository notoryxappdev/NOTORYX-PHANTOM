package org.meshmayhem.phantom

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = darkColorScheme(background = Color(0xFF080808), surface = Color(0xFF242424), primary = Color(0xFFE8E8E8))) {
                Scaffold { padding ->
                    Column(Modifier.padding(padding).padding(24.dp)) {
                        Text("NOTORYX PHANTOM", style = MaterialTheme.typography.headlineMedium)
                        Spacer(Modifier.height(16.dp))
                        Text("Wireless diagnostics")
                        Text("Scanner not configured. No scanning is active.")
                    }
                }
            }
        }
    }
}
