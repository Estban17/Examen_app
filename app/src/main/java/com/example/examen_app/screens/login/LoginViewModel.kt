package com.example.examen_app.screens.login

import android.util.Patterns
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val emailError: String? = null,
    val passwordError: String? = null
)

class LoginViewModel : ViewModel() {

    var uiState by mutableStateOf(LoginUiState())
        private set

    fun onEmailChange(email: String) {
        uiState = uiState.copy(email = email, emailError = null)
    }

    fun onPasswordChange(password: String) {
        uiState = uiState.copy(password = password, passwordError = null)
    }

    fun validate(): Boolean {
        var isValid = true

        val emailError = if (uiState.email.isBlank()) {
            isValid = false
            "El email es requerido"
        } else if (!Patterns.EMAIL_ADDRESS.matcher(uiState.email).matches()) {
            isValid = false
            "Formato de email inválido"
        } else {
            null
        }

        val passwordError = if (uiState.password.isBlank()) {
            isValid = false
            "La contraseña es requerida"
        } else if (uiState.password.length < 6) { // <-- Modificación añadida
            isValid = false
            "La contraseña debe tener al menos 6 caracteres"
        } else {
            null
        }

        uiState = uiState.copy(
            emailError = emailError,
            passwordError = passwordError
        )

        return isValid
    }
}