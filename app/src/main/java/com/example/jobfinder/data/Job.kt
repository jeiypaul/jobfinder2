package com.example.jobfinder.data

data class Job(
    val id: Int = 0,
    val title: String = "",
    val company: String = "",
    val location: String = "",
    val description: String = "",
    val employerId: String = "",
    val createdAt: Long = 0L
)