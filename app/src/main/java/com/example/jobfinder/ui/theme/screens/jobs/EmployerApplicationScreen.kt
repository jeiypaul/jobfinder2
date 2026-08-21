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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.jobfinder.data.JobApplication
import com.example.jobfinder.models.ApplicationUiState
import com.example.jobfinder.models.ApplicationViewModel

private val Background = Color(0xFFF5F7FB)
private val PrimaryBlue = Color(0xFF2563EB)
private val SoftBlue = Color(0xFFEAF2FF)
private val DarkText = Color(0xFF172033)
private val GrayText = Color(0xFF6B7280)

private val SuccessGreen = Color(0xFF168A4A)
private val SuccessBackground = Color(0xFFEAF8F0)

private val ErrorRed = Color(0xFFDC2626)
private val ErrorBackground = Color(0xFFFEECEC)

private val PendingOrange = Color(0xFFB45309)
private val PendingBackground = Color(0xFFFFF7E6)

@Composable
fun EmployerApplicationsScreen(
    navController: NavHostController,
    applicationViewModel: ApplicationViewModel =
        viewModel()
) {
    val applications by
    applicationViewModel.employerApplications.collectAsState()

    val uiState by
    applicationViewModel.uiState.collectAsState()

    LaunchedEffect(Unit) {
        applicationViewModel.loadEmployerApplications()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
    ) {

        EmployerHeader(
            count = applications.size,
            isLoading =
                uiState is ApplicationUiState.Loading,
            onRefresh = {
                applicationViewModel
                    .loadEmployerApplications()
            }
        )

        when (val state = uiState) {

            ApplicationUiState.Loading -> {
                LoadingApplicants()
            }

            is ApplicationUiState.Error -> {
                ErrorApplicants(
                    message = state.message,
                    onRetry = {
                        applicationViewModel
                            .loadEmployerApplications()
                    }
                )
            }

            else -> {

                if (applications.isEmpty()) {
                    EmptyApplicants()
                } else {

                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement =
                            Arrangement.spacedBy(14.dp),
                        contentPadding =
                            PaddingValues(
                                start = 20.dp,
                                top = 8.dp,
                                end = 20.dp,
                                bottom = 28.dp
                            )
                    ) {

                        items(
                            items = applications,
                            key = { it.id }
                        ) { application ->

                            EmployerApplicantCard(
                                application = application,
                                onAccept = {
                                    applicationViewModel
                                        .acceptApplication(
                                            application.id
                                        )
                                },
                                onReject = {
                                    applicationViewModel
                                        .rejectApplication(
                                            application.id
                                        )
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun EmployerHeader(
    count: Int,
    isLoading: Boolean,
    onRefresh: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                horizontal = 20.dp,
                vertical = 18.dp
            ),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Column(
            modifier = Modifier.weight(1f)
        ) {

            Text(
                text = "Applicants",
                fontSize = 28.sp,
                fontWeight = FontWeight.ExtraBold,
                color = DarkText
            )

            Spacer(
                modifier = Modifier.height(4.dp)
            )

            Text(
                text = "$count applications received",
                fontSize = 14.sp,
                color = GrayText
            )
        }

        IconButton(
            onClick = onRefresh,
            enabled = !isLoading
        ) {
            Icon(
                imageVector = Icons.Default.Refresh,
                contentDescription = "Refresh applicants",
                tint = PrimaryBlue
            )
        }
    }
}

@Composable
private fun EmployerApplicantCard(
    application: JobApplication,
    onAccept: () -> Unit,
    onReject: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )
    ) {

        Column(
            modifier = Modifier.padding(18.dp)
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Box(
                    modifier = Modifier
                        .size(54.dp)
                        .clip(CircleShape)
                        .background(SoftBlue),
                    contentAlignment = Alignment.Center
                ) {

                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = "Applicant",
                        tint = PrimaryBlue,
                        modifier = Modifier.size(28.dp)
                    )
                }

                Spacer(
                    modifier = Modifier.size(12.dp)
                )

                Column(
                    modifier = Modifier.weight(1f)
                ) {

                    Text(
                        text = application.applicantName,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkText
                    )

                    Spacer(
                        modifier = Modifier.height(3.dp)
                    )

                    Text(
                        text = application.jobTitle,
                        fontSize = 13.sp,
                        color = GrayText
                    )
                }

                StatusBadge(
                    status = application.status
                )
            }

            Spacer(
                modifier = Modifier.height(14.dp)
            )

            ContactLine(
                icon = Icons.Default.Email,
                text = application.applicantEmail
            )

            Spacer(
                modifier = Modifier.height(8.dp)
            )

            ContactLine(
                icon = Icons.Default.Phone,
                text = application.applicantPhone
            )

            Spacer(
                modifier = Modifier.height(14.dp)
            )

            Text(
                text = "Cover Letter",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = DarkText
            )

            Spacer(
                modifier = Modifier.height(6.dp)
            )

            Text(
                text = application.coverLetter,
                fontSize = 14.sp,
                lineHeight = 21.sp,
                color = GrayText
            )

            Spacer(
                modifier = Modifier.height(14.dp)
            )

            ContactLine(
                icon = Icons.Default.Work,
                text = application.company
            )

            if (
                application.status.uppercase() ==
                "SUBMITTED"
            ) {

                Spacer(
                    modifier = Modifier.height(16.dp)
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement =
                        Arrangement.spacedBy(10.dp)
                ) {

                    Button(
                        onClick = onAccept,
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors =
                            ButtonDefaults.buttonColors(
                                containerColor =
                                    SuccessGreen
                            )
                    ) {

                        Icon(
                            imageVector =
                                Icons.Default.Check,
                            contentDescription =
                                "Accept",
                            modifier =
                                Modifier.size(19.dp)
                        )

                        Spacer(
                            modifier =
                                Modifier.size(6.dp)
                        )

                        Text(
                            text = "Accept",
                            fontWeight =
                                FontWeight.Bold
                        )
                    }

                    OutlinedButton(
                        onClick = onReject,
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp),
                        shape =
                            RoundedCornerShape(14.dp)
                    ) {

                        Icon(
                            imageVector =
                                Icons.Default.Close,
                            contentDescription =
                                "Reject",
                            tint = ErrorRed,
                            modifier =
                                Modifier.size(19.dp)
                        )

                        Spacer(
                            modifier =
                                Modifier.size(6.dp)
                        )

                        Text(
                            text = "Reject",
                            color = ErrorRed,
                            fontWeight =
                                FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun StatusBadge(
    status: String
) {
    val background: Color
    val textColor: Color
    val label: String

    when (status.uppercase()) {

        "ACCEPTED" -> {
            background = SuccessBackground
            textColor = SuccessGreen
            label = "Accepted"
        }

        "REJECTED" -> {
            background = ErrorBackground
            textColor = ErrorRed
            label = "Rejected"
        }

        else -> {
            background = PendingBackground
            textColor = PendingOrange
            label = "Pending"
        }
    }

    Box(
        modifier = Modifier
            .clip(
                RoundedCornerShape(50.dp)
            )
            .background(background)
            .padding(
                horizontal = 10.dp,
                vertical = 6.dp
            )
    ) {

        Text(
            text = label,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = textColor
        )
    }
}

@Composable
private fun ContactLine(
    icon: ImageVector,
    text: String
) {
    Row(
        verticalAlignment =
            Alignment.CenterVertically
    ) {

        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = PrimaryBlue,
            modifier = Modifier.size(18.dp)
        )

        Spacer(
            modifier = Modifier.size(8.dp)
        )

        Text(
            text = text,
            fontSize = 14.sp,
            color = GrayText
        )
    }
}

@Composable
private fun LoadingApplicants() {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment =
            Alignment.CenterHorizontally,
        verticalArrangement =
            Arrangement.Center
    ) {

        CircularProgressIndicator(
            color = PrimaryBlue,
            strokeWidth = 3.dp
        )

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        Text(
            text = "Loading applicants...",
            fontSize = 14.sp,
            color = GrayText
        )
    }
}

@Composable
private fun ErrorApplicants(
    message: String,
    onRetry: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment =
            Alignment.CenterHorizontally,
        verticalArrangement =
            Arrangement.Center
    ) {

        Box(
            modifier = Modifier
                .size(74.dp)
                .clip(CircleShape)
                .background(ErrorBackground),
            contentAlignment =
                Alignment.Center
        ) {

            Icon(
                imageVector =
                    Icons.Default.Person,
                contentDescription =
                    "Error",
                tint = ErrorRed,
                modifier =
                    Modifier.size(36.dp)
            )
        }

        Spacer(
            modifier = Modifier.height(14.dp)
        )

        Text(
            text = "Couldn't load applicants",
            fontSize = 21.sp,
            fontWeight =
                FontWeight.Bold,
            color = DarkText
        )

        Spacer(
            modifier = Modifier.height(7.dp)
        )

        Text(
            text = message,
            fontSize = 14.sp,
            color = ErrorRed
        )

        Spacer(
            modifier = Modifier.height(18.dp)
        )

        Button(
            onClick = onRetry,
            shape =
                RoundedCornerShape(14.dp),
            colors =
                ButtonDefaults.buttonColors(
                    containerColor =
                        PrimaryBlue
                )
        ) {
            Text(
                text = "Try Again",
                fontWeight =
                    FontWeight.Bold
            )
        }
    }
}

@Composable
private fun EmptyApplicants() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(30.dp),
        horizontalAlignment =
            Alignment.CenterHorizontally,
        verticalArrangement =
            Arrangement.Center
    ) {

        Box(
            modifier = Modifier
                .size(84.dp)
                .clip(CircleShape)
                .background(SoftBlue),
            contentAlignment =
                Alignment.Center
        ) {

            Icon(
                imageVector =
                    Icons.Default.Person,
                contentDescription =
                    "No applicants",
                tint = PrimaryBlue,
                modifier =
                    Modifier.size(40.dp)
            )
        }

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        Text(
            text = "No applicants yet",
            fontSize = 22.sp,
            fontWeight =
                FontWeight.Bold,
            color = DarkText
        )

        Spacer(
            modifier = Modifier.height(7.dp)
        )

        Text(
            text =
                "Applications for your jobs will appear here.",
            fontSize = 14.sp,
            color = GrayText
        )
    }
}

// ==========================================================
// PREVIEW
// ==========================================================

@Preview(
    showBackground = true,
    showSystemUi = true,
    backgroundColor = 0xFFF5F7FB
)
@Composable
fun EmployerApplicationsScreenPreview() {

    val applications =
        remember {

            mutableStateListOf(

                JobApplication(
                    id = "application_1",
                    jobId = 101,
                    jobTitle =
                        "Android Developer",
                    company =
                        "Tech Solutions",
                    employerId =
                        "employer_123",
                    applicantId =
                        "applicant_001",
                    applicantName =
                        "Paul Nduati",
                    applicantEmail =
                        "paul@example.com",
                    applicantPhone =
                        "+254 700 000 000",
                    coverLetter =
                        "I am a passionate Android developer with experience in Kotlin, Jetpack Compose and Firebase. I would love to contribute my skills to your team.",
                    status = "SUBMITTED",
                    createdAt =
                        System.currentTimeMillis()
                ),

                JobApplication(
                    id = "application_2",
                    jobId = 102,
                    jobTitle =
                        "UI/UX Designer",
                    company =
                        "Creative Studio",
                    employerId =
                        "employer_123",
                    applicantId =
                        "applicant_002",
                    applicantName =
                        "Jane Wanjiku",
                    applicantEmail =
                        "jane@example.com",
                    applicantPhone =
                        "+254 711 111 111",
                    coverLetter =
                        "I have strong experience designing modern mobile interfaces and creating user-centered digital experiences.",
                    status = "SUBMITTED",
                    createdAt =
                        System.currentTimeMillis() -
                                86_400_000L
                ),

                JobApplication(
                    id = "application_3",
                    jobId = 103,
                    jobTitle =
                        "Web Developer",
                    company =
                        "Digital Africa",
                    employerId =
                        "employer_123",
                    applicantId =
                        "applicant_003",
                    applicantName =
                        "Brian Otieno",
                    applicantEmail =
                        "brian@example.com",
                    applicantPhone =
                        "+254 722 222 222",
                    coverLetter =
                        "I am experienced in building responsive websites and modern web applications using current technologies.",
                    status = "ACCEPTED",
                    createdAt =
                        System.currentTimeMillis() -
                                172_800_000L
                ),

                JobApplication(
                    id = "application_4",
                    jobId = 104,
                    jobTitle =
                        "Product Designer",
                    company =
                        "Innovation Hub",
                    employerId =
                        "employer_123",
                    applicantId =
                        "applicant_004",
                    applicantName =
                        "Mercy Achieng",
                    applicantEmail =
                        "mercy@example.com",
                    applicantPhone =
                        "+254 733 333 333",
                    coverLetter =
                        "I enjoy solving complex design problems and creating simple, intuitive experiences for users.",
                    status = "REJECTED",
                    createdAt =
                        System.currentTimeMillis() -
                                259_200_000L
                )
            )
        }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Background),

        verticalArrangement =
            Arrangement.spacedBy(14.dp),

        contentPadding =
            PaddingValues(
                start = 20.dp,
                top = 20.dp,
                end = 20.dp,
                bottom = 28.dp
            )
    ) {

        item {

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment =
                    Alignment.CenterVertically
            ) {

                Column(
                    modifier =
                        Modifier.weight(1f)
                ) {

                    Text(
                        text = "Applicants",
                        fontSize = 28.sp,
                        fontWeight =
                            FontWeight.ExtraBold,
                        color = DarkText
                    )

                    Spacer(
                        modifier =
                            Modifier.height(4.dp)
                    )

                    Text(
                        text =
                            "${applications.size} applications received",
                        fontSize = 14.sp,
                        color = GrayText
                    )
                }

                IconButton(
                    onClick = {}
                ) {

                    Icon(
                        imageVector =
                            Icons.Default.Refresh,
                        contentDescription =
                            "Refresh",
                        tint = PrimaryBlue
                    )
                }
            }
        }

        items(
            items = applications,
            key = { it.id }
        ) { application ->

            EmployerApplicantCard(
                application = application,

                onAccept = {

                    val index =
                        applications
                            .indexOfFirst {
                                it.id ==
                                        application.id
                            }

                    if (index >= 0) {
                        applications[index] =
                            application.copy(
                                status =
                                    "ACCEPTED"
                            )
                    }
                },

                onReject = {

                    val index =
                        applications
                            .indexOfFirst {
                                it.id ==
                                        application.id
                            }

                    if (index >= 0) {
                        applications[index] =
                            application.copy(
                                status =
                                    "REJECTED"
                            )
                    }
                }
            )
        }
    }
}