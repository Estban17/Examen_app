package com.example.examen_app.screens.signup

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.examen_app.R
import com.example.examen_app.screens.common.AppTextField
import com.example.examen_app.screens.common.SocialLoginButton
import com.example.examen_app.ui.theme.Examen_appTheme
import com.example.examen_app.ui.theme.FacebookBlue

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SignupScreen(
    viewModel: SignupViewModel,
    onNavigateBack: () -> Unit
) {
    val uiState = viewModel.uiState

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Regresar") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Regresar"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Create your account",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 16.dp)
            )
            Text(
                text = "Signup",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Gray
            )
            Spacer(Modifier.height(32.dp))

            // Campo de Nombre
            AppTextField(
                value = uiState.name,
                onValueChange = viewModel::onNameChange,
                label = "Name",
                error = uiState.nameError,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
            )

            // Campo de Email
            AppTextField(
                value = uiState.email,
                onValueChange = viewModel::onEmailChange,
                label = "Email",
                error = uiState.emailError,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
            )

            // Campo de Contraseña
            AppTextField(
                value = uiState.password,
                onValueChange = viewModel::onPasswordChange,
                label = "Password",
                error = uiState.passwordError,
                isPassword = true
            )

            // Campo de Confirmar Contraseña
            AppTextField(
                value = uiState.confirmPassword,
                onValueChange = viewModel::onConfirmPasswordChange,
                label = "Confirm Password",
                error = uiState.confirmPasswordError,
                isPassword = true
            )

            Spacer(Modifier.height(24.dp)) // Reducido

            // Botón de Signup
            Button(
                onClick = {
                    if (viewModel.validate()) {
                        // TODO: Proceder con el registro
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Signup")
            }

            // --- SECCIÓN AÑADIDA ---

            // Divisor "Or"
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 24.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Divider(modifier = Modifier.weight(1f))
                Text(
                    text = "Or",
                    modifier = Modifier.padding(horizontal = 8.dp),
                    color = Color.Gray
                )
                Divider(modifier = Modifier.weight(1f))
            }

            // Botones sociales
            SocialLoginButton(
                text = "Login with Facebook",
                iconResId = R.drawable.ic_facebook_logo,
                tint = FacebookBlue,
                isOutlined = false,
                onClick = { /* TODO */ }
            )
            Spacer(Modifier.height(8.dp))
            SocialLoginButton(
                text = "Login with Google",
                iconResId = R.drawable.ic_google_logo,
                tint = Color.Unspecified,
                isOutlined = true,
                onClick = { /* TODO */ }
            )

            Spacer(Modifier.height(16.dp)) // Espacio al final
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SignupScreenPreview() {
    Examen_appTheme {
        SignupScreen(viewModel = viewModel(), onNavigateBack = {})
    }
}