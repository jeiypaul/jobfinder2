package com.example.jobfinder.ui.theme.screens.jobs

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.LocationOn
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.jobfinder.data.Job
import com.example.jobfinder.models.JobUiState
import com.example.jobfinder.models.JobViewModel
import com.example.jobfinder.navigation.ROUTE_APPLY_JOB

private val BackgroundColor = Color(0xFFF5F7FB)
private val PrimaryBlue = Color(0xFF2563EB)
private val DarkBlue = Color(0xFF173B8F)
private val SoftBlue = Color(0xFFEAF2FF)
private val DarkText = Color(0xFF172033)
private val GrayText = Color(0xFF6B7280)
private val SuccessGreen = Color(0xFF168A4A)
private val ErrorRed = Color(0xFFDC2626)

@Composable
fun JobDetailsScreen(
    jobId: Int,
    navController: NavHostController,
    jobViewModel: JobViewModel = viewModel()
) {

    val job by jobViewModel.selectedJob.collectAsState()
    val uiState by jobViewModel.uiState.collectAsState()

    // IMPORTANT:
    // Load the selected job when this screen opens.
    LaunchedEffect(jobId) {
        jobViewModel.loadJobById(jobId)
    }

    when {

        uiState is JobUiState.Loading && job == null -> {

            LoadingJobDetails()
        }

        uiState is JobUiState.Error && job == null -> {

            JobDetailsError(
                message =
                    (uiState as JobUiState.Error).message,
                onBack = {
                    navController.popBackStack()
                },
                onRetry = {
                    jobViewModel.loadJobById(jobId)
                }
            )
        }

        job != null -> {

            JobDetailsContent(
                job = job!!,
                navController = navController
            )
        }

        else -> {

            LoadingJobDetails()
        }
    }
}

@Composable
private fun LoadingJobDetails() {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor),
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
                modifier = Modifier.height(12.dp)
            )

            Text(
                text = "Loading job details...",
                color = GrayText
            )
        }
    }
}

@Composable
private fun JobDetailsError(
    message: String,
    onBack: () -> Unit,
    onRetry: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .padding(24.dp),
        horizontalAlignment =
            Alignment.CenterHorizontally,
        verticalArrangement =
            Arrangement.Center
    ) {

        Icon(
            imageVector = Icons.Default.Work,
            contentDescription = null,
            tint = ErrorRed,
            modifier = Modifier.size(52.dp)
        )

        Spacer(
            modifier = Modifier.height(14.dp)
        )

        Text(
            text = "Unable to load job",
            fontSize = 21.sp,
            fontWeight = FontWeight.Bold,
            color = DarkText
        )

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        Text(
            text = message,
            color = ErrorRed,
            fontSize = 14.sp
        )

        Spacer(
            modifier = Modifier.height(18.dp)
        )

        Row(
            horizontalArrangement =
                Arrangement.spacedBy(10.dp)
        ) {

            OutlinedButton(
                onClick = onBack
            ) {
                Text("Back")
            }

            Button(
                onClick = onRetry,
                colors = ButtonDefaults.buttonColors(
                    containerColor = PrimaryBlue
                )
            ) {
                Text("Retry")
            }
        }
    }
}

@Composable
private fun JobDetailsContent(
    job: Job,
    navController: NavHostController
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .verticalScroll(
                rememberScrollState()
            )
    ) {

        // ==================================================
        // HEADER
        // ==================================================

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp)
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            PrimaryBlue,
                            DarkBlue
                        )
                    )
                )
        ) {

            IconButton(
                onClick = {
                    navController.popBackStack()
                },
                modifier = Modifier
                    .padding(
                        start = 16.dp,
                        top = 18.dp
                    )
                    .size(46.dp)
                    .clip(CircleShape)
                    .background(
                        Color.White.copy(
                            alpha = 0.18f
                        )
                    )
            ) {

                Icon(
                    imageVector =
                        Icons.Default.ArrowBack,
                    contentDescription =
                        "Back",
                    tint = Color.White
                )
            }

            Column(
                modifier = Modifier
                    .align(
                        Alignment.BottomStart
                    )
                    .padding(24.dp)
            ) {

                Text(
                    text = "Job Opportunity",
                    fontSize = 13.sp,
                    color =
                        Color.White.copy(
                            alpha = 0.8f
                        )
                )

                Spacer(
                    modifier = Modifier.height(7.dp)
                )

                Text(
                    text = job.title,
                    fontSize = 30.sp,
                    lineHeight = 35.sp,
                    fontWeight =
                        FontWeight.ExtraBold,
                    color = Color.White
                )

                Spacer(
                    modifier = Modifier.height(8.dp)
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
                        tint =
                            Color.White.copy(
                                alpha = 0.85f
                            ),
                        modifier =
                            Modifier.size(18.dp)
                    )

                    Spacer(
                        modifier =
                            Modifier.size(6.dp)
                    )

                    Text(
                        text = job.company,
                        fontSize = 15.sp,
                        color =
                            Color.White.copy(
                                alpha = 0.9f
                            )
                    )
                }
            }
        }

        // ==================================================
        // BODY
        // ==================================================

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        ) {

            JobSummaryCard(job)

            Spacer(
                modifier = Modifier.height(18.dp)
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape =
                    RoundedCornerShape(22.dp),
                colors =
                    CardDefaults.cardColors(
                        containerColor =
                            Color.White
                    ),
                elevation =
                    CardDefaults.cardElevation(
                        defaultElevation = 4.dp
                    )
            ) {

                Column(
                    modifier = Modifier.padding(20.dp)
                ) {

                    Text(
                        text = "About This Job",
                        fontSize = 21.sp,
                        fontWeight =
                            FontWeight.Bold,
                        color = DarkText
                    )

                    Spacer(
                        modifier =
                            Modifier.height(12.dp)
                    )

                    Text(
                        text = job.description,
                        fontSize = 15.sp,
                        lineHeight = 23.sp,
                        color = GrayText
                    )
                }
            }

            Spacer(
                modifier = Modifier.height(18.dp)
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape =
                    RoundedCornerShape(22.dp),
                colors =
                    CardDefaults.cardColors(
                        containerColor =
                            SoftBlue
                    )
            ) {

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalAlignment =
                        Alignment.CenterVertically
                ) {

                    Box(
                        modifier = Modifier
                            .size(46.dp)
                            .clip(CircleShape)
                            .background(
                                Color.White
                            ),
                        contentAlignment =
                            Alignment.Center
                    ) {

                        Icon(
                            imageVector =
                                Icons.Default.CheckCircle,
                            contentDescription =
                                "Opportunity",
                            tint = SuccessGreen,
                            modifier =
                                Modifier.size(25.dp)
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
                                "Great opportunity",
                            fontSize = 15.sp,
                            fontWeight =
                                FontWeight.Bold,
                            color = DarkText
                        )

                        Spacer(
                            modifier =
                                Modifier.height(3.dp)
                        )

                        Text(
                            text =
                                "Apply today and take the next step in your career.",
                            fontSize = 12.sp,
                            color = GrayText
                        )
                    }
                }
            }

            Spacer(
                modifier = Modifier.height(24.dp)
            )

            Button(
                onClick = {

                    navController.navigate(
                        "$ROUTE_APPLY_JOB/${job.id}"
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape =
                    RoundedCornerShape(16.dp),
                colors =
                    ButtonDefaults.buttonColors(
                        containerColor =
                            PrimaryBlue
                    )
            ) {

                Text(
                    text = "Apply Now",
                    fontSize = 16.sp,
                    fontWeight =
                        FontWeight.Bold
                )
            }

            Spacer(
                modifier =
                    Modifier.height(12.dp)
            )

            OutlinedButton(
                onClick = {
                    navController.popBackStack()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape =
                    RoundedCornerShape(16.dp)
            ) {

                Text(
                    text = "Back to Jobs",
                    fontSize = 15.sp,
                    fontWeight =
                        FontWeight.Bold,
                    color = DarkText
                )
            }

            Spacer(
                modifier =
                    Modifier.height(24.dp)
            )
        }
    }
}

@Composable
private fun JobSummaryCard(
    job: Job
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape =
            RoundedCornerShape(22.dp),
        colors =
            CardDefaults.cardColors(
                containerColor =
                    Color.White
            ),
        elevation =
            CardDefaults.cardElevation(
                defaultElevation = 5.dp
            )
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            horizontalArrangement =
                Arrangement.spacedBy(12.dp)
        ) {

            SummaryItem(
                icon =
                    Icons.Default.LocationOn,
                label = "Location",
                value = job.location,
                modifier =
                    Modifier.weight(1f)
            )

            SummaryItem(
                icon =
                    Icons.Default.Work,
                label = "Category",
                value = "Professional",
                modifier =
                    Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun SummaryItem(
    icon: ImageVector,
    label: String,
    value: String,
    modifier: Modifier
) {

    Column(
        modifier = modifier
            .clip(
                RoundedCornerShape(16.dp)
            )
            .background(SoftBlue)
            .padding(14.dp)
    ) {

        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = PrimaryBlue,
            modifier = Modifier.size(21.dp)
        )

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        Text(
            text = label,
            fontSize = 12.sp,
            color = GrayText
        )

        Spacer(
            modifier = Modifier.height(3.dp)
        )

        Text(
            text = value,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = DarkText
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
fun JobDetailsScreenPreview() {

    val navController =
        rememberNavController()

    val previewJob =
        Job(
            id = 1,
            title = "Android Developer",
            company = "Tech Solutions",
            location = "Nairobi",
            description =
                "We are looking for a talented Android Developer to join our growing team. You will develop modern Android applications using Kotlin, Jetpack Compose and Firebase.",
            employerId = "preview_employer",
            createdAt =
                System.currentTimeMillis()
        )

    JobDetailsContent(
        job = previewJob,
        navController = navController
    )
}