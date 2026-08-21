package com.example.jobfinder.models

import androidx.lifecycle.ViewModel
import com.example.jobfinder.data.Job
import com.example.jobfinder.data.JobRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

sealed interface JobUiState {
    data object Idle : JobUiState
    data object Loading : JobUiState
    data object Success : JobUiState

    data class Error(
        val message: String
    ) : JobUiState
}

class JobViewModel(
    private val repository: JobRepository =
        JobRepository()
) : ViewModel() {

    private val _jobs =
        MutableStateFlow<List<Job>>(emptyList())

    val jobs: StateFlow<List<Job>> =
        _jobs.asStateFlow()

    private val _selectedJob =
        MutableStateFlow<Job?>(null)

    val selectedJob: StateFlow<Job?> =
        _selectedJob.asStateFlow()

    private val _uiState =
        MutableStateFlow<JobUiState>(
            JobUiState.Idle
        )

    val uiState: StateFlow<JobUiState> =
        _uiState.asStateFlow()

    init {
        loadJobs()
    }

    fun loadJobs() {
        _uiState.value = JobUiState.Loading

        repository.getJobs(
            onSuccess = {
                _jobs.value = it
                _uiState.value = JobUiState.Success
            },
            onError = {
                _uiState.value =
                    JobUiState.Error(it)
            }
        )
    }

    fun selectJob(job: Job) {
        _selectedJob.value = job
    }

    fun loadJobById(jobId: Int) {
        _uiState.value = JobUiState.Loading

        repository.getJobById(
            jobId = jobId,

            onSuccess = { job ->
                _selectedJob.value = job
                _uiState.value = JobUiState.Success
            },

            onError = {
                _selectedJob.value = null
                _uiState.value =
                    JobUiState.Error(it)
            }
        )
    }

    fun addJob(
        title: String,
        company: String,
        location: String,
        description: String,
        onSuccess: () -> Unit = {}
    ) {
        when {
            title.isBlank() -> {
                showError("Please enter the job title.")
                return
            }

            company.isBlank() -> {
                showError("Please enter the company name.")
                return
            }

            location.isBlank() -> {
                showError("Please enter the job location.")
                return
            }

            description.isBlank() -> {
                showError("Please enter the job description.")
                return
            }
        }

        _uiState.value = JobUiState.Loading

        repository.addJob(
            title = title,
            company = company,
            location = location,
            description = description,

            onSuccess = { newJob ->

                _jobs.value =
                    listOf(newJob) + _jobs.value

                _selectedJob.value = newJob

                _uiState.value =
                    JobUiState.Success

                onSuccess()
            },

            onError = {
                _uiState.value =
                    JobUiState.Error(it)
            }
        )
    }

    fun updateJob(
        job: Job,
        onSuccess: () -> Unit = {}
    ) {
        _uiState.value = JobUiState.Loading

        repository.updateJob(
            job = job,

            onSuccess = {

                _jobs.value =
                    _jobs.value.map {
                        if (it.id == job.id)
                            job
                        else
                            it
                    }

                if (_selectedJob.value?.id == job.id) {
                    _selectedJob.value = job
                }

                _uiState.value =
                    JobUiState.Success

                onSuccess()
            },

            onError = {
                _uiState.value =
                    JobUiState.Error(it)
            }
        )
    }

    fun deleteJob(
        jobId: Int,
        onSuccess: () -> Unit = {}
    ) {
        _uiState.value = JobUiState.Loading

        repository.deleteJob(
            jobId = jobId,

            onSuccess = {

                _jobs.value =
                    _jobs.value.filter {
                        it.id != jobId
                    }

                if (_selectedJob.value?.id == jobId) {
                    _selectedJob.value = null
                }

                _uiState.value =
                    JobUiState.Success

                onSuccess()
            },

            onError = {
                _uiState.value =
                    JobUiState.Error(it)
            }
        )
    }

    fun loadMyJobs() {
        _uiState.value = JobUiState.Loading

        repository.getMyJobs(
            onSuccess = {
                _jobs.value = it
                _uiState.value = JobUiState.Success
            },
            onError = {
                _uiState.value =
                    JobUiState.Error(it)
            }
        )
    }

    fun clearSelectedJob() {
        _selectedJob.value = null
    }

    fun clearState() {
        _uiState.value = JobUiState.Idle
    }

    private fun showError(message: String) {
        _uiState.value =
            JobUiState.Error(message)
    }
}