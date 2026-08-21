package com.example.jobfinder.ui.theme.screens.register

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.jobfinder.data.UserRole
import com.example.jobfinder.models.AuthUiState
import com.example.jobfinder.models.AuthViewModel
import com.example.jobfinder.navigation.ROUTE_HOME
import com.example.jobfinder.navigation.ROUTE_LOGIN

private val BackgroundColor = Color(0xFFF5F7FB)
private val PrimaryBlue = Color(0xFF2563EB)
private val DarkBlue = Color(0xFF173B8F)
private val SoftBlue = Color(0xFFEAF2FF)
private val DarkText = Color(0xFF172033)
private val GrayText = Color(0xFF6B7280)
private val BorderColor = Color(0xFFD9E1EE)
private val ErrorRed = Color(0xFFDC2626)
private val SuccessGreen = Color(0xFF168A4A)

@Composable
fun RegisterScreen(
    navController: NavHostController,
    authViewModel: AuthViewModel = viewModel()
) {
    var fullName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    var selectedRole by remember {
        mutableStateOf(UserRole.JOB_SEEKER)
    }

    var passwordVisible by remember {
        mutableStateOf(false)
    }

    var confirmPasswordVisible by remember {
        mutableStateOf(false)
    }

    val authState by
    authViewModel.authState.collectAsState()

    LaunchedEffect(authState) {

        if (authState is AuthUiState.Success) {

            navController.navigate(
                ROUTE_HOME
            ) {
                popUpTo(ROUTE_LOGIN) {
                    inclusive = true
                }

                launchSingleTop = true
            }

            authViewModel.clearState()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .verticalScroll(
                rememberScrollState()
            )
            .padding(
                horizontal = 20.dp,
                vertical = 18.dp
            )
    ) {

        // ==================================================
        // HEADER
        // ==================================================

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(190.dp)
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
                    .align(
                        Alignment.BottomStart
                    )
                    .padding(24.dp)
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
                    contentAlignment =
                        Alignment.Center
                ) {

                    Icon(
                        imageVector =
                            Icons.Default.Work,
                        contentDescription =
                            "Job Finder",
                        tint = Color.White,
                        modifier =
                            Modifier.size(28.dp)
                    )
                }

                Spacer(
                    modifier = Modifier.height(14.dp)
                )

                Text(
                    text = "Create Account",
                    fontSize = 28.sp,
                    fontWeight =
                        FontWeight.ExtraBold,
                    color = Color.White
                )

                Spacer(
                    modifier = Modifier.height(4.dp)
                )

                Text(
                    text =
                        "Join Job Finder and discover your next opportunity.",
                    fontSize = 14.sp,
                    color =
                        Color.White.copy(
                            alpha = 0.86f
                        )
                )
            }
        }

        Spacer(
            modifier = Modifier.height(22.dp)
        )

        // ==================================================
        // FORM CARD
        // ==================================================

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape =
                RoundedCornerShape(26.dp),
            colors =
                CardDefaults.cardColors(
                    containerColor =
                        Color.White
                ),
            elevation =
                CardDefaults.cardElevation(
                    defaultElevation = 3.dp
                )
        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text(
                    text = "Personal Information",
                    fontSize = 20.sp,
                    fontWeight =
                        FontWeight.Bold,
                    color = DarkText
                )

                Spacer(
                    modifier = Modifier.height(16.dp)
                )

                // --------------------------------------------------
                // FULL NAME
                // --------------------------------------------------

                RegisterField(
                    value = fullName,
                    onValueChange = {
                        fullName = it
                        authViewModel.clearState()
                    },
                    label = "Full Name",
                    placeholder = "Enter your full name",
                    icon = Icons.Default.Person
                )

                Spacer(
                    modifier = Modifier.height(14.dp)
                )

                // --------------------------------------------------
                // EMAIL
                // --------------------------------------------------

                RegisterField(
                    value = email,
                    onValueChange = {
                        email = it
                        authViewModel.clearState()
                    },
                    label = "Email Address",
                    placeholder = "you@example.com",
                    icon = Icons.Default.Email
                )

                Spacer(
                    modifier = Modifier.height(14.dp)
                )

                // --------------------------------------------------
                // PASSWORD
                // --------------------------------------------------

                OutlinedTextField(
                    value = password,
                    onValueChange = {
                        password = it
                        authViewModel.clearState()
                    },
                    modifier =
                        Modifier.fillMaxWidth(),
                    singleLine = true,
                    label = {
                        Text("Password")
                    },
                    placeholder = {
                        Text("Minimum 6 characters")
                    },
                    leadingIcon = {
                        Icon(
                            imageVector =
                                Icons.Default.Lock,
                            contentDescription = null
                        )
                    },
                    trailingIcon = {

                        IconButton(
                            onClick = {
                                passwordVisible =
                                    !passwordVisible
                            }
                        ) {

                            Icon(
                                imageVector =
                                    if (passwordVisible)
                                        Icons.Default.VisibilityOff
                                    else
                                        Icons.Default.Visibility,
                                contentDescription =
                                    if (passwordVisible)
                                        "Hide password"
                                    else
                                        "Show password"
                            )
                        }
                    },
                    visualTransformation =
                        if (passwordVisible)
                            VisualTransformation.None
                        else
                            PasswordVisualTransformation(),
                    shape =
                        RoundedCornerShape(16.dp),
                    colors =
                        registerFieldColors()
                )

                Spacer(
                    modifier = Modifier.height(14.dp)
                )

                // --------------------------------------------------
                // CONFIRM PASSWORD
                // --------------------------------------------------

                OutlinedTextField(
                    value = confirmPassword,
                    onValueChange = {
                        confirmPassword = it
                        authViewModel.clearState()
                    },
                    modifier =
                        Modifier.fillMaxWidth(),
                    singleLine = true,
                    label = {
                        Text("Confirm Password")
                    },
                    placeholder = {
                        Text("Re-enter your password")
                    },
                    leadingIcon = {
                        Icon(
                            imageVector =
                                Icons.Default.Lock,
                            contentDescription = null
                        )
                    },
                    trailingIcon = {

                        IconButton(
                            onClick = {
                                confirmPasswordVisible =
                                    !confirmPasswordVisible
                            }
                        ) {

                            Icon(
                                imageVector =
                                    if (
                                        confirmPasswordVisible
                                    ) {
                                        Icons.Default.VisibilityOff
                                    } else {
                                        Icons.Default.Visibility
                                    },
                                contentDescription =
                                    if (
                                        confirmPasswordVisible
                                    ) {
                                        "Hide password"
                                    } else {
                                        "Show password"
                                    }
                            )
                        }
                    },
                    visualTransformation =
                        if (confirmPasswordVisible)
                            VisualTransformation.None
                        else
                            PasswordVisualTransformation(),
                    shape =
                        RoundedCornerShape(16.dp),
                    colors =
                        registerFieldColors()
                )

                Spacer(
                    modifier = Modifier.height(24.dp)
                )

                // ==================================================
                // ACCOUNT TYPE
                // ==================================================

                Text(
                    text = "Choose Account Type",
                    fontSize = 19.sp,
                    fontWeight =
                        FontWeight.Bold,
                    color = DarkText
                )

                Spacer(
                    modifier = Modifier.height(4.dp)
                )

                Text(
                    text =
                        "Select how you will use Job Finder.",
                    fontSize = 13.sp,
                    color = GrayText
                )

                Spacer(
                    modifier = Modifier.height(14.dp)
                )

                Row(
                    modifier =
                        Modifier.fillMaxWidth(),
                    horizontalArrangement =
                        Arrangement.spacedBy(12.dp)
                ) {

                    RoleCard(
                        modifier =
                            Modifier.weight(1f),
                        selected =
                            selectedRole ==
                                    UserRole.JOB_SEEKER,
                        icon =
                            Icons.Default.Person,
                        title =
                            "Job Seeker",
                        description =
                            "Find and apply for jobs.",
                        onClick = {
                            selectedRole =
                                UserRole.JOB_SEEKER
                        }
                    )

                    RoleCard(
                        modifier =
                            Modifier.weight(1f),
                        selected =
                            selectedRole ==
                                    UserRole.EMPLOYER,
                        icon =
                            Icons.Default.Business,
                        title =
                            "Employer",
                        description =
                            "Post jobs and manage applicants.",
                        onClick = {
                            selectedRole =
                                UserRole.EMPLOYER
                        }
                    )
                }

                Spacer(
                    modifier = Modifier.height(18.dp)
                )

                // ==================================================
                // ERROR
                // ==================================================

                if (
                    authState is AuthUiState.Error
                ) {

                    Card(
                        modifier =
                            Modifier.fillMaxWidth(),
                        shape =
                            RoundedCornerShape(14.dp),
                        colors =
                            CardDefaults.cardColors(
                                containerColor =
                                    Color(0xFFFFF0F0)
                            )
                    ) {

                        Text(
                            text =
                                (
                                        authState
                                                as AuthUiState.Error
                                        ).message,
                            modifier =
                                Modifier.padding(14.dp),
                            fontSize = 13.sp,
                            color = ErrorRed,
                            fontWeight =
                                FontWeight.Medium
                        )
                    }

                    Spacer(
                        modifier =
                            Modifier.height(12.dp)
                    )
                }

                // ==================================================
                // REGISTER BUTTON
                // ==================================================

                Button(
                    onClick = {

                        authViewModel.register(
                            fullName =
                                fullName,
                            email =
                                email,
                            password =
                                password,
                            confirmPassword =
                                confirmPassword,
                            role =
                                selectedRole,
                            onSuccess = {}
                        )
                    },
                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                    shape =
                        RoundedCornerShape(16.dp),
                    colors =
                        ButtonDefaults.buttonColors(
                            containerColor =
                                PrimaryBlue
                        ),
                    enabled =
                        authState !is
                                AuthUiState.Loading
                ) {

                    if (
                        authState is
                                AuthUiState.Loading
                    ) {

                        CircularProgressIndicator(
                            modifier =
                                Modifier.size(23.dp),
                            color = Color.White,
                            strokeWidth = 2.5.dp
                        )

                    } else {

                        Icon(
                            imageVector =
                                Icons.Default.CheckCircle,
                            contentDescription =
                                null,
                            modifier =
                                Modifier.size(20.dp)
                        )

                        Spacer(
                            modifier =
                                Modifier.size(8.dp)
                        )

                        Text(
                            text =
                                "Create Account",
                            fontSize =
                                16.sp,
                            fontWeight =
                                FontWeight.Bold
                        )
                    }
                }
            }
        }

        Spacer(
            modifier = Modifier.height(14.dp)
        )

        // ==================================================
        // LOGIN LINK
        // ==================================================

        TextButton(
            onClick = {
                navController.navigate(
                    ROUTE_LOGIN
                ) {
                    launchSingleTop = true
                }
            },
            modifier =
                Modifier.fillMaxWidth()
        ) {

            Text(
                text =
                    "Already have an account? Sign in",
                color = PrimaryBlue,
                fontWeight =
                    FontWeight.SemiBold
            )
        }

        Spacer(
            modifier = Modifier.height(16.dp)
        )
    }
}

// ==========================================================
// REGISTER FIELD
// ==========================================================

@Composable
private fun RegisterField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String,
    icon: ImageVector
) {

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier =
            Modifier.fillMaxWidth(),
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
                contentDescription = null
            )
        },
        shape =
            RoundedCornerShape(16.dp),
        colors =
            registerFieldColors()
    )
}

// ==========================================================
// FIELD COLORS
// ==========================================================

@Composable
private fun registerFieldColors() =
    OutlinedTextFieldDefaults.colors(
        focusedBorderColor =
            PrimaryBlue,
        unfocusedBorderColor =
            BorderColor,
        focusedLabelColor =
            PrimaryBlue,
        cursorColor =
            PrimaryBlue
    )

// ==========================================================
// ROLE CARD
// ==========================================================

@Composable
private fun RoleCard(
    selected: Boolean,
    icon: ImageVector,
    title: String,
    description: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {

    val background =
        if (selected)
            SoftBlue
        else
            Color.White

    val border =
        if (selected)
            PrimaryBlue
        else
            BorderColor

    Card(
        modifier =
            modifier
                .height(145.dp)
                .border(
                    width =
                        if (selected)
                            2.dp
                        else
                            1.dp,
                    color = border,
                    shape =
                        RoundedCornerShape(20.dp)
                ),
        shape =
            RoundedCornerShape(20.dp),
        colors =
            CardDefaults.cardColors(
                containerColor =
                    background
            ),
        elevation =
            CardDefaults.cardElevation(
                defaultElevation =
                    if (selected)
                        3.dp
                    else
                        1.dp
            ),
        onClick = onClick
    ) {

        Column(
            modifier =
                Modifier.padding(16.dp),
            horizontalAlignment =
                Alignment.Start
        ) {

            Box(
                modifier =
                    Modifier
                        .size(44.dp)
                        .clip(
                            RoundedCornerShape(13.dp)
                        )
                        .background(
                            if (selected)
                                PrimaryBlue
                            else
                                SoftBlue
                        ),
                contentAlignment =
                    Alignment.Center
            ) {

                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint =
                        if (selected)
                            Color.White
                        else
                            PrimaryBlue
                )
            }

            Spacer(
                modifier =
                    Modifier.height(10.dp)
            )

            Text(
                text = title,
                fontSize = 15.sp,
                fontWeight =
                    FontWeight.Bold,
                color = DarkText
            )

            Spacer(
                modifier =
                    Modifier.height(4.dp)
            )

            Text(
                text = description,
                fontSize = 11.sp,
                lineHeight = 16.sp,
                color = GrayText
            )
        }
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
fun RegisterScreenPreview() {

    RegisterPreviewContent(
        navController =
            rememberNavController()
    )
}

@Composable
private fun RegisterPreviewContent(
    navController: NavHostController
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                BackgroundColor
            )
            .verticalScroll(
                rememberScrollState()
            )
            .padding(20.dp)
    ) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(190.dp)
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
                    .align(
                        Alignment.BottomStart
                    )
                    .padding(24.dp)
            ) {

                Icon(
                    imageVector =
                        Icons.Default.Work,
                    contentDescription = null,
                    tint = Color.White,
                    modifier =
                        Modifier.size(42.dp)
                )

                Spacer(
                    modifier =
                        Modifier.height(12.dp)
                )

                Text(
                    text = "Create Account",
                    fontSize = 28.sp,
                    fontWeight =
                        FontWeight.ExtraBold,
                    color = Color.White
                )

                Text(
                    text =
                        "Join Job Finder today",
                    color =
                        Color.White.copy(
                            alpha = 0.86f
                        )
                )
            }
        }

        Spacer(
            modifier =
                Modifier.height(22.dp)
        )

        Card(
            modifier =
                Modifier.fillMaxWidth(),
            shape =
                RoundedCornerShape(26.dp),
            colors =
                CardDefaults.cardColors(
                    containerColor =
                        Color.White
                ),
            elevation =
                CardDefaults.cardElevation(
                    defaultElevation = 3.dp
                )
        ) {

            Column(
                modifier =
                    Modifier.padding(20.dp)
            ) {

                Text(
                    text =
                        "Personal Information",
                    fontSize = 20.sp,
                    fontWeight =
                        FontWeight.Bold,
                    color = DarkText
                )

                Spacer(
                    modifier =
                        Modifier.height(16.dp)
                )

                RegisterField(
                    value = "",
                    onValueChange = {},
                    label = "Full Name",
                    placeholder =
                        "Enter your full name",
                    icon =
                        Icons.Default.Person
                )

                Spacer(
                    modifier =
                        Modifier.height(14.dp)
                )

                RegisterField(
                    value = "",
                    onValueChange = {},
                    label = "Email Address",
                    placeholder =
                        "you@example.com",
                    icon =
                        Icons.Default.Email
                )

                Spacer(
                    modifier =
                        Modifier.height(14.dp)
                )

                RegisterField(
                    value = "••••••••",
                    onValueChange = {},
                    label = "Password",
                    placeholder = "",
                    icon =
                        Icons.Default.Lock
                )

                Spacer(
                    modifier =
                        Modifier.height(22.dp)
                )

                Text(
                    text =
                        "Choose Account Type",
                    fontSize = 19.sp,
                    fontWeight =
                        FontWeight.Bold,
                    color = DarkText
                )

                Spacer(
                    modifier =
                        Modifier.height(12.dp)
                )

                Row(
                    modifier =
                        Modifier.fillMaxWidth(),
                    horizontalArrangement =
                        Arrangement.spacedBy(12.dp)
                ) {

                    RoleCard(
                        selected = true,
                        icon =
                            Icons.Default.Person,
                        title =
                            "Job Seeker",
                        description =
                            "Find and apply for jobs.",
                        modifier =
                            Modifier.weight(1f),
                        onClick = {}
                    )

                    RoleCard(
                        selected = false,
                        icon =
                            Icons.Default.Business,
                        title =
                            "Employer",
                        description =
                            "Post jobs and manage applicants.",
                        modifier =
                            Modifier.weight(1f),
                        onClick = {}
                    )
                }

                Spacer(
                    modifier =
                        Modifier.height(20.dp)
                )

                Button(
                    onClick = {},
                    modifier =
                        Modifier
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

                    Icon(
                        imageVector =
                            Icons.Default.CheckCircle,
                        contentDescription =
                            null
                    )

                    Spacer(
                        modifier =
                            Modifier.size(8.dp)
                    )

                    Text(
                        text =
                            "Create Account",
                        fontWeight =
                            FontWeight.Bold
                    )
                }
            }
        }

        TextButton(
            onClick = {},
            modifier =
                Modifier.fillMaxWidth()
        ) {

            Text(
                text =
                    "Already have an account? Sign in",
                color =
                    PrimaryBlue
            )
        }
    }
}