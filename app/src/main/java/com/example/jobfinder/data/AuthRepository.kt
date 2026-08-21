package com.example.jobfinder.data

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class AuthRepository(
    private val auth: FirebaseAuth =
        FirebaseAuth.getInstance(),
    private val firestore: FirebaseFirestore =
        FirebaseFirestore.getInstance()
) {

    companion object {
        private const val USERS_COLLECTION = "users"
    }

    // --------------------------------------------------
    // CURRENT USER
    // --------------------------------------------------

    fun currentUser() =
        auth.currentUser

    // --------------------------------------------------
    // REGISTER
    // --------------------------------------------------

    fun register(
        fullName: String,
        email: String,
        password: String,
        role: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {

        auth.createUserWithEmailAndPassword(
            email.trim(),
            password
        )
            .addOnSuccessListener { result ->

                val firebaseUser =
                    result.user

                if (firebaseUser == null) {
                    onError(
                        "Unable to create account."
                    )
                    return@addOnSuccessListener
                }

                val profile =
                    UserProfile(
                        uid = firebaseUser.uid,
                        fullName = fullName.trim(),
                        email = email.trim(),
                        role = role
                    )

                firestore
                    .collection(USERS_COLLECTION)
                    .document(firebaseUser.uid)
                    .set(profile)
                    .addOnSuccessListener {
                        onSuccess()
                    }
                    .addOnFailureListener { exception ->

                        onError(
                            exception.message
                                ?: "Failed to save user profile."
                        )
                    }
            }
            .addOnFailureListener { exception ->

                onError(
                    exception.message
                        ?: "Registration failed."
                )
            }
    }

    // --------------------------------------------------
    // LOGIN
    // --------------------------------------------------

    fun login(
        email: String,
        password: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {

        auth.signInWithEmailAndPassword(
            email.trim(),
            password
        )
            .addOnSuccessListener {
                onSuccess()
            }
            .addOnFailureListener { exception ->

                onError(
                    exception.message
                        ?: "Login failed."
                )
            }
    }

    // --------------------------------------------------
    // GET CURRENT USER PROFILE
    // --------------------------------------------------

    fun getCurrentUserProfile(
        onSuccess: (UserProfile) -> Unit,
        onError: (String) -> Unit
    ) {

        val user =
            auth.currentUser

        if (user == null) {
            onError(
                "No logged-in user."
            )
            return
        }

        firestore
            .collection(USERS_COLLECTION)
            .document(user.uid)
            .get()
            .addOnSuccessListener { document ->

                if (!document.exists()) {
                    onError(
                        "User profile does not exist."
                    )
                    return@addOnSuccessListener
                }

                val profile =
                    document.toObject(
                        UserProfile::class.java
                    )

                if (profile == null) {
                    onError(
                        "Unable to read user profile."
                    )
                    return@addOnSuccessListener
                }

                onSuccess(profile)
            }
            .addOnFailureListener { exception ->

                onError(
                    exception.message
                        ?: "Unable to load user profile."
                )
            }
    }

    // --------------------------------------------------
    // LOGOUT
    // --------------------------------------------------

    fun logout() {
        auth.signOut()
    }
}