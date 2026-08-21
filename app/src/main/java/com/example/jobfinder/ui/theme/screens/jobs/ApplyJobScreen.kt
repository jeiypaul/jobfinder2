package com.example.jobfinder.ui.theme.screens.jobs

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.jobfinder.models.ApplicationUiState
import com.example.jobfinder.models.ApplicationViewModel
import com.example.jobfinder.models.JobViewModel

private val BackgroundColor = Color(0xFFF5F7FB)
private val PrimaryBlue = Color(0xFF2563EB)
private val DarkBlue = Color(0xFF173B8F)
private val SoftBlue = Color(0xFFEAF2FF)
private val DarkText = Color(0xFF172033)
private val GrayText = Color(0xFF6B7280)
private val ErrorRed = Color(0xFFDC2626)
private val SuccessGreen = Color(0xFF168A4A)

@Composable
fun ApplyJobScreen(
    jobId: Int,
    navController: NavHostController,
    jobViewModel: JobViewModel,
    applicationViewModel: ApplicationViewModel
) {
    val selectedJob by jobViewModel.selectedJob.collectAsState()
    val applicationState by applicationViewModel.uiState.collectAsState()
    val alreadyApplied by applicationViewModel.alreadyApplied.collectAsState()

    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var coverLetter by remember { mutableStateOf("") }

    val isLoading =
        applicationState is ApplicationUiState.Loading

    LaunchedEffect(jobId) {
        if (selectedJob?.id != jobId) {
            jobViewModel.loadJobById(jobId)
        }

        applicationViewModel.checkApplication(jobId)
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(bottom = 32.dp)
    ) {

        item {
            ApplyHeader(
                title = selectedJob?.title ?: "Job Application",
                company = selectedJob?.company.orEmpty()
            )
        }

        item {
            selectedJob?.let { job ->
                JobSummaryCard(
                    title = job.title,
                    company = job.company,
                    location = job.location
                )
            }
        }

        item {
            ApplicantForm(
                name = name,
                email = email,
                phone = phone,
                coverLetter = coverLetter,
                onNameChange = {
                    name = it
                    applicationViewModel.clearState()
                },
                onEmailChange = {
                    email = it
                    applicationViewModel.clearState()
                },
                onPhoneChange = {
                    phone = it
                    applicationViewModel.clearState()
                },
                onCoverLetterChange = {
                    coverLetter = it
                    applicationViewModel.clearState()
                }
            )
        }

        item {
            ApplicationStatus(
                state = applicationState
            )
        }

        item {
            ApplicationActions(
                alreadyApplied = alreadyApplied,
                isLoading = isLoading,
                onSubmit = {

                    val job = selectedJob ?: return@ApplicationActions

                    applicationViewModel.submitApplication(
                        jobId = job.id,
                        jobTitle = job.title,
                        company = job.company,
                        employerId = job.employerId,
                        applicantName = name,
                        applicantEmail = email,
                        applicantPhone = phone,
                        coverLetter = coverLetter,
                        onSuccess = {
                            navController.popBackStack()
                        }
                    )
                },
                onCancel = {
                    navController.popBackStack()
                }
            )
        }
    }
}

@Composable
private fun ApplyHeader(
    title: String,
    company: String
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(210.dp)
            .background(
                Brush.linearGradient(
                    colors = listOf(
                        PrimaryBlue,
                        DarkBlue
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(
                    horizontal = 24.dp,
                    vertical = 24.dp
                )
        ) {

            Text(
                text = "Job Application",
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = Color.White.copy(alpha = 0.8f)
            )

            Spacer(
                modifier = Modifier.height(6.dp)
            )

            Text(
                text = title,
                fontSize = 29.sp,
                lineHeight = 34.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color.White
            )

            Spacer(
                modifier = Modifier.height(6.dp)
            )

            Text(
                text = company,
                fontSize = 15.sp,
                color = Color.White.copy(alpha = 0.9f)
            )
        }
    }
}

@Composable
private fun JobSummaryCard(
    title: String,
    company: String,
    location: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 5.dp
        )
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Box(
                    modifier = Modifier
                        .size(50.dp)
                        .clip(CircleShape)
                        .background(SoftBlue),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Work,
                        contentDescription = "Job",
                        tint = PrimaryBlue,
                        modifier = Modifier.size(27.dp)
                    )
                }

                Spacer(
                    modifier = Modifier.size(12.dp)
                )

                Column(
                    modifier = Modifier.weight(1f)
                ) {

                    Text(
                        text = "Applying for",
                        fontSize = 12.sp,
                        color = GrayText
                    )

                    Text(
                        text = title,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkText
                    )

                    Text(
                        text = company,
                        fontSize = 14.sp,
                        color = GrayText
                    )
                }
            }

            Spacer(
                modifier = Modifier.height(14.dp)
            )

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.LocationOn,
                    contentDescription = "Location",
                    tint = PrimaryBlue,
                    modifier = Modifier.size(18.dp)
                )

                Spacer(
                    modifier = Modifier.size(6.dp)
                )

                Text(
                    text = location,
                    fontSize = 14.sp,
                    color = GrayText
                )
            }
        }
    }
}

@Composable
private fun ApplicantForm(
    name: String,
    email: String,
    phone: String,
    coverLetter: String,
    onNameChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onPhoneChange: (String) -> Unit,
    onCoverLetterChange: (String) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 5.dp
        )
    ) {

        Column(
            modifier = Modifier.padding(20.dp)
        ) {

            Text(
                text = "Applicant Information",
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold,
                color = DarkText
            )

            Spacer(
                modifier = Modifier.height(5.dp)
            )

            Text(
                text = "Enter your details so the employer can contact you.",
                fontSize = 13.sp,
                color = GrayText
            )

            Spacer(
                modifier = Modifier.height(18.dp)
            )

            ApplicationField(
                value = name,
                onValueChange = onNameChange,
                label = "Full Name",
                placeholder = "Enter your full name",
                icon = Icons.Default.Person
            )

            Spacer(
                modifier = Modifier.height(12.dp)
            )

            ApplicationField(
                value = email,
                onValueChange = onEmailChange,
                label = "Email",
                placeholder = "you@example.com",
                icon = Icons.Default.Email
            )

            Spacer(
                modifier = Modifier.height(12.dp)
            )

            ApplicationField(
                value = phone,
                onValueChange = onPhoneChange,
                label = "Mobile Number",
                placeholder = "+254 700 000 000",
                icon = Icons.Default.Phone
            )

            Spacer(
                modifier = Modifier.height(12.dp)
            )

            OutlinedTextField(
                value = coverLetter,
                onValueChange = onCoverLetterChange,
                modifier = Modifier.fillMaxWidth(),
                minLines = 5,
                label = {
                    Text("Cover Letter")
                },
                placeholder = {
                    Text(
                        "Tell the employer why you are a good fit..."
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Description,
                        contentDescription = "Cover Letter"
                    )
                },
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = PrimaryBlue,
                    focusedLabelColor = PrimaryBlue,
                    cursorColor = PrimaryBlue
                )
            )
        }
    }
}

@Composable
private fun ApplicationField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier.fillMaxWidth(),
        singleLine = true,
        label = {
            Text(label)
        },
        placeholder = {
            Text(placeholder)
        },
        leadingIcon = {
            Icon(
                imageVector = icon,
                contentDescription = label
            )
        },
        shape = RoundedCornerShape(16.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = PrimaryBlue,
            focusedLabelColor = PrimaryBlue,
            cursorColor = PrimaryBlue
        )
    )
}

@Composable
private fun ApplicationStatus(
    state: ApplicationUiState
) {
    when (state) {

        is ApplicationUiState.Error -> {
            Text(
                text = state.message,
                modifier = Modifier.padding(horizontal = 20.dp),
                color = ErrorRed,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )
        }

        is ApplicationUiState.Success -> {
            Text(
                text = state.message,
                modifier = Modifier.padding(horizontal = 20.dp),
                color = SuccessGreen,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
        }

        else -> Unit
    }
}

@Composable
private fun ApplicationActions(
    alreadyApplied: Boolean,
    isLoading: Boolean,
    onSubmit: () -> Unit,
    onCancel: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
    ) {

        if (alreadyApplied) {

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = SoftBlue
                )
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Icon(
                        imageVector = Icons.Default.Work,
                        contentDescription = "Already applied",
                        tint = PrimaryBlue,
                        modifier = Modifier.size(30.dp)
                    )

                    Spacer(
                        modifier = Modifier.height(10.dp)
                    )

                    Text(
                        text = "Application already submitted",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkText
                    )

                    Spacer(
                        modifier = Modifier.height(4.dp)
                    )

                    Text(
                        text = "You have already applied for this job.",
                        fontSize = 13.sp,
                        color = GrayText
                    )
                }
            }

        } else {

            Button(
                onClick = onSubmit,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = PrimaryBlue
                ),
                enabled = !isLoading
            ) {

                if (isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp),
                        color = Color.White,
                        strokeWidth = 2.5.dp
                    )
                } else {
                    Text(
                        text = "Submit Application",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        OutlinedButton(
            onClick = onCancel,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(16.dp),
            enabled = !isLoading
        ) {
            Text(
                text = "Cancel",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun ApplyJobScreenPreview() {
    val navController = rememberNavController()

    // For preview only, the screen should normally be displayed
    // through a fake content layer rather than Firebase ViewModels.
    ApplyPreviewContent(
        navController = navController
    )
}

@Composable
private fun ApplyPreviewContent(
    navController: NavHostController
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
    ) {
        ApplyHeader(
            title = "Android Developer",
            company = "Tech Solutions"
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        JobSummaryCard(
            title = "Android Developer",
            company = "Tech Solutions",
            location = "Nairobi"
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        ApplicantForm(
            name = "",
            email = "",
            phone = "",
            coverLetter = "",
            onNameChange = {},
            onEmailChange = {},
            onPhoneChange = {},
            onCoverLetterChange = {}
        )
    }
}