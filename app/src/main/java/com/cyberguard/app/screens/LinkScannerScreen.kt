package com.cyberguard.app.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun LinkScannerScreen() {
    var url by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    var score by remember { mutableStateOf(0) }

    fun scan(u: String) {
        var s = 100; val issues = mutableListOf<String>()
        val lower = u.lowercase()
        if (u.startsWith("http://")) { s -= 20; issues.add("❌ Uses HTTP, not HTTPS") }
        if (Regex("\\d+\\.\\d+\\.\\d+\\.\\d+").containsMatchIn(u)) { s -= 35; issues.add("❌ Uses IP address - phishing trick") }
        if (lower.contains("bit.ly") || lower.contains("tinyurl")) { s -= 25; issues.add("⚠️ URL shortener hides real site") }
        if (lower.contains("faceb00k") || lower.contains("g00gle") || lower.contains("paypa1")) { s -= 40; issues.add("❌ Look-alike domain") }
        if (lower.contains("verify") || lower.contains("urgent") || lower.contains("prize")) { s -= 15; issues.add("⚠️ Urgent / prize words") }
        if (u.contains("@")) { s -= 20; issues.add("❌ Contains @") }
        score = s.coerceIn(5, 100)
        result = if (score >= 80) "✅ SAFE - Looks safe, but still be careful" else if (score >= 50) "⚠️ SUSPICIOUS - Do NOT enter password" else "⛔ DANGEROUS - Do NOT click"
        if (issues.isNotEmpty()) result += "\n" + issues.joinToString("\n")
    }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("🔗 Link Scanner", style = MaterialTheme.typography.headlineSmall)
        Text("Paste any suspicious link before you click.")
        Spacer(Modifier.height(14.dp))
        OutlinedTextField(value = url, onValueChange = { url = it }, label = { Text("https://...") }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(10.dp))
        Button(onClick = { if (url.isNotBlank()) scan(url) }, modifier = Modifier.fillMaxWidth()) { Text("Scan Link →") }
        Spacer(Modifier.height(8.dp))
        OutlinedButton(onClick = { url = "http://faceb00k-login-secure.com/verify?urgent=1"; scan(url) }, modifier = Modifier.fillMaxWidth()) { Text("Try Phishing Demo") }
        Spacer(Modifier.height(14.dp))
        if (result.isNotEmpty()) {
            Card(modifier = Modifier.fillMaxWidth()) { Column(Modifier.padding(16.dp)) { Text("Score: $score/100"); Text(result) } }
        }
        Spacer(Modifier.height(12.dp))
        Text("🚩 Red Flags:\n• faceb00k instead of facebook\n• bit.ly hiding real site\n• http:// not https://\n• Urgency: Account will close!")
    }
}