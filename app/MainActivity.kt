package com.cyberguard.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.cyberguard.app.ui.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CyberGuardApp()
        }
    }
}

@Composable
fun CyberGuardApp() {
    var isLoggedIn by remember { mutableStateOf(false) }
    var userName by remember { mutableStateOf("Angel") }
    var currentScreen by remember { mutableStateOf("dashboard") }

    MaterialTheme(colorScheme = darkColorScheme(
        primary = Color(0xFF3B82F6),
        background = Color(0xFF050814),
        surface = Color(0xFF0E1428),
        onBackground = Color.White
    )) {
        if (!isLoggedIn) {
            LoginScreen(
                onLogin = { name -> userName = name; isLoggedIn = true }
            )
        } else {
            Scaffold(
                bottomBar = {
                    NavigationBar(containerColor = Color(0xFF0A0F22)) {
                        listOf(
                            "dashboard" to "🏠 Home",
                            "link" to "🔗 Link",
                            "password" to "🔑 Password",
                            "academy" to "🎓 Learn",
                            "breach" to "📧 Breach",
                            "alerts" to "🚨 Alerts"
                        ).forEach { (route, label) ->
                            NavigationBarItem(
                                selected = currentScreen == route,
                                onClick = { currentScreen = route },
                                icon = { Text(label.split(" ")[0]) },
                                label = { Text(label.split(" ")[1]) }
                            )
                        }
                    }
                }
            ) { padding ->
                Box(modifier = Modifier.padding(padding).fillMaxSize()) {
                    when (currentScreen) {
                        "dashboard" -> DashboardScreen(userName)
                        "link" -> LinkScannerScreen()
                        "password" -> PasswordScreen()
                        "academy" -> AcademyScreen()
                        "breach" -> BreachScreen()
                        "alerts" -> AlertsScreen()
                    }
                }
            }
        }
    }
}