package com.cyberguard.app.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
@Composable
fun PasswordScreen() {
    var pass by remember { mutableStateOf("") }
    var show by remember { mutableStateOf(false) }
    var gen by remember { mutableStateOf("") }

    fun score(p: String): Int {
        var s = 0
        if (p.length >= 8) s += 20
        if (p.length >= 14) s += 20 else if (p.length >= 12) s += 10
        if (p.any { it.isUpperCase() }) s += 12
        if (p.any { it.isLowerCase() }) s += 12
        if (p.any { it.isDigit() }) s += 12
        if (p.any { !it.isLetterOrDigit() }) s += 14
        if (listOf("123456","password","qwerty","kenya").contains(p.lowercase())) s = 5
        return s.coerceIn(0,100)
    }
    val sc = score(pass)
    val label = if (pass.isEmpty()) "Enter a password above" else if (sc >= 80) "💪 STRONG" else if (sc >= 50) "😐 MEDIUM" else "🔴 WEAK"

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("🔑 Password Checker", style = MaterialTheme.typography.headlineSmall)
        Text("Checked 100% on your phone. Never sent anywhere.")
        Spacer(Modifier.height(14.dp))
        OutlinedTextField(value = pass, onValueChange = { pass = it }, label = { Text("Type a password...") }, visualTransformation = if (show) VisualTransformation.None else PasswordVisualTransformation(), modifier = Modifier.fillMaxWidth())
        Row { Checkbox(checked = show, onCheckedChange = { show = it }); Text("Show password") }
        Text("$label - $sc/100")
        LinearProgressIndicator(progress = { sc / 100f }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(16.dp))
        Text("🎲 Generate Strong Password", style = MaterialTheme.typography.titleMedium)
        OutlinedTextField(value = gen, onValueChange = {}, readOnly = true, label = { Text("Generated password") }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))
        Button(onClick = {
            val chars = "ABCDEFGHJKLMNPQRSTUVWXYZabcdefghijkmnopqrstuvwxyz23456789!@#$%&*"
            gen = (1..16).map { chars.random() }.joinToString("")
        }, modifier = Modifier.fillMaxWidth()) { Text("Generate") }
        Text("Use 14+ chars, UPPER + lower + numbers + symbols. Never reuse.", style = MaterialTheme.typography.bodySmall)
    }
}