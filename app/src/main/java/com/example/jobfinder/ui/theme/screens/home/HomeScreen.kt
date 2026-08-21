package com.example.jobfinder.ui.theme.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import com.example.jobfinder.data.UserRole
import com.example.jobfinder.models.AuthViewModel
import com.example.jobfinder.navigation.ROUTE_ADD_JOB
import com.example.jobfinder.navigation.ROUTE_EMPLOYER_APPLICATIONS
import com.example.jobfinder.navigation.ROUTE_JOBS
import com.example.jobfinder.navigation.ROUTE_MY_APPLICATIONS
import com.example.jobfinder.navigation.ROUTE_PROFILE

private val BackgroundColor = Color(0xFFF5F7FB)
private val PrimaryBlue = Color(0xFF2563EB)
private val DarkBlue = Color(0xFF173B8F)
private val SoftBlue = Color(0xFFEAF2FF)
private val DarkText = Color(0xFF172033)
private val GrayText = Color(0xFF6B7280)
private val SoftWhite = Color(0xFFF9FBFF)

@Composable
fun HomeScreen(
    navController: NavHostController,
    authViewModel: AuthViewModel = viewModel()
) {
    val role by authViewModel.userRole.collectAsState()

    LaunchedEffect(Unit) {
        authViewModel.loadUserRole()
    }

    when (role) {
        UserRole.JOB_SEEKER -> {
            JobSeekerHome(
                navController = navController
            )
        }

        UserRole.EMPLOYER -> {
            EmployerHome(
                navController = navController
            )
        }

        else -> {
            LoadingHome()
        }
    }
}

@Composable
private fun LoadingHome() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            CircularProgressIndicator(
                color = PrimaryBlue,
                strokeWidth = 3.dp
            )

            Spacer(
                modifier = Modifier.height(14.dp)
            )

            Text(
                text = "Loading your dashboard...",
                color = GrayText,
                fontSize = 14.sp
            )
        }
    }
}

@Composable
private fun JobSeekerHome(
    navController: NavHostController
) {
    HomeContent(
        roleLabel = "JOB SEEKER",
        title = "Find Your Next Job",
        subtitle = "Discover opportunities that match your skills and goals.",
        headerIcon = Icons.Default.Work
    ) {

        HomeActionCard(
            icon = Icons.Default.Work,
            title = "Find Jobs",
            description = "Browse available jobs and explore new opportunities.",
            onClick = {
                navController.navigate(ROUTE_JOBS)
            }
        )

        Spacer(
            modifier = Modifier.height(14.dp)
        )

        HomeActionCard(
            icon = Icons.Default.Person,
            title = "My Applications",
            description = "Track applications and check their current status.",
            onClick = {
                navController.navigate(
                    ROUTE_MY_APPLICATIONS
                )
            }
        )

        Spacer(
            modifier = Modifier.height(14.dp)
        )

        HomeActionCard(
            icon = Icons.Default.Person,
            title = "My Profile",
            description = "View and update your personal information.",
            onClick = {
                navController.navigate(
                    ROUTE_PROFILE
                )
            }
        )
    }
}

@Composable
private fun EmployerHome(
    navController: NavHostController
) {
    HomeContent(
        roleLabel = "EMPLOYER",
        title = "Employer Dashboard",
        subtitle = "Post jobs, manage opportunities and review applicants.",
        headerIcon = Icons.Default.Business
    ) {

        HomeActionCard(
            icon = Icons.Default.Work,
            title = "Post a Job",
            description = "Create and publish a new job opportunity.",
            onClick = {
                navController.navigate(
                    ROUTE_ADD_JOB
                )
            }
        )

        Spacer(
            modifier = Modifier.height(14.dp)
        )

        HomeActionCard(
            icon = Icons.Default.Person,
            title = "View Applicants",
            description = "Review applications and manage candidates.",
            onClick = {
                navController.navigate(
                    ROUTE_EMPLOYER_APPLICATIONS
                )
            }
        )

        Spacer(
            modifier = Modifier.height(14.dp)
        )

        HomeActionCard(
            icon = Icons.Default.Work,
            title = "My Jobs",
            description = "View and manage the jobs you have published.",
            onClick = {
                navController.navigate(
                    ROUTE_JOBS
                )
            }
        )

        Spacer(
            modifier = Modifier.height(14.dp)
        )

        HomeActionCard(
            icon = Icons.Default.Person,
            title = "My Profile",
            description = "View and update your employer profile.",
            onClick = {
                navController.navigate(
                    ROUTE_PROFILE
                )
            }
        )
    }
}

@Composable
private fun HomeContent(
    roleLabel: String,
    title: String,
    subtitle: String,
    headerIcon: ImageVector,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .padding(
                horizontal = 20.dp,
                vertical = 18.dp
            )
    ) {

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        // --------------------------------------------------
        // HEADER
        // --------------------------------------------------

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
                .clip(
                    RoundedCornerShape(30.dp)
                )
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

                Box(
                    modifier = Modifier
                        .size(52.dp)
                        .clip(
                            RoundedCornerShape(16.dp)
                        )
                        .background(
                            Color.White.copy(
                                alpha = 0.16f
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = headerIcon,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(28.dp)
                    )
                }

                Spacer(
                    modifier = Modifier.height(14.dp)
                )

                Text(
                    text = roleLabel,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White.copy(
                        alpha = 0.72f
                    )
                )

                Spacer(
                    modifier = Modifier.height(5.dp)
                )

                Text(
                    text = title,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White
                )

                Spacer(
                    modifier = Modifier.height(6.dp)
                )

                Text(
                    text = subtitle,
                    fontSize = 14.sp,
                    lineHeight = 20.sp,
                    color = Color.White.copy(
                        alpha = 0.86f
                    )
                )
            }
        }

        Spacer(
            modifier = Modifier.height(22.dp)
        )

        // --------------------------------------------------
        // SECTION TITLE
        // --------------------------------------------------

        Text(
            text = "Quick Actions",
            fontSize = 21.sp,
            fontWeight = FontWeight.Bold,
            color = DarkText
        )

        Spacer(
            modifier = Modifier.height(4.dp)
        )

        Text(
            text = "Choose what you would like to do.",
            fontSize = 13.sp,
            color = GrayText
        )

        Spacer(
            modifier = Modifier.height(14.dp)
        )

        Column(
            modifier = Modifier.fillMaxWidth(),
            content = content
        )
    }
}

@Composable
private fun HomeActionCard(
    icon: ImageVector,
    title: String,
    description: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 3.dp
        ),
        onClick = onClick
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(
                        RoundedCornerShape(16.dp)
                    )
                    .background(SoftBlue),
                contentAlignment = Alignment.Center
            ) {

                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = PrimaryBlue,
                    modifier = Modifier.size(27.dp)
                )
            }

            Spacer(
                modifier = Modifier.size(14.dp)
            )

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = title,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkText
                )

                Spacer(
                    modifier = Modifier.height(4.dp)
                )

                Text(
                    text = description,
                    fontSize = 13.sp,
                    lineHeight = 18.sp,
                    color = GrayText
                )
            }

            Spacer(
                modifier = Modifier.size(8.dp)
            )

            IconButton(
                onClick = onClick,
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(SoftBlue)
            ) {
                Icon(
                    imageVector =
                        Icons.Default.KeyboardArrowRight,
                    contentDescription = "Open",
                    tint = PrimaryBlue
                )
            }
        }
    }
}

// ==========================================================
// PREVIEWS
// ==========================================================

@Preview(
    showBackground = true,
    showSystemUi = true,
    backgroundColor = 0xFFF5F7FB
)
@Composable
fun EmployerHomePreview() {
    HomeContent(
        roleLabel = "EMPLOYER",
        title = "Employer Dashboard",
        subtitle =
            "Post jobs, manage opportunities and review applicants.",
        headerIcon = Icons.Default.Business
    ) {

        HomeActionCard(
            icon = Icons.Default.Work,
            title = "Post a Job",
            description =
                "Create and publish a new job opportunity.",
            onClick = {}
        )

        Spacer(
            modifier = Modifier.height(14.dp)
        )

        HomeActionCard(
            icon = Icons.Default.Person,
            title = "View Applicants",
            description =
                "Review applications and manage candidates.",
            onClick = {}
        )

        Spacer(
            modifier = Modifier.height(14.dp)
        )

        HomeActionCard(
            icon = Icons.Default.Work,
            title = "My Jobs",
            description =
                "View and manage the jobs you have published.",
            onClick = {}
        )

        Spacer(
            modifier = Modifier.height(14.dp)
        )

        HomeActionCard(
            icon = Icons.Default.Person,
            title = "My Profile",
            description =
                "View and update your employer profile.",
            onClick = {}
        )
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true,
    backgroundColor = 0xFFF5F7FB
)
@Composable
fun JobSeekerHomePreview() {
    HomeContent(
        roleLabel = "JOB SEEKER",
        title = "Find Your Next Job",
        subtitle =
            "Discover opportunities that match your skills and goals.",
        headerIcon = Icons.Default.Work
    ) {

        HomeActionCard(
            icon = Icons.Default.Work,
            title = "Find Jobs",
            description =
                "Browse available jobs and explore new opportunities.",
            onClick = {}
        )

        Spacer(
            modifier = Modifier.height(14.dp)
        )

        HomeActionCard(
            icon = Icons.Default.Person,
            title = "My Applications",
            description =
                "Track applications and check their current status.",
            onClick = {}
        )

        Spacer(
            modifier = Modifier.height(14.dp)
        )

        HomeActionCard(
            icon = Icons.Default.Person,
            title = "My Profile",
            description =
                "View and update your personal information.",
            onClick = {}
        )
    }
}