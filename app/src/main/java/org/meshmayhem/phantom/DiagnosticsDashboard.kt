package org.meshmayhem.phantom

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DiagnosticsDashboard(modifier: Modifier = Modifier) {
    Column(modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("NOTORYX PHANTOM", style = MaterialTheme.typography.headlineMedium)
        Text("LOCAL WIRELESS DIAGNOSTICS", style = MaterialTheme.typography.labelMedium)
        Card(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp)) {
                Text("Wi-Fi", style = MaterialTheme.typography.titleLarge)
                Text("Diagnostics integration pending")
            }
        }
        Card(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp)) {
                Text("Bluetooth", style = MaterialTheme.typography.titleLarge)
                Text("Adapter diagnostics integration pending")
            }
        }
        Text("No active scans. No data collected.")
    }
}
