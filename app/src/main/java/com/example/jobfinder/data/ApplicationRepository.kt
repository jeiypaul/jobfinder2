package com.example.jobfinder.data

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class ApplicationRepository(
    private val auth: FirebaseAuth =
        FirebaseAuth.getInstance(),
    private val firestore: FirebaseFirestore =
        FirebaseFirestore.getInstance()
) {

    companion object {
        private const val COLLECTION = "applications"
    }

    fun submitApplication(
        application: JobApplication,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        val user = auth.currentUser

        if (user == null) {
            onError(
                "You must be logged in to apply."
            )
            return
        }

        val document =
            firestore
                .collection(COLLECTION)
                .document()

        val savedApplication =
            application.copy(
                id = document.id,
                applicantId = user.uid
            )

        document
            .set(savedApplication)
            .addOnSuccessListener {
                onSuccess()
            }
            .addOnFailureListener { exception ->
                onError(
                    exception.message
                        ?: "Failed to submit application."
                )
            }
    }

    fun checkApplication(
        jobId: Int,
        onResult: (Boolean) -> Unit,
        onError: (String) -> Unit
    ) {
        val user = auth.currentUser

        if (user == null) {
            onError("You must be logged in.")
            return
        }

        firestore
            .collection(COLLECTION)
            .whereEqualTo("jobId", jobId)
            .whereEqualTo("applicantId", user.uid)
            .get()
            .addOnSuccessListener {
                onResult(!it.isEmpty)
            }
            .addOnFailureListener { exception ->
                onError(
                    exception.message
                        ?: "Unable to check application."
                )
            }
    }

    fun getMyApplications(
        onSuccess: (List<JobApplication>) -> Unit,
        onError: (String) -> Unit
    ) {
        val user = auth.currentUser

        if (user == null) {
            onError("You must be logged in.")
            return
        }

        firestore
            .collection("applications")
            .whereEqualTo("applicantId", user.uid)
            .get()
            .addOnSuccessListener { snapshot ->

                val applications =
                    snapshot.documents
                        .mapNotNull {
                            it.toObject(
                                JobApplication::class.java
                            )
                        }
                        .sortedByDescending {
                            it.createdAt
                        }

                onSuccess(applications)
            }
            .addOnFailureListener { exception ->
                onError(
                    exception.message
                        ?: "Unable to load applications."
                )
            }
    }

    fun getEmployerApplications(
        onSuccess: (List<JobApplication>) -> Unit,
        onError: (String) -> Unit
    ) {
        val user = auth.currentUser

        if (user == null) {
            onError("You must be logged in.")
            return
        }

        firestore
            .collection(COLLECTION)
            .whereEqualTo(
                "employerId",
                user.uid
            )
            .get()
            .addOnSuccessListener { snapshot ->

                val applications =
                    snapshot.documents
                        .mapNotNull {
                            it.toObject(
                                JobApplication::class.java
                            )
                        }
                        .sortedByDescending {
                            it.createdAt
                        }

                onSuccess(applications)
            }
            .addOnFailureListener { exception ->
                onError(
                    exception.message
                        ?: "Unable to load applications."
                )
            }
    }

    fun deleteApplication(
        jobId: Int,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        val user = auth.currentUser

        if (user == null) {
            onError("You must be logged in.")
            return
        }

        firestore
            .collection(COLLECTION)
            .whereEqualTo("jobId", jobId)
            .whereEqualTo(
                "applicantId",
                user.uid
            )
            .get()
            .addOnSuccessListener { snapshot ->

                if (snapshot.isEmpty) {
                    onError("Application not found.")
                    return@addOnSuccessListener
                }

                val batch = firestore.batch()

                snapshot.documents.forEach {
                    batch.delete(it.reference)
                }

                batch.commit()
                    .addOnSuccessListener {
                        onSuccess()
                    }
                    .addOnFailureListener { exception ->
                        onError(
                            exception.message
                                ?: "Failed to withdraw application."
                        )
                    }
            }
            .addOnFailureListener { exception ->
                onError(
                    exception.message
                        ?: "Failed to find application."
                )
            }
    }

    fun updateApplicationStatus(
        applicationId: String,
        status: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        val user = auth.currentUser

        if (user == null) {
            onError("You must be logged in.")
            return
        }

        firestore
            .collection(COLLECTION)
            .document(applicationId)
            .get()
            .addOnSuccessListener { document ->

                if (!document.exists()) {
                    onError("Application not found.")
                    return@addOnSuccessListener
                }

                val application =
                    document.toObject(
                        JobApplication::class.java
                    )

                if (application == null) {
                    onError("Invalid application.")
                    return@addOnSuccessListener
                }

                if (application.employerId != user.uid) {
                    onError(
                        "You can only update your own applications."
                    )
                    return@addOnSuccessListener
                }

                document.reference
                    .update(
                        "status",
                        status
                    )
                    .addOnSuccessListener {
                        onSuccess()
                    }
                    .addOnFailureListener { exception ->
                        onError(
                            exception.message
                                ?: "Failed to update application."
                        )
                    }
            }
            .addOnFailureListener { exception ->
                onError(
                    exception.message
                        ?: "Failed to find application."
                )
            }
    }
}