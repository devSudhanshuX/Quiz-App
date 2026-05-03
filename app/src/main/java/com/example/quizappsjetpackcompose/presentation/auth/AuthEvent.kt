package com.example.quizappsjetpackcompose.presentation.auth

sealed class AuthEvent {
    data class SetName(val name: String) : AuthEvent()
    data class SetEmail(val email: String) : AuthEvent()
    data class SetPassword(val password: String) : AuthEvent()
    data object ToggleMode : AuthEvent()
    data object Submit : AuthEvent()
    data object SignOut : AuthEvent()
}
