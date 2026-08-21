package com.example.jobfinder.models

import androidx.lifecycle.ViewModel
import com.example.jobfinder.data.AuthRepository
import com.example.jobfinder.data.UserRole
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

sealed interface AuthUiState {

    data object Idle : AuthUiState

    data object Loading : AuthUiState

    data class Success(
        val message: String
    ) : AuthUiState

    data class Error(
        val message: String
    ) : AuthUiState
}

class AuthViewModel(
    private val repository: AuthRepository = AuthRepository()
) : ViewModel() {

    private val _authState =
        MutableStateFlow<AuthUiState>(AuthUiState.Idle)

    val authState: StateFlow<AuthUiState> =
        _authState.asStateFlow()

    private val _userRole =
        MutableStateFlow<String?>(null)

    val userRole: StateFlow<String?> =
        _userRole.asStateFlow()

    private val _isLoggedIn =
        MutableStateFlow(false)

    val isLoggedIn: StateFlow<Boolean> =
        _isLoggedIn.asStateFlow()

    init {
        checkCurrentUser()
    }

    // --------------------------------------------------
    // CHECK CURRENT SESSION
    // --------------------------------------------------

    private fun checkCurrentUser() {

        repository.currentUser()?.let {
            _isLoggedIn.value = true
            loadUserRole()
        } ?: run {
            _isLoggedIn.value = false
            _userRole.value = null
        }
    }

    // --------------------------------------------------
    // REGISTER
    // --------------------------------------------------

    fun register(
        fullName: String,
        email: String,
        password: String,
        confirmPassword: String,
        role: String,
        onSuccess: () -> Unit
    ) {

        val cleanedName = fullName.trim()
        val cleanedEmail = email.trim()

        when {
            cleanedName.isBlank() -> {
                showError("Please enter your full name.")
                return
            }

            cleanedEmail.isBlank() -> {
                showError("Please enter your email.")
                return
            }

            !isValidRole(role) -> {
                showError("Please select an account type.")
                return
            }

            password.isBlank() -> {
                showError("Please enter a password.")
                return
            }

            password.length < 6 -> {
                showError(
                    "Password must contain at least 6 characters."
                )
                return
            }

            confirmPassword.isBlank() -> {
                showError(
                    "Please confirm your password."
                )
                return
            }

            password != confirmPassword -> {
                showError("Passwords do not match.")
                return
            }
        }

        _authState.value = AuthUiState.Loading

        repository.register(
            fullName = cleanedName,
            email = cleanedEmail,
            password = password,
            role = role,

            onSuccess = {

                _isLoggedIn.value = true
                _userRole.value = role

                _authState.value =
                    AuthUiState.Success(
                        "Account created successfully."
                    )

                onSuccess()
            },

            onError = { message ->

                _authState.value =
                    AuthUiState.Error(message)
            }
        )
    }

    // --------------------------------------------------
    // LOGIN
    // --------------------------------------------------

    fun login(
        email: String,
        password: String,
        onSuccess: () -> Unit
    ) {

        val cleanedEmail = email.trim()

        when {
            cleanedEmail.isBlank() -> {
                showError("Please enter your email.")
                return
            }

            password.isBlank() -> {
                showError("Please enter your password.")
                return
            }
        }

        _authState.value = AuthUiState.Loading

        repository.login(
            email = cleanedEmail,
            password = password,

            onSuccess = {

                _isLoggedIn.value = true

                loadUserRole(
                    onLoaded = {

                        _authState.value =
                            AuthUiState.Success(
                                "Login successful."
                            )

                        onSuccess()
                    }
                )
            },

            onError = { message ->

                _isLoggedIn.value = false
                _userRole.value = null

                _authState.value =
                    AuthUiState.Error(message)
            }
        )
    }

    // --------------------------------------------------
    // LOAD USER ROLE
    // --------------------------------------------------

    fun loadUserRole(
        onLoaded: (String) -> Unit = {}
    ) {

        if (repository.currentUser() == null) {
            _isLoggedIn.value = false
            _userRole.value = null
            return
        }

        repository.getCurrentUserProfile(

            onSuccess = { profile ->

                val role = profile.role

                if (isValidRole(role)) {

                    _isLoggedIn.value = true
                    _userRole.value = role

                    onLoaded(role)

                } else {

                    _userRole.value = null

                    _authState.value =
                        AuthUiState.Error(
                            "Your account does not have a valid role."
                        )
                }
            },

            onError = { message ->

                _userRole.value = null

                _authState.value =
                    AuthUiState.Error(message)
            }
        )
    }

    // --------------------------------------------------
    // LOGOUT
    // --------------------------------------------------

    fun logout(
        onLogout: () -> Unit
    ) {

        repository.logout()

        _isLoggedIn.value = false
        _userRole.value = null

        _authState.value =
            AuthUiState.Idle

        onLogout()
    }

    // --------------------------------------------------
    // CLEAR UI STATE
    // --------------------------------------------------

    fun clearState() {
        _authState.value =
            AuthUiState.Idle
    }

    // --------------------------------------------------
    // HELPERS
    // --------------------------------------------------

    private fun isValidRole(
        role: String
    ): Boolean {

        return role == UserRole.JOB_SEEKER ||
                role == UserRole.EMPLOYER
    }

    private fun showError(
        message: String
    ) {
        _authState.value =
            AuthUiState.Error(message)
    }
}