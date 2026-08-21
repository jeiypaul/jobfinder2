package com.example.jobfinder.data

data class JobApplication(
    val id: String = "",
    val jobId: Int = 0,
    val jobTitle: String = "",
    val company: String = "",
    val employerId: String = "",
    val applicantId: String = "",
    val applicantName: String = "",
    val applicantEmail: String = "",
    val applicantPhone: String = "",
    val coverLetter: String = "",
    val status: String = "SUBMITTED",
    val createdAt: Long = 0L
)