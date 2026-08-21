package com.example.jobfinder.data

data class UserProfile(
    val uid: String = "",
    val fullName: String = "",
    val name: String ="",
    val email: String = "",
    val phone: String = "",
    val bio: String = "",
    val role: String = UserRole.JOB_SEEKER,
    val profileImageUrl: String = ""
)
