package com.example.jobfinder.data

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class JobRepository(
    private val auth: FirebaseAuth =
        FirebaseAuth.getInstance(),
    private val firestore: FirebaseFirestore =
        FirebaseFirestore.getInstance()
) {

    fun getJobs(
        onSuccess: (List<Job>) -> Unit,
        onError: (String) -> Unit
    ) {
        firestore
            .collection("jobs")
            .get()
            .addOnSuccessListener { snapshot ->

                val jobs =
                    snapshot.documents
                        .mapNotNull {
                            it.toObject(Job::class.java)
                        }
                        .sortedByDescending {
                            it.createdAt
                        }

                onSuccess(jobs)
            }
            .addOnFailureListener { exception ->
                onError(
                    exception.message
                        ?: "Failed to load jobs."
                )
            }
    }

    fun getJobById(
        jobId: Int,
        onSuccess: (Job?) -> Unit,
        onError: (String) -> Unit
    ) {
        firestore
            .collection("jobs")
            .document(jobId.toString())
            .get()
            .addOnSuccessListener { document ->

                if (!document.exists()) {
                    onSuccess(null)
                    return@addOnSuccessListener
                }

                val job =
                    document.toObject(Job::class.java)

                onSuccess(job)
            }
            .addOnFailureListener { exception ->
                onError(
                    exception.message
                        ?: "Failed to load job details."
                )
            }
    }

    fun addJob(
        title: String,
        company: String,
        location: String,
        description: String,
        onSuccess: (Job) -> Unit,
        onError: (String) -> Unit
    ) {
        val user = auth.currentUser

        if (user == null) {
            onError("You must be logged in.")
            return
        }

        val jobId =
            (System.currentTimeMillis() % Int.MAX_VALUE)
                .toInt()

        val job = Job(
            id = jobId,
            title = title.trim(),
            company = company.trim(),
            location = location.trim(),
            description = description.trim(),
            employerId = user.uid,
            createdAt = System.currentTimeMillis()
        )

        firestore
            .collection("jobs")
            .document(jobId.toString())
            .set(job)
            .addOnSuccessListener {
                onSuccess(job)
            }
            .addOnFailureListener { exception ->
                onError(
                    exception.message
                        ?: "Failed to publish job."
                )
            }
    }

    fun updateJob(
        job: Job,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        val user = auth.currentUser

        if (user == null) {
            onError("You must be logged in.")
            return
        }

        firestore
            .collection("jobs")
            .document(job.id.toString())
            .get()
            .addOnSuccessListener { document ->

                val existing =
                    document.toObject(Job::class.java)

                if (existing?.employerId != user.uid) {
                    onError(
                        "You can only edit your own jobs."
                    )
                    return@addOnSuccessListener
                }

                document.reference
                    .set(job.copy(
                        employerId = user.uid
                    ))
                    .addOnSuccessListener {
                        onSuccess()
                    }
                    .addOnFailureListener { exception ->
                        onError(
                            exception.message
                                ?: "Failed to update job."
                        )
                    }
            }
            .addOnFailureListener { exception ->
                onError(
                    exception.message
                        ?: "Failed to find job."
                )
            }
    }

    fun deleteJob(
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
            .collection("jobs")
            .document(jobId.toString())
            .get()
            .addOnSuccessListener { document ->

                val job =
                    document.toObject(Job::class.java)

                if (job?.employerId != user.uid) {
                    onError(
                        "You can only delete your own jobs."
                    )
                    return@addOnSuccessListener
                }

                document.reference
                    .delete()
                    .addOnSuccessListener {
                        onSuccess()
                    }
                    .addOnFailureListener { exception ->
                        onError(
                            exception.message
                                ?: "Failed to delete job."
                        )
                    }
            }
            .addOnFailureListener { exception ->
                onError(
                    exception.message
                        ?: "Failed to find job."
                )
            }
    }

    fun getMyJobs(
        onSuccess: (List<Job>) -> Unit,
        onError: (String) -> Unit
    ) {
        val user = auth.currentUser

        if (user == null) {
            onError("You must be logged in.")
            return
        }

        firestore
            .collection("jobs")
            .whereEqualTo(
                "employerId",
                user.uid
            )
            .get()
            .addOnSuccessListener { snapshot ->

                val jobs =
                    snapshot.documents
                        .mapNotNull {
                            it.toObject(Job::class.java)
                        }
                        .sortedByDescending {
                            it.createdAt
                        }

                onSuccess(jobs)
            }
            .addOnFailureListener { exception ->
                onError(
                    exception.message
                        ?: "Unable to load your jobs."
                )
            }
    }
}