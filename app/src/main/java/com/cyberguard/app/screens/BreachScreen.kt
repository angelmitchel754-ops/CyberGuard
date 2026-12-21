package com.cyberguard.app.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun BreachScreen() {
    var email by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("📧 Breach Checker", style = MaterialTheme.typography.headlineSmall)
        Text("Check if your email was in a data leak. Try test@test.com for demo.")
        Spacer(Modifier.height(14.dp))
        OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("you@example.com") }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(10.dp))
        Button(onClick = {
            result = if (!email.contains("@")) "⚠️ Enter a valid email."
            else if (email.contains("test") || email.contains("demo")) "⛔ BREACH FOUND - $email found in 2 breaches (Demo). Change password + turn on 2FA."
            else "✅ NO BREACH FOUND - $email not found in demo check. Still use unique password + 2FA."
        }, modifier = Modifier.fillMaxWidth()) { Text("Check Breach →") }
        Spacer(Modifier.height(12.dp))
        if (result.isNotEmpty()) Card(Modifier.fillMaxWidth()) { Text(result, modifier = Modifier.padding(16.dp)) }
        Spacer(Modifier.height(12.dp))
        Text("🔒 If Breached:\n1. Change that password everywhere\n2. Turn on 2FA\n3. Check bank / M-Pesa statements")
    }
}