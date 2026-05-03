package com.example.quizappsjetpackcompose.presentation.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.quizappsjetpackcompose.R
import com.example.quizappsjetpackcompose.ui.theme.Dimens

@Composable
fun AuthScreen(
    state: AuthState,
    onEvent: (AuthEvent) -> Unit,
) {
    val fieldColors = OutlinedTextFieldDefaults.colors(
        focusedTextColor = Color.White,
        unfocusedTextColor = Color.White,
        focusedBorderColor = colorResource(R.color.Splash),
        unfocusedBorderColor = Color.White.copy(alpha = 0.5f),
        focusedLabelColor = colorResource(R.color.Splash),
        unfocusedLabelColor = Color.White.copy(alpha = 0.7f),
        cursorColor = colorResource(R.color.Splash),
        focusedContainerColor = Color.Transparent,
        unfocusedContainerColor = Color.Transparent,
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(R.color.Blackish))
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 36.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Image(
            painter = painterResource(R.drawable.app_logo),
            contentDescription = "Quiz app logo",
            modifier = Modifier.size(124.dp),
        )

        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = if (state.isSignUp) "Create account" else "Welcome back",
            color = colorResource(R.color.Splash),
            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
            textAlign = TextAlign.Center,
        )

        Text(
            text = if (state.isSignUp) "Sign up to save your quiz profile" else "Login to continue your quiz",
            color = Color.White.copy(alpha = 0.75f),
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 6.dp, bottom = 22.dp),
        )

        if (state.isSignUp) {
            OutlinedTextField(
                value = state.name,
                onValueChange = { onEvent(AuthEvent.SetName(it)) },
                label = { Text("Name") },
                enabled = !state.isLoading,
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                colors = fieldColors,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
            )

            Spacer(modifier = Modifier.height(12.dp))
        }

        OutlinedTextField(
            value = state.email,
            onValueChange = { onEvent(AuthEvent.SetEmail(it)) },
            label = { Text("Email") },
            enabled = !state.isLoading,
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            colors = fieldColors,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Next,
            ),
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = state.password,
            onValueChange = { onEvent(AuthEvent.SetPassword(it)) },
            label = { Text("Password") },
            enabled = !state.isLoading,
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            colors = fieldColors,
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password,
                imeAction = ImeAction.Done,
            ),
        )

        state.errorMessage?.let { message ->
            Text(
                text = message,
                color = colorResource(R.color.Orange),
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 14.dp),
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { onEvent(AuthEvent.Submit) },
            enabled = !state.isLoading && state.isFirebaseConfigured,
            modifier = Modifier
                .fillMaxWidth()
                .height(Dimens.MediumBoxHeight),
            colors = ButtonDefaults.buttonColors(
                containerColor = colorResource(R.color.Splash),
                contentColor = colorResource(R.color.black),
                disabledContainerColor = colorResource(R.color.Splash).copy(alpha = 0.45f),
                disabledContentColor = colorResource(R.color.black).copy(alpha = 0.45f),
            ),
        ) {
            if (state.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(22.dp),
                    strokeWidth = 2.dp,
                    color = colorResource(R.color.black),
                )
            } else {
                Text(
                    text = if (state.isSignUp) "Sign Up" else "Login",
                    fontSize = Dimens.MediumTextSize,
                    fontWeight = FontWeight.SemiBold,
                )
            }
        }

        TextButton(
            onClick = { onEvent(AuthEvent.ToggleMode) },
            enabled = !state.isLoading,
            modifier = Modifier.padding(top = 8.dp),
        ) {
            Text(
                text = if (state.isSignUp) "Already have an account? Login" else "New here? Create account",
                color = colorResource(R.color.Splash),
            )
        }
    }
}
