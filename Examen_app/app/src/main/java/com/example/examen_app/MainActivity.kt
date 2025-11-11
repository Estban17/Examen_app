package com.example.examen_app

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.example.examen_app.ui.theme.Examen_appTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Examen_appTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // Gestor de navegación simple
                    var currentScreen by remember { mutableStateOf("login") }
                    val context = LocalContext.current

                    Box(modifier = Modifier.padding(innerPadding)) {
                        when (currentScreen) {
                            "login" -> LoginScreen(
                                onNavigateToSignup = { currentScreen = "signup" },
                                onLoginSuccess = {
                                    Toast.makeText(context, "Login Exitoso", Toast.LENGTH_SHORT).show()
                                }
                            )
                            "signup" -> SignupScreen(
                                onNavigateBack = { currentScreen = "login" },
                                onSignupSuccess = {
                                    Toast.makeText(context, "Registro Exitoso", Toast.LENGTH_SHORT).show()
                                    currentScreen = "login" // Volver al login tras registro
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}