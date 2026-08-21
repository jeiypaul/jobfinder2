package com.example.jobfinder.models

import androidx.lifecycle.ViewModel
import com.example.jobfinder.data.ApplicationRepository
import com.example.jobfinder.data.JobApplication
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

sealed interface ApplicationUiState {

    data object Idle : ApplicationUiState

    data object Loading : ApplicationUiState

    data class Success(
        val message: String
    ) : ApplicationUiState

    data class Error(
        val message: String
    ) : ApplicationUiState
}

class ApplicationViewModel(
    private val repository: ApplicationRepository =
        ApplicationRepository()
) : ViewModel() {

    private val _uiState =
        MutableStateFlow<ApplicationUiState>(
            ApplicationUiState.Idle
        )

    val uiState: StateFlow<ApplicationUiState> =
        _uiState.asStateFlow()

    private val _alreadyApplied =
        MutableStateFlow(false)

    val alreadyApplied: StateFlow<Boolean> =
        _alreadyApplied.asStateFlow()

    private val _myApplications =
        MutableStateFlow<List<JobApplication>>(
            emptyList()
        )

    val myApplications:
            StateFlow<List<JobApplication>> =
        _myApplications.asStateFlow()

    private val _employerApplications =
        MutableStateFlow<List<JobApplication>>(
            emptyList()
        )

    val employerApplications:
            StateFlow<List<JobApplication>> =
        _employerApplications.asStateFlow()

    fun checkApplication(jobId: Int) {
        repository.checkApplication(
            jobId = jobId,
            onResult = {
                _alreadyApplied.value = it
            },
            onError = {
                _alreadyApplied.value = false
                _uiState.value =
                    ApplicationUiState.Error(it)
            }
        )
    }

    fun submitApplication(
        jobId: Int,
        jobTitle: String,
        company: String,
        employerId: String,
        applicantName: String,
        applicantEmail: String,
        applicantPhone: String,
        coverLetter: String,
        onSuccess: () -> Unit = {}
    ) {
        when {
            applicantName.isBlank() -> {
                showError("Please enter your full name.")
                return
            }

            applicantEmail.isBlank() -> {
                showError("Please enter your email.")
                return
            }

            applicantPhone.isBlank() -> {
                showError("Please enter your mobile number.")
                return
            }

            coverLetter.isBlank() -> {
                showError("Please enter a cover letter.")
                return
            }

            _alreadyApplied.value -> {
                showError(
                    "You have already applied for this job."
                )
                return
            }
        }

        _uiState.value =
            ApplicationUiState.Loading

        repository.submitApplication(
            application = JobApplication(
                jobId = jobId,
                jobTitle = jobTitle.trim(),
                company = company.trim(),
                employerId = employerId,
                applicantName = applicantName.trim(),
                applicantEmail = applicantEmail.trim(),
                applicantPhone = applicantPhone.trim(),
                coverLetter = coverLetter.trim(),
                status = "SUBMITTED",
                createdAt = System.currentTimeMillis()
            ),

            onSuccess = {
                _alreadyApplied.value = true

                _uiState.value =
                    ApplicationUiState.Success(
                        "Application submitted successfully."
                    )

                onSuccess()
            },

            onError = {
                _uiState.value =
                    ApplicationUiState.Error(it)
            }
        )
    }

    fun loadMyApplications() {
        _uiState.value =
            ApplicationUiState.Loading

        repository.getMyApplications(
            onSuccess = {
                _myApplications.value = it

                _uiState.value =
                    ApplicationUiState.Success(
                        "Applications loaded."
                    )
            },
            onError = {
                _uiState.value =
                    ApplicationUiState.Error(it)
            }
        )
    }

    fun loadEmployerApplications() {
        _uiState.value =
            ApplicationUiState.Loading

        repository.getEmployerApplications(
            onSuccess = {
                _employerApplications.value = it

                _uiState.value =
                    ApplicationUiState.Success(
                        "Applications loaded."
                    )
            },
            onError = {
                _uiState.value =
                    ApplicationUiState.Error(it)
            }
        )
    }

    fun acceptApplication(
        applicationId: String
    ) {
        updateStatus(
            applicationId = applicationId,
            status = "ACCEPTED"
        )
    }

    fun rejectApplication(
        applicationId: String
    ) {
        updateStatus(
            applicationId = applicationId,
            status = "REJECTED"
        )
    }

    private fun updateStatus(
        applicationId: String,
        status: String
    ) {
        _uiState.value =
            ApplicationUiState.Loading

        repository.updateApplicationStatus(
            applicationId = applicationId,
            status = status,

            onSuccess = {
                loadEmployerApplications()
            },

            onError = {
                _uiState.value =
                    ApplicationUiState.Error(it)
            }
        )
    }

    fun withdrawApplication(
        jobId: Int,
        onSuccess: () -> Unit = {}
    ) {
        _uiState.value =
            ApplicationUiState.Loading

        repository.deleteApplication(
            jobId = jobId,

            onSuccess = {
                _alreadyApplied.value = false

                _uiState.value =
                    ApplicationUiState.Success(
                        "Application withdrawn successfully."
                    )

                onSuccess()
            },

            onError = {
                _uiState.value =
                    ApplicationUiState.Error(it)
            }
        )
    }

    fun clearState() {
        _uiState.value =
            ApplicationUiState.Idle
    }

    private fun showError(message: String) {
        _uiState.value =
            ApplicationUiState.Error(message)
    }
}