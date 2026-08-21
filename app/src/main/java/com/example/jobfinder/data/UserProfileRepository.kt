package com.example.jobfinder.data

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class UserProfileRepository(
    private val auth: FirebaseAuth = FirebaseAuth.getInstance(),
    private val firestore: FirebaseFirestore =
        FirebaseFirestore.getInstance()
) {

    companion object {
        private const val USERS_COLLECTION = "users"
    }

    fun getProfile(
        onSuccess: (UserProfile) -> Unit,
        onError: (String) -> Unit
    ) {
        val user = auth.currentUser

        if (user == null) {
            onError("No authenticated user found.")
            return
        }

        firestore
            .collection(USERS_COLLECTION)
            .document(user.uid)
            .get()
            .addOnSuccessListener { document ->

                if (document.exists()) {

                    val profile = document.toObject(
                        UserProfile::class.java
                    )

                    if (profile != null) {
                        onSuccess(profile)
                    } else {
                        onError("Unable to read profile.")
                    }

                } else {
                    onError("Profile not found.")
                }
            }
            .addOnFailureListener { exception ->
                onError(
                    exception.message
                        ?: "Failed to load profile."
                )
            }
    }

    fun updateProfile(
        profile: UserProfile,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        val user = auth.currentUser

        if (user == null) {
            onError("No authenticated user found.")
            return
        }

        firestore
            .collection(USERS_COLLECTION)
            .document(user.uid)
            .set(profile)
            .addOnSuccessListener {
                onSuccess()
            }
            .addOnFailureListener { exception ->
                onError(
                    exception.message
                        ?: "Failed to save profile."
                )
            }
    }
}