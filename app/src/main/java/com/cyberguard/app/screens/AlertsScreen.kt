package com.cyberguard.app.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AlertsScreen() {
    var c1 by remember { mutableStateOf(false) }
    var c2 by remember { mutableStateOf(false) }
    var c3 by remember { mutableStateOf(false) }
    var c4 by remember { mutableStateOf(false) }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp)) {
        Text("🚨 Threat Alerts", style = MaterialTheme.typography.headlineSmall)
        Text("Live scams happening in Kenya right now.")
        Spacer(Modifier.height(12.dp))
        Card(Modifier.fillMaxWidth()) { Column(Modifier.padding(16.dp)) {
            Text("🔴 Fake M-Pesa Reversal Scam - HIGH"); Text("Scammer sends fake SMS, asks you to reverse. Check balance in YOUR app. • Today")
            Divider(Modifier.padding(vertical = 8.dp))
            Text("🟡 Fake KRA / HELB Messages - MED"); Text("'Claim refund' links steal PIN. KRA never sends links. • Yesterday")
            Divider(Modifier.padding(vertical = 8.dp))
            Text("🟢 WhatsApp Job Scam - INFO"); Text("'Pay 5k to get UK job' = scam. Real jobs never ask you to pay. • 2 days ago")
        } }
        Spacer(Modifier.height(12.dp))
        Card(Modifier.fillMaxWidth()) { Column(Modifier.padding(16.dp)) {
            Text("✅ Daily Safety Checklist", style = MaterialTheme.typography.titleMedium)
            Row { Checkbox(c1, { c1 = it }); Text("Did NOT click unknown links today") }
            Row { Checkbox(c2, { c2 = it }); Text("Did NOT share OTP / PIN") }
            Row { Checkbox(c3, { c3 = it }); Text("Checked app permissions") }
            Row { Checkbox(c4, { c4 = it }); Text("Updated phone / apps") }
        } }
    }
}