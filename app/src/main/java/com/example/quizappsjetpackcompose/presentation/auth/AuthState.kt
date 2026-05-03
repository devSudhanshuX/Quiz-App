package com.example.quizappsjetpackcompose.presentation.auth

data class AuthState(
    val name: String = "",
    val email: String = "",
    val password: String = "",
    val isSignUp: Boolean = false,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val isAuthenticated: Boolean = false,
    val isFirebaseConfigured: Boolean = true,
)
