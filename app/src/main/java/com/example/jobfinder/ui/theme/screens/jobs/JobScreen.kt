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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.jobfinder.data.Job
import com.example.jobfinder.data.UserRole
import com.example.jobfinder.models.AuthViewModel
import com.example.jobfinder.models.JobUiState
import com.example.jobfinder.models.JobViewModel
import com.example.jobfinder.navigation.ROUTE_ADD_JOB
import com.example.jobfinder.navigation.ROUTE_JOB_DETAILS

private val BackgroundColor = Color(0xFFF5F7FB)
private val PrimaryBlue = Color(0xFF2563EB)
private val DarkBlue = Color(0xFF173B8F)
private val SoftBlue = Color(0xFFEAF2FF)
private val DarkText = Color(0xFF172033)
private val GrayText = Color(0xFF6B7280)

private val DefaultJobs = listOf(
    Job(
        id = 1,
        title = "Android Developer",
        company = "Tech Solutions",
        location = "Nairobi",
        description =
            "Develop and maintain Android applications using Kotlin and Jetpack Compose.",
        employerId = "preview_employer_1",
        createdAt = 1L
    ),
    Job(
        id = 2,
        title = "Web Developer",
        company = "Digital Africa",
        location = "Nairobi",
        description =
            "Build modern and responsive websites for clients.",
        employerId = "preview_employer_2",
        createdAt = 2L
    ),
    Job(
        id = 3,
        title = "Graphic Designer",
        company = "Creative Studio",
        location = "Mombasa",
        description =
            "Create graphics, branding materials and digital content.",
        employerId = "preview_employer_3",
        createdAt = 3L
    )
)

@Composable
fun JobsScreen(
    navController: NavHostController,
    jobViewModel: JobViewModel,
    authViewModel: AuthViewModel = viewModel()
) {
    val jobs by jobViewModel.jobs.collectAsState()
    val uiState by jobViewModel.uiState.collectAsState()
    val role by authViewModel.userRole.collectAsState()

    var searchQuery by remember {
        mutableStateOf("")
    }

    val jobsToDisplay =
        if (jobs.isNotEmpty()) {
            jobs
        } else {
            DefaultJobs
        }

    val filteredJobs =
        jobsToDisplay.filter { job ->

            job.title.contains(
                searchQuery,
                ignoreCase = true
            ) ||
                    job.company.contains(
                        searchQuery,
                        ignoreCase = true
                    ) ||
                    job.location.contains(
                        searchQuery,
                        ignoreCase = true
                    )
        }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
    ) {

        // --------------------------------------------------
        // HEADER
        // --------------------------------------------------

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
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
                    .fillMaxWidth()
                    .padding(
                        horizontal = 20.dp,
                        vertical = 24.dp
                    )
            ) {

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment =
                        Alignment.CenterVertically
                ) {

                    Column(
                        modifier = Modifier.weight(1f)
                    ) {

                        Text(
                            text = "Explore Jobs",
                            fontSize = 29.sp,
                            fontWeight =
                                FontWeight.ExtraBold,
                            color = Color.White
                        )

                        Spacer(
                            modifier = Modifier.height(5.dp)
                        )

                        Text(
                            text =
                                "Discover opportunities for your next career move.",
                            fontSize = 14.sp,
                            color =
                                Color.White.copy(
                                    alpha = 0.85f
                                )
                        )
                    }

                    IconButton(
                        onClick = {
                            jobViewModel.loadJobs()
                        },
                        enabled =
                            uiState !is JobUiState.Loading
                    ) {

                        Icon(
                            imageVector =
                                Icons.Default.Refresh,
                            contentDescription =
                                "Refresh jobs",
                            tint = Color.White
                        )
                    }
                }

                Spacer(
                    modifier = Modifier.height(20.dp)
                )

                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = {
                        searchQuery = it
                    },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    placeholder = {
                        Text(
                            "Search jobs, companies or locations..."
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector =
                                Icons.Default.Search,
                            contentDescription =
                                "Search"
                        )
                    },
                    shape =
                        RoundedCornerShape(17.dp),
                    colors =
                        OutlinedTextFieldDefaults.colors(
                            focusedContainerColor =
                                Color.White,
                            unfocusedContainerColor =
                                Color.White,
                            focusedBorderColor =
                                Color.Transparent,
                            unfocusedBorderColor =
                                Color.Transparent,
                            focusedLeadingIconColor =
                                PrimaryBlue,
                            unfocusedLeadingIconColor =
                                GrayText
                        )
                )
            }
        }

        // --------------------------------------------------
        // CONTENT
        // --------------------------------------------------

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    horizontal = 20.dp
                )
        ) {

            Spacer(
                modifier = Modifier.height(18.dp)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment =
                    Alignment.CenterVertically
            ) {

                Column(
                    modifier = Modifier.weight(1f)
                ) {

                    Text(
                        text = "Available Jobs",
                        fontSize = 21.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkText
                    )

                    Spacer(
                        modifier = Modifier.height(3.dp)
                    )

                    Text(
                        text =
                            "${filteredJobs.size} opportunities found",
                        fontSize = 13.sp,
                        color = GrayText
                    )
                }

                // Only employers see Post Job
                if (role == UserRole.EMPLOYER) {

                    Button(
                        onClick = {
                            navController.navigate(
                                ROUTE_ADD_JOB
                            )
                        },
                        modifier =
                            Modifier.height(44.dp),
                        shape =
                            RoundedCornerShape(13.dp),
                        colors =
                            ButtonDefaults.buttonColors(
                                containerColor =
                                    PrimaryBlue
                            ),
                        contentPadding =
                            PaddingValues(
                                start = 14.dp,
                                top = 0.dp,
                                end = 14.dp,
                                bottom = 0.dp
                            )
                    ) {

                        Icon(
                            imageVector =
                                Icons.Default.Add,
                            contentDescription =
                                "Post Job",
                            modifier =
                                Modifier.size(18.dp)
                        )

                        Spacer(
                            modifier = Modifier.size(5.dp)
                        )

                        Text(
                            text = "Post",
                            fontWeight =
                                FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(
                modifier = Modifier.height(14.dp)
            )

            when {

                uiState is JobUiState.Loading &&
                        jobs.isEmpty() -> {

                    LoadingJobs()
                }

                filteredJobs.isEmpty() -> {

                    EmptyJobs()
                }

                else -> {

                    LazyColumn(
                        modifier =
                            Modifier.fillMaxSize(),

                        verticalArrangement =
                            Arrangement.spacedBy(14.dp),

                        contentPadding =
                            PaddingValues(
                                start = 0.dp,
                                top = 0.dp,
                                end = 0.dp,
                                bottom = 28.dp
                            )
                    ) {

                        items(
                            items = filteredJobs,
                            key = { it.id }
                        ) { job ->

                            JobCard(
                                job = job,
                                onClick = {
                                    jobViewModel.selectJob(job)

                                    navController.navigate(
                                        "$ROUTE_JOB_DETAILS/${job.id}"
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
private fun LoadingJobs() {

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment =
            Alignment.CenterHorizontally,
        verticalArrangement =
            Arrangement.Center
    ) {

        CircularProgressIndicator(
            modifier = Modifier.size(42.dp),
            color = PrimaryBlue,
            strokeWidth = 4.dp
        )

        Spacer(
            modifier = Modifier.height(14.dp)
        )

        Text(
            text = "Loading jobs...",
            fontSize = 15.sp,
            color = GrayText
        )
    }
}

@Composable
private fun EmptyJobs() {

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
                .size(80.dp)
                .clip(CircleShape)
                .background(SoftBlue),
            contentAlignment =
                Alignment.Center
        ) {

            Icon(
                imageVector =
                    Icons.Default.Work,
                contentDescription =
                    "No jobs",
                tint = PrimaryBlue,
                modifier =
                    Modifier.size(38.dp)
            )
        }

        Spacer(
            modifier = Modifier.height(14.dp)
        )

        Text(
            text = "No matching jobs",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = DarkText
        )

        Spacer(
            modifier = Modifier.height(5.dp)
        )

        Text(
            text = "Try a different search.",
            fontSize = 14.sp,
            color = GrayText
        )
    }
}

@Composable
private fun JobCard(
    job: Job,
    onClick: () -> Unit
) {

    Card(
        modifier =
            Modifier.fillMaxWidth(),

        shape =
            RoundedCornerShape(24.dp),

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
            modifier = Modifier.padding(18.dp)
        ) {

            Row(
                verticalAlignment =
                    Alignment.CenterVertically
            ) {

                Box(
                    modifier = Modifier
                        .size(56.dp)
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
                    modifier = Modifier.size(14.dp)
                )

                Column(
                    modifier = Modifier.weight(1f)
                ) {

                    Text(
                        text = job.title,
                        fontSize = 19.sp,
                        fontWeight =
                            FontWeight.Bold,
                        color = DarkText
                    )

                    Spacer(
                        modifier =
                            Modifier.height(5.dp)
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
                            text = job.company,
                            fontSize = 13.sp,
                            color = GrayText
                        )
                    }
                }
            }

            Spacer(
                modifier = Modifier.height(14.dp)
            )

            Row(
                verticalAlignment =
                    Alignment.CenterVertically
            ) {

                Icon(
                    imageVector =
                        Icons.Default.LocationOn,
                    contentDescription =
                        "Location",
                    tint = PrimaryBlue,
                    modifier =
                        Modifier.size(18.dp)
                )

                Spacer(
                    modifier =
                        Modifier.size(5.dp)
                )

                Text(
                    text = job.location,
                    fontSize = 14.sp,
                    color = GrayText
                )
            }

            Spacer(
                modifier = Modifier.height(11.dp)
            )

            Text(
                text = job.description,
                fontSize = 14.sp,
                lineHeight = 20.sp,
                color = GrayText,
                maxLines = 3
            )

            Spacer(
                modifier = Modifier.height(16.dp)
            )

            Button(
                onClick = onClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape =
                    RoundedCornerShape(14.dp),
                colors =
                    ButtonDefaults.buttonColors(
                        containerColor =
                            PrimaryBlue
                    )
            ) {

                Text(
                    text = "View Job Details",
                    fontSize = 15.sp,
                    fontWeight =
                        FontWeight.Bold
                )
            }
        }
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun JobsScreenPreview() {

    MaterialTheme {

        JobsPreviewContent(
            navController =
                rememberNavController()
        )
    }
}

@Composable
private fun JobsPreviewContent(
    navController: NavHostController
) {

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(
                BackgroundColor
            ),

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

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .background(
                        Brush.linearGradient(
                            colors = listOf(
                                PrimaryBlue,
                                DarkBlue
                            )
                        ),
                        RoundedCornerShape(28.dp)
                    )
                    .padding(20.dp)
            ) {

                Column {

                    Text(
                        text = "Explore Jobs",
                        fontSize = 29.sp,
                        fontWeight =
                            FontWeight.ExtraBold,
                        color = Color.White
                    )

                    Spacer(
                        modifier =
                            Modifier.height(5.dp)
                    )

                    Text(
                        text =
                            "Discover opportunities for your next career move.",
                        color =
                            Color.White.copy(
                                alpha = 0.85f
                            )
                    )

                    Spacer(
                        modifier =
                            Modifier.height(20.dp)
                    )

                    OutlinedTextField(
                        value = "",
                        onValueChange = {},
                        modifier =
                            Modifier.fillMaxWidth(),
                        enabled = false,
                        placeholder = {
                            Text(
                                "Search jobs, companies or locations..."
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector =
                                    Icons.Default.Search,
                                contentDescription =
                                    null
                            )
                        },
                        shape =
                            RoundedCornerShape(17.dp)
                    )
                }
            }
        }

        items(
            items = DefaultJobs,
            key = { it.id }
        ) { job ->

            JobCard(
                job = job,
                onClick = {}
            )
        }
    }
}