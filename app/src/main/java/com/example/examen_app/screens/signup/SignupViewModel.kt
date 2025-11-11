package com.example.examen_app.screens.signup

import android.util.Patterns
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

data class SignupUiState(
    val name: String = "",
    val email: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val nameError: String? = null,
    val emailError: String? = null,
    val passwordError: String? = null,
    val confirmPasswordError: String? = null
)

class SignupViewModel : ViewModel() {

    var uiState by mutableStateOf(SignupUiState())
        private set

    fun onNameChange(name: String) {
        uiState = uiState.copy(name = name, nameError = null)
    }

    fun onEmailChange(email: String) {
        uiState = uiState.copy(email = email, emailError = null)
    }

    fun onPasswordChange(password: String) {
        uiState = uiState.copy(password = password, passwordError = null)
    }

    fun onConfirmPasswordChange(confirm: String) {
        uiState = uiState.copy(confirmPassword = confirm, confirmPasswordError = null)
    }

    fun validate(): Boolean {
        var isValid = true

        val nameRegex = Regex("^[\\p{L} ]*$")

        val nameError = if (uiState.name.isBlank()) {
            isValid = false
            "El nombre es requerido"
        } else if (!nameRegex.matches(uiState.name)) {
            isValid = false
            "El nombre solo debe contener letras y espacios"
        } else {
            null
        }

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
        } else if (uiState.password.length < 6) {
            isValid = false
            "La contraseña debe tener al menos 6 caracteres"
        }
        else {
            null
        }

        val confirmPasswordError = if (uiState.confirmPassword.isBlank()) {
            isValid = false
            "La confirmación es requerida"
        } else if (uiState.password != uiState.confirmPassword) {
            isValid = false
            "Las contraseñas no coinciden"
        } else {
            null
        }

        uiState = uiState.copy(
            nameError = nameError,
            emailError = emailError,
            passwordError = passwordError,
            confirmPasswordError = confirmPasswordError
        )

        return isValid
    }
}