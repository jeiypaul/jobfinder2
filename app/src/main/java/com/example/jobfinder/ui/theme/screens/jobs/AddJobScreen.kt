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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.jobfinder.models.JobViewModel

private val AddJobBackground = Color(0xFFF6F8FC)
private val PrimaryBlue = Color(0xFF2563EB)
private val DarkBlue = Color(0xFF173B8F)
private val SoftBlue = Color(0xFFEAF2FF)
private val DarkText = Color(0xFF172033)
private val GrayText = Color(0xFF6B7280)
private val ErrorRed = Color(0xFFDC2626)

@Composable
fun AddJobScreen(
    navController: NavHostController,
    jobViewModel: JobViewModel = viewModel()
) {

    var title by remember {
        mutableStateOf("")
    }

    var company by remember {
        mutableStateOf("")
    }

    var location by remember {
        mutableStateOf("")
    }

    var description by remember {
        mutableStateOf("")
    }

    var errorMessage by remember {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AddJobBackground)
            .verticalScroll(rememberScrollState())
            .padding(
                horizontal = 20.dp,
                vertical = 24.dp
            )
    ) {

        // --------------------------------------------------
        // HEADER
        // --------------------------------------------------

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Box(
                modifier = Modifier
                    .size(58.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .background(
                        Brush.linearGradient(
                            colors = listOf(
                                PrimaryBlue,
                                DarkBlue
                            )
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {

                Icon(
                    imageVector = Icons.Default.Work,
                    contentDescription = "Post Job",
                    tint = Color.White,
                    modifier = Modifier.size(30.dp)
                )
            }

            Spacer(
                modifier = Modifier.size(14.dp)
            )

            Column {

                Text(
                    text = "Post a Job",
                    fontSize = 27.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = DarkText
                )

                Spacer(
                    modifier = Modifier.height(3.dp)
                )

                Text(
                    text = "Find the right person for the opportunity.",
                    fontSize = 14.sp,
                    color = GrayText
                )
            }
        }

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        // --------------------------------------------------
        // INTRO CARD
        // --------------------------------------------------

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(
                containerColor = SoftBlue
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 0.dp
            )
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(Color.White),
                    contentAlignment = Alignment.Center
                ) {

                    Icon(
                        imageVector = Icons.Default.Business,
                        contentDescription = "Employer",
                        tint = PrimaryBlue,
                        modifier = Modifier.size(22.dp)
                    )
                }

                Spacer(
                    modifier = Modifier.size(14.dp)
                )

                Column {

                    Text(
                        text = "Create your opportunity",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkText
                    )

                    Spacer(
                        modifier = Modifier.height(3.dp)
                    )

                    Text(
                        text = "Give job seekers the details they need to apply.",
                        fontSize = 12.sp,
                        color = GrayText
                    )
                }
            }
        }

        Spacer(
            modifier = Modifier.height(18.dp)
        )

        // --------------------------------------------------
        // JOB INFORMATION CARD
        // --------------------------------------------------

        Card(
            modifier = Modifier.fillMaxWidth(),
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
                    text = "Job Information",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkText
                )

                Spacer(
                    modifier = Modifier.height(18.dp)
                )

                // Job title
                OutlinedTextField(
                    value = title,
                    onValueChange = {
                        title = it
                        errorMessage = ""
                    },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    label = {
                        Text("Job Title")
                    },
                    placeholder = {
                        Text("e.g. Android Developer")
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Work,
                            contentDescription = "Job title"
                        )
                    },
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = PrimaryBlue,
                        focusedLabelColor = PrimaryBlue,
                        cursorColor = PrimaryBlue
                    )
                )

                Spacer(
                    modifier = Modifier.height(14.dp)
                )

                // Company
                OutlinedTextField(
                    value = company,
                    onValueChange = {
                        company = it
                        errorMessage = ""
                    },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    label = {
                        Text("Company")
                    },
                    placeholder = {
                        Text("e.g. Tech Solutions")
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Business,
                            contentDescription = "Company"
                        )
                    },
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = PrimaryBlue,
                        focusedLabelColor = PrimaryBlue,
                        cursorColor = PrimaryBlue
                    )
                )

                Spacer(
                    modifier = Modifier.height(14.dp)
                )

                // Location
                OutlinedTextField(
                    value = location,
                    onValueChange = {
                        location = it
                        errorMessage = ""
                    },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    label = {
                        Text("Location")
                    },
                    placeholder = {
                        Text("e.g. Nairobi")
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.LocationOn,
                            contentDescription = "Location"
                        )
                    },
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = PrimaryBlue,
                        focusedLabelColor = PrimaryBlue,
                        cursorColor = PrimaryBlue
                    )
                )

                Spacer(
                    modifier = Modifier.height(14.dp)
                )

                // Description
                OutlinedTextField(
                    value = description,
                    onValueChange = {
                        description = it
                        errorMessage = ""
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp),
                    label = {
                        Text("Job Description")
                    },
                    placeholder = {
                        Text(
                            "Describe the role, responsibilities and requirements..."
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Description,
                            contentDescription = "Job description"
                        )
                    },
                    shape = RoundedCornerShape(16.dp),
                    minLines = 5,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = PrimaryBlue,
                        focusedLabelColor = PrimaryBlue,
                        cursorColor = PrimaryBlue
                    )
                )

                Spacer(
                    modifier = Modifier.height(12.dp)
                )

                if (errorMessage.isNotBlank()) {

                    Text(
                        text = errorMessage,
                        color = ErrorRed,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        // --------------------------------------------------
        // ACTIONS
        // --------------------------------------------------

        Button(
            onClick = {

                when {

                    title.isBlank() -> {
                        errorMessage =
                            "Please enter the job title."
                    }

                    company.isBlank() -> {
                        errorMessage =
                            "Please enter the company name."
                    }

                    location.isBlank() -> {
                        errorMessage =
                            "Please enter the job location."
                    }

                    description.isBlank() -> {
                        errorMessage =
                            "Please enter the job description."
                    }

                    else -> {

                        jobViewModel.addJob(
                            title = title,
                            company = company,
                            location = location,
                            description = description
                        )

                        navController.popBackStack()
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = PrimaryBlue
            ),
            elevation = ButtonDefaults.buttonElevation(
                defaultElevation = 5.dp
            )
        ) {

            Text(
                text = "Publish Job",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        OutlinedButton(
            onClick = {
                navController.popBackStack()
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(16.dp)
        ) {

            Text(
                text = "Cancel",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = DarkText
            )
        }

        Spacer(
            modifier = Modifier.height(24.dp)
        )
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun AddJobScreenPreview() {

    val navController =
        rememberNavController()

    AddJobScreen(
        navController = navController
    )
}