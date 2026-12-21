package com.cyberguard.app.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DashboardScreen(userName: String) {
    var scanStatus by remember { mutableStateOf("") }
    Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp)) {
        Text("Welcome back, $userName 👋", style = MaterialTheme.typography.headlineSmall)
        Text("Your security at a glance. Fix red items first.", style = MaterialTheme.typography.bodyMedium)
        Spacer(Modifier.height(14.dp))
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp)) {
                Text("🛡️ Security Score: 78 - Good", style = MaterialTheme.typography.titleMedium)
                Text("Safer than 72% of users. 2 actions left to reach 95+.")
                Spacer(Modifier.height(8.dp))
                LinearProgressIndicator(progress = { 0.78f }, modifier = Modifier.fillMaxWidth())
            }
        }
        Spacer(Modifier.height(12.dp))
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp)) {
                Text("🛡️ Protection Status", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(8.dp))
                Text("🔐 Two-Factor Authentication - Gmail ON, Instagram OFF ❌ FIX")
                Text("📱 Screen Lock - PIN + Fingerprint ✅ ON")
                Text("🔄 Auto Updates - Up to date ✅ ON")
                Text("📲 App Permissions - 3 apps have SMS access ❌ FIX")
                Spacer(Modifier.height(10.dp))
                Button(onClick = { scanStatus = "Scanning..."; }) { Text("Run Quick Scan →") }
                if (scanStatus.isNotEmpty()) Text(scanStatus)
            }
        }
        Spacer(Modifier.height(12.dp))
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp)) {
                Text("⚡ Recommended Actions", style = MaterialTheme.typography.titleMedium)
                Text("• Turn on 2FA for Instagram - HIGH")
                Text("• Change reused password - MEDIUM")
            }
        }
        Spacer(Modifier.height(12.dp))
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp)) {
                Text("🕒 Recent Activity", style = MaterialTheme.typography.titleMedium)
                Text("✅ Link scanned: Safe - google.com • 2 min ago")
                Text("⚠️ Phishing link blocked - faceb00k-login.com • 1 hour ago")
            }
        }
    }
}