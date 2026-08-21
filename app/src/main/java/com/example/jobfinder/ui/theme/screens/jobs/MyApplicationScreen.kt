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
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Work
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Schedule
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

private val BackgroundColor = Color(0xFFF5F7FB)
private val PrimaryBlue = Color(0xFF2563EB)
private val DarkBlue = Color(0xFF173B8F)
private val SoftBlue = Color(0xFFEAF2FF)
private val DarkText = Color(0xFF172033)
private val GrayText = Color(0xFF6B7280)

private val PendingOrange = Color(0xFFB45309)
private val PendingBackground = Color(0xFFFFF7E6)

private val AcceptedGreen = Color(0xFF168A4A)
private val AcceptedBackground = Color(0xFFEAF8F0)

private val RejectedRed = Color(0xFFDC2626)
private val RejectedBackground = Color(0xFFFEECEC)

@Composable
fun MyApplicationsScreen(
    navController: NavHostController,
    applicationViewModel: ApplicationViewModel = viewModel()
) {
    val applications by
    applicationViewModel.myApplications.collectAsState()

    val uiState by
    applicationViewModel.uiState.collectAsState()

    LaunchedEffect(Unit) {
        applicationViewModel.loadMyApplications()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
    ) {

        // ==================================================
        // HEADER
        // ==================================================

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
                    text = "My Applications",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = DarkText
                )

                Spacer(
                    modifier = Modifier.height(4.dp)
                )

                Text(
                    text =
                        "${applications.size} applications submitted",
                    fontSize = 14.sp,
                    color = GrayText
                )
            }

            IconButton(
                onClick = {
                    applicationViewModel.loadMyApplications()
                },
                enabled =
                    uiState !is ApplicationUiState.Loading
            ) {

                Icon(
                    imageVector =
                        Icons.Default.Refresh,
                    contentDescription =
                        "Refresh applications",
                    tint = PrimaryBlue
                )
            }
        }

        // ==================================================
        // CONTENT
        // ==================================================

        when (val state = uiState) {

            ApplicationUiState.Loading -> {

                LoadingApplications()
            }

            is ApplicationUiState.Error -> {

                ErrorApplications(
                    message = state.message,
                    onRetry = {
                        applicationViewModel
                            .loadMyApplications()
                    }
                )
            }

            else -> {

                if (applications.isEmpty()) {

                    EmptyApplications()

                } else {

                    LazyColumn(
                        modifier =
                            Modifier.fillMaxSize(),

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

                            ApplicationCard(
                                application = application
                            )
                        }
                    }
                }
            }
        }
    }
}

// ==========================================================
// APPLICATION CARD
// ==========================================================

@Composable
private fun ApplicationCard(
    application: JobApplication
) {

    Card(
        modifier =
            Modifier.fillMaxWidth(),

        shape =
            RoundedCornerShape(24.dp),

        colors =
            CardDefaults.cardColors(
                containerColor = Color.White
            ),

        elevation =
            CardDefaults.cardElevation(
                defaultElevation = 4.dp
            )
    ) {

        Column(
            modifier = Modifier.padding(18.dp)
        ) {

            // --------------------------------------------------
            // JOB HEADER
            // --------------------------------------------------

            Row(
                verticalAlignment =
                    Alignment.CenterVertically
            ) {

                Box(
                    modifier = Modifier
                        .size(54.dp)
                        .clip(CircleShape)
                        .background(SoftBlue),
                    contentAlignment =
                        Alignment.Center
                ) {

                    Icon(
                        imageVector =
                            Icons.Default.Work,
                        contentDescription =
                            "Job",
                        tint = PrimaryBlue,
                        modifier =
                            Modifier.size(28.dp)
                    )
                }

                Spacer(
                    modifier =
                        Modifier.size(12.dp)
                )

                Column(
                    modifier =
                        Modifier.weight(1f)
                ) {

                    Text(
                        text =
                            application.jobTitle,
                        fontSize = 18.sp,
                        fontWeight =
                            FontWeight.Bold,
                        color = DarkText
                    )

                    Spacer(
                        modifier =
                            Modifier.height(4.dp)
                    )

                    Row(
                        verticalAlignment =
                            Alignment.CenterVertically
                    ) {

                        Icon(
                            imageVector =
                                Icons.Default.Business,
                            contentDescription =
                                "Company",
                            tint = GrayText,
                            modifier =
                                Modifier.size(16.dp)
                        )

                        Spacer(
                            modifier =
                                Modifier.size(5.dp)
                        )

                        Text(
                            text =
                                application.company,
                            fontSize = 13.sp,
                            color = GrayText
                        )
                    }
                }

                ApplicationStatusBadge(
                    status =
                        application.status
                )
            }

            Spacer(
                modifier =
                    Modifier.height(16.dp)
            )

            // --------------------------------------------------
            // STATUS MESSAGE
            // --------------------------------------------------

            ApplicationStatusMessage(
                status =
                    application.status
            )

            Spacer(
                modifier =
                    Modifier.height(14.dp)
            )

            // --------------------------------------------------
            // APPLICATION DETAILS
            // --------------------------------------------------

            ApplicationInfoRow(
                icon =
                    Icons.Default.Email,
                label = "Email",
                value =
                    application.applicantEmail
            )

            Spacer(
                modifier =
                    Modifier.height(8.dp)
            )

            ApplicationInfoRow(
                icon =
                    Icons.Default.LocationOn,
                label = "Job",
                value =
                    application.jobTitle
            )

            Spacer(
                modifier =
                    Modifier.height(14.dp)
            )

            Text(
                text = "Cover Letter",
                fontSize = 14.sp,
                fontWeight =
                    FontWeight.Bold,
                color = DarkText
            )

            Spacer(
                modifier =
                    Modifier.height(6.dp)
            )

            Text(
                text =
                    application.coverLetter,
                fontSize = 14.sp,
                lineHeight = 21.sp,
                color = GrayText
            )

            Spacer(
                modifier =
                    Modifier.height(16.dp)
            )

            // --------------------------------------------------
            // STATUS FOOTER
            // --------------------------------------------------

            StatusFooter(
                status =
                    application.status
            )
        }
    }
}

// ==========================================================
// STATUS BADGE
// ==========================================================

@Composable
private fun ApplicationStatusBadge(
    status: String
) {

    val normalizedStatus =
        status.trim().uppercase()

    val background: Color
    val textColor: Color
    val label: String

    when (normalizedStatus) {

        "ACCEPTED" -> {
            background =
                AcceptedBackground

            textColor =
                AcceptedGreen

            label = "Accepted"
        }

        "REJECTED",
        "DECLINED" -> {
            background =
                RejectedBackground

            textColor =
                RejectedRed

            label = "Rejected"
        }

        else -> {
            background =
                PendingBackground

            textColor =
                PendingOrange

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
            fontWeight =
                FontWeight.Bold,
            color = textColor
        )
    }
}

// ==========================================================
// STATUS MESSAGE
// ==========================================================

@Composable
private fun ApplicationStatusMessage(
    status: String
) {

    val normalizedStatus =
        status.trim().uppercase()

    val icon: ImageVector
    val background: Color
    val iconColor: Color
    val title: String
    val message: String

    when (normalizedStatus) {

        "ACCEPTED" -> {

            icon =
                Icons.Default.CheckCircle

            background =
                AcceptedBackground

            iconColor =
                AcceptedGreen

            title =
                "Application accepted"

            message =
                "Congratulations! The employer accepted your application."
        }

        "REJECTED",
        "DECLINED" -> {

            icon =
                Icons.Default.Close

            background =
                RejectedBackground

            iconColor =
                RejectedRed

            title =
                "Application not selected"

            message =
                "The employer did not move forward with this application."
        }

        else -> {

            icon =
                Icons.Default.Schedule

            background =
                PendingBackground

            iconColor =
                PendingOrange

            title =
                "Application pending"

            message =
                "The employer has not made a decision yet."
        }
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(
                RoundedCornerShape(16.dp)
            )
            .background(background)
            .padding(14.dp),
        verticalAlignment =
            Alignment.CenterVertically
    ) {

        Box(
            modifier = Modifier
                .size(38.dp)
                .clip(CircleShape)
                .background(Color.White),
            contentAlignment =
                Alignment.Center
        ) {

            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconColor,
                modifier =
                    Modifier.size(21.dp)
            )
        }

        Spacer(
            modifier =
                Modifier.size(10.dp)
        )

        Column(
            modifier =
                Modifier.weight(1f)
        ) {

            Text(
                text = title,
                fontSize = 14.sp,
                fontWeight =
                    FontWeight.Bold,
                color = DarkText
            )

            Spacer(
                modifier =
                    Modifier.height(3.dp)
            )

            Text(
                text = message,
                fontSize = 12.sp,
                lineHeight = 17.sp,
                color = GrayText
            )
        }
    }
}

// ==========================================================
// INFO ROW
// ==========================================================

@Composable
private fun ApplicationInfoRow(
    icon: ImageVector,
    label: String,
    value: String
) {

    Row(
        verticalAlignment =
            Alignment.CenterVertically
    ) {

        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = PrimaryBlue,
            modifier =
                Modifier.size(18.dp)
        )

        Spacer(
            modifier =
                Modifier.size(8.dp)
        )

        Column {

            Text(
                text = label,
                fontSize = 11.sp,
                color = GrayText
            )

            Text(
                text = value,
                fontSize = 14.sp,
                fontWeight =
                    FontWeight.Medium,
                color = DarkText
            )
        }
    }
}

// ==========================================================
// STATUS FOOTER
// ==========================================================

@Composable
private fun StatusFooter(
    status: String
) {

    val normalizedStatus =
        status.trim().uppercase()

    val text =
        when (normalizedStatus) {

            "ACCEPTED" ->
                "The employer has accepted your application."

            "REJECTED",
            "DECLINED" ->
                "You can continue exploring other opportunities."

            else ->
                "Your application is waiting for employer review."
        }

    Text(
        text = text,
        modifier =
            Modifier
                .fillMaxWidth()
                .background(
                    Color(0xFFF8FAFD),
                    RoundedCornerShape(12.dp)
                )
                .padding(12.dp),
        fontSize = 12.sp,
        color = GrayText
    )
}

// ==========================================================
// LOADING
// ==========================================================

@Composable
private fun LoadingApplications() {

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {

        Column(
            horizontalAlignment =
                Alignment.CenterHorizontally
        ) {

            CircularProgressIndicator(
                color = PrimaryBlue
            )

            Spacer(
                modifier =
                    Modifier.height(12.dp)
            )

            Text(
                text =
                    "Loading your applications...",
                fontSize = 14.sp,
                color = GrayText
            )
        }
    }
}

// ==========================================================
// ERROR
// ==========================================================

@Composable
private fun ErrorApplications(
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

        Icon(
            imageVector =
                Icons.Default.Work,
            contentDescription = null,
            tint = RejectedRed,
            modifier =
                Modifier.size(52.dp)
        )

        Spacer(
            modifier =
                Modifier.height(14.dp)
        )

        Text(
            text =
                "Couldn't load applications",
            fontSize = 21.sp,
            fontWeight =
                FontWeight.Bold,
            color = DarkText
        )

        Spacer(
            modifier =
                Modifier.height(7.dp)
        )

        Text(
            text = message,
            fontSize = 14.sp,
            color = RejectedRed
        )

        Spacer(
            modifier =
                Modifier.height(18.dp)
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

// ==========================================================
// EMPTY
// ==========================================================

@Composable
private fun EmptyApplications() {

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
                    Icons.Default.Work,
                contentDescription =
                    "No applications",
                tint = PrimaryBlue,
                modifier =
                    Modifier.size(40.dp)
            )
        }

        Spacer(
            modifier =
                Modifier.height(16.dp)
        )

        Text(
            text =
                "No applications yet",
            fontSize = 22.sp,
            fontWeight =
                FontWeight.Bold,
            color = DarkText
        )

        Spacer(
            modifier =
                Modifier.height(7.dp)
        )

        Text(
            text =
                "Jobs you apply for will appear here.",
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
fun MyApplicationsScreenPreview() {

    val previewApplications =
        listOf(

            JobApplication(
                id = "1",
                jobId = 101,
                jobTitle =
                    "Android Developer",
                company =
                    "Tech Solutions",
                employerId =
                    "employer_1",
                applicantId =
                    "applicant_1",
                applicantName =
                    "Paul Nduati",
                applicantEmail =
                    "paul@example.com",
                applicantPhone =
                    "+254 700 000 000",
                coverLetter =
                    "I am an experienced Android developer with strong Kotlin, Jetpack Compose and Firebase skills.",
                status =
                    "SUBMITTED",
                createdAt =
                    System.currentTimeMillis()
            ),

            JobApplication(
                id = "2",
                jobId = 102,
                jobTitle =
                    "UI/UX Designer",
                company =
                    "Creative Studio",
                employerId =
                    "employer_2",
                applicantId =
                    "applicant_1",
                applicantName =
                    "Paul Nduati",
                applicantEmail =
                    "paul@example.com",
                applicantPhone =
                    "+254 700 000 000",
                coverLetter =
                    "I enjoy designing modern, simple and user-friendly digital products.",
                status =
                    "ACCEPTED",
                createdAt =
                    System.currentTimeMillis() -
                            86_400_000L
            ),

            JobApplication(
                id = "3",
                jobId = 103,
                jobTitle =
                    "Web Developer",
                company =
                    "Digital Africa",
                employerId =
                    "employer_3",
                applicantId =
                    "applicant_1",
                applicantName =
                    "Paul Nduati",
                applicantEmail =
                    "paul@example.com",
                applicantPhone =
                    "+254 700 000 000",
                coverLetter =
                    "I have experience building responsive web applications and modern web interfaces.",
                status =
                    "REJECTED",
                createdAt =
                    System.currentTimeMillis() -
                            172_800_000L
            )
        )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = 20.dp,
                    vertical = 18.dp
                ),
            verticalAlignment =
                Alignment.CenterVertically
        ) {

            Column(
                modifier =
                    Modifier.weight(1f)
            ) {

                Text(
                    text =
                        "My Applications",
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
                        "${previewApplications.size} applications submitted",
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

        LazyColumn(
            modifier =
                Modifier.fillMaxSize(),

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
                items =
                    previewApplications,
                key = {
                    it.id
                }
            ) { application ->

                ApplicationCard(
                    application =
                        application
                )
            }
        }
    }
}