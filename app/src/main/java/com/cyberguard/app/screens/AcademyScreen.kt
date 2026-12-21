package com.cyberguard.app.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AcademyScreen() {
    var lessonTitle by remember { mutableStateOf("Tap a lesson above") }
    var lessonText by remember { mutableStateOf("Choose a lesson to read it here.") }
    var quizScore by remember { mutableStateOf(0) }
    var feedback by remember { mutableStateOf("") }
    var qIndex by remember { mutableStateOf(0) }
    val quizzes = listOf(
        Triple("SMS: 'Your M-Pesa is blocked. Click bit.ly/verify-now.' What do you do?", listOf("Don't click. Go to official app","Click link quickly","Reply with PIN"), 0),
        Triple("Call: 'I'm from Safaricom, tell me the code.' What do you do?", listOf("Give code","Hang up. Never share OTP","Send PIN by SMS"), 1),
        Triple("WhatsApp: 'Pay 5,000 to get UK job.' What is this?", listOf("Real opportunity","Scam - real jobs never ask you to pay","Government program"), 1)
    )
    val lessons = listOf(
        "🎣 Spot Phishing" to "Check 3 things: SENDER - g00gle.com? LINK - hover don't click. URGENCY - 'Account closes in 1 hour!' = scam. Real companies never ask for password by link.",
        "💬 Social Engineering" to "Scammers hack PEOPLE. They pretend to be support, police, boss. 'Send me the code.' NEVER share codes. Real Safaricom / banks NEVER ask for PIN or OTP.",
        "💰 Money & Job Scams" to "Pay to get job = scam. Double crypto = scam. 'I sent extra M-Pesa, reverse it' = scam. Check balance in YOUR app, not screenshots."
    )
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp)) {
        Text("🎓 Cyber Academy", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(12.dp))
        lessons.forEach { (t, txt) -> OutlinedButton(onClick = { lessonTitle = t; lessonText = txt }, modifier = Modifier.fillMaxWidth()) { Text(t) }; Spacer(Modifier.height(6.dp)) }
        Card(Modifier.fillMaxWidth()) { Column(Modifier.padding(16.dp)) { Text(lessonTitle, style = MaterialTheme.typography.titleMedium); Text(lessonText) } }
        Spacer(Modifier.height(14.dp))
        Text("🧠 Quiz - Score: $quizScore/3", style = MaterialTheme.typography.titleMedium)
        Text(quizzes[qIndex].first)
        quizzes[qIndex].second.forEachIndexed { i, opt ->
            OutlinedButton(onClick = {
                if (i == quizzes[qIndex].third) { quizScore++; feedback = "✅ Correct! You spotted it." } else feedback = "❌ Not quite. Never click, never share codes, never pay to get a job."
            }, modifier = Modifier.fillMaxWidth()) { Text(opt) }
        }
        Text(feedback)
        Button(onClick = { qIndex = (qIndex + 1) % quizzes.size; feedback = "" }, modifier = Modifier.fillMaxWidth()) { Text("Next Question →") }
    }
}