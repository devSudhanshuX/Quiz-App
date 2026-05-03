package com.example.quizappsjetpackcompose.presentation.auth

import androidx.lifecycle.ViewModel
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.UserProfileChangeRequest
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class AuthViewModel : ViewModel() {

    private val isFirebaseConfigured = runCatching {
        FirebaseApp.getInstance()
    }.isSuccess

    private val auth: FirebaseAuth? = runCatching {
        FirebaseAuth.getInstance()
    }.getOrNull()

    private val firestore: FirebaseFirestore? = runCatching {
        FirebaseFirestore.getInstance()
    }.getOrNull()

    private val _authState = MutableStateFlow(
        AuthState(
            isAuthenticated = false,
            isFirebaseConfigured = isFirebaseConfigured,
        )
    )
    val authState: StateFlow<AuthState> = _authState.asStateFlow()

    init {
        auth?.signOut()

        if (auth == null) {
            _authState.update {
                it.copy(
                    isFirebaseConfigured = false,
                    errorMessage = "Firebase is not configured yet. Add app/google-services.json and rebuild.",
                )
            }
        }
    }

    fun onEvent(event: AuthEvent) {
        when (event) {
            is AuthEvent.SetName -> _authState.update { it.copy(name = event.name, errorMessage = null) }
            is AuthEvent.SetEmail -> _authState.update { it.copy(email = event.email, errorMessage = null) }
            is AuthEvent.SetPassword -> _authState.update { it.copy(password = event.password, errorMessage = null) }
            AuthEvent.ToggleMode -> _authState.update {
                it.copy(
                    isSignUp = !it.isSignUp,
                    password = "",
                    errorMessage = null,
                )
            }
            AuthEvent.Submit -> submit()
            AuthEvent.SignOut -> signOut()
        }
    }

    private fun submit() {
        val state = _authState.value
        val email = state.email.trim()
        val password = state.password
        val name = state.name.trim()

        if (!state.isFirebaseConfigured || auth == null) {
            _authState.update {
                it.copy(errorMessage = "Firebase is not configured yet. Add app/google-services.json and rebuild.")
            }
            return
        }

        if (email.isBlank() || password.isBlank() || (state.isSignUp && name.isBlank())) {
            _authState.update { it.copy(errorMessage = "Please fill all required fields.") }
            return
        }

        if (password.length < 6) {
            _authState.update { it.copy(errorMessage = "Password must be at least 6 characters.") }
            return
        }

        _authState.update { it.copy(isLoading = true, errorMessage = null) }

        if (state.isSignUp) {
            auth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        val user = auth.currentUser
                        completeAuth()
                        user?.updateProfile(
                            UserProfileChangeRequest.Builder()
                                .setDisplayName(name)
                                .build()
                        )
                        saveUserDetails(uid = user?.uid.orEmpty(), name = name, email = email, isNewUser = true)
                    } else {
                        showError(task.exception?.localizedMessage ?: "Signup failed. Please try again.")
                    }
                }
        } else {
            auth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        val user = auth.currentUser
                        completeAuth()
                        saveUserDetails(
                            uid = user?.uid.orEmpty(),
                            name = user?.displayName.orEmpty(),
                            email = user?.email ?: email,
                            isNewUser = false,
                        )
                    } else {
                        showError(task.exception?.localizedMessage ?: "Login failed. Please check your details.")
                    }
                }
        }
    }

    private fun saveUserDetails(uid: String, name: String, email: String, isNewUser: Boolean) {
        if (uid.isBlank()) {
            return
        }

        val profile = mutableMapOf<String, Any>(
            "uid" to uid,
            "email" to email,
            "lastLoginAt" to FieldValue.serverTimestamp(),
        )

        if (name.isNotBlank()) {
            profile["name"] = name
        }
        if (isNewUser) {
            profile["createdAt"] = FieldValue.serverTimestamp()
        }

        firestore?.collection("users")
            ?.document(uid)
            ?.set(profile, SetOptions.merge())
    }

    private fun completeAuth() {
        _authState.update {
            it.copy(
                isLoading = false,
                isAuthenticated = true,
                password = "",
                errorMessage = null,
            )
        }
    }

    private fun showError(message: String) {
        _authState.update {
            it.copy(
                isLoading = false,
                errorMessage = message,
            )
        }
    }

    private fun signOut() {
        auth?.signOut()
        _authState.update {
            AuthState(
                email = it.email,
                isFirebaseConfigured = it.isFirebaseConfigured,
                isAuthenticated = false,
            )
        }
    }
}
