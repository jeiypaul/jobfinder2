package com.example.jobfinder.models

import androidx.lifecycle.ViewModel
import com.example.jobfinder.data.UserProfile
import com.example.jobfinder.data.UserProfileRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

sealed interface ProfileUiState {

    data object Idle : ProfileUiState

    data object Loading : ProfileUiState

    data class Error(
        val message: String
    ) : ProfileUiState

    data object Success : ProfileUiState
}

class ProfileViewModel(
    private val repository: UserProfileRepository =
        UserProfileRepository()
) : ViewModel() {

    private val _profile =
        MutableStateFlow<UserProfile?>(null)

    val profile: StateFlow<UserProfile?> =
        _profile.asStateFlow()

    private val _uiState =
        MutableStateFlow<ProfileUiState>(
            ProfileUiState.Idle
        )

    val uiState: StateFlow<ProfileUiState> =
        _uiState.asStateFlow()

    init {
        loadProfile()
    }

    fun loadProfile() {

        _uiState.value =
            ProfileUiState.Loading

        repository.getProfile(

            onSuccess = { profile ->

                _profile.value = profile

                _uiState.value =
                    ProfileUiState.Success
            },

            onError = { message ->

                _uiState.value =
                    ProfileUiState.Error(message)
            }
        )
    }

    fun updateProfile(
        name: String,
        email: String,
        phone: String,
        bio: String
    ) {

        val currentProfile =
            _profile.value

        val updatedProfile =
            UserProfile(
                name = name.trim(),
                email = email.trim(),
                phone = phone.trim(),
                bio = bio.trim(),
                role = currentProfile?.role ?: "JOB_SEEKER",
                profileImageUrl =
                    currentProfile?.profileImageUrl ?: ""
            )

        _uiState.value =
            ProfileUiState.Loading

        repository.updateProfile(

            profile = updatedProfile,

            onSuccess = {

                _profile.value =
                    updatedProfile

                _uiState.value =
                    ProfileUiState.Success
            },

            onError = { message ->

                _uiState.value =
                    ProfileUiState.Error(message)
            }
        )
    }
}