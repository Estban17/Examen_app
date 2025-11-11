package com.example.examen_app.screens.login

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.examen_app.R
import com.example.examen_app.screens.common.AppTextField
import com.example.examen_app.screens.common.SocialLoginButton
import com.example.examen_app.ui.theme.FacebookBlue
import com.example.examen_app.ui.theme.Examen_appTheme

@Composable
fun LoginScreen(
    viewModel: LoginViewModel,
    onNavigateToSignup: () -> Unit
) {
    val uiState = viewModel.uiState

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Login",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Welcome back!",
            style = MaterialTheme.typography.bodyMedium,
            color = Color.Gray
        )
        Spacer(Modifier.height(32.dp))

        AppTextField(
            value = uiState.email,
            onValueChange = viewModel::onEmailChange,
            label = "Email",
            error = uiState.emailError,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
        )

        AppTextField(
            value = uiState.password,
            onValueChange = viewModel::onPasswordChange,
            label = "Password",
            error = uiState.passwordError,
            isPassword = true
        )

        TextButton(
            onClick = { /* TODO: Handle Forgot Password */ }
        ) {
            Text("Forgot Password?")
        }
        Spacer(Modifier.height(16.dp))

        Button(
            onClick = {
                if (viewModel.validate()) {
                    // TODO: Proceder con el login
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Login")
        }
        Spacer(Modifier.height(16.dp))

        TextButton(onClick = onNavigateToSignup) {
            Text(
                buildAnnotatedString {
                    withStyle(style = SpanStyle(
                        color = MaterialTheme.colorScheme.onBackground,
                        fontWeight = FontWeight.Normal
                    )) {
                        append("Don't have an account? ")
                    }
                    withStyle(style = SpanStyle(
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary)
                    ) {
                        append("Signup")
                    }
                }
            )
        }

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
    }
}

@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    Examen_appTheme {
        LoginScreen(viewModel = viewModel(), onNavigateToSignup = {})
    }
}