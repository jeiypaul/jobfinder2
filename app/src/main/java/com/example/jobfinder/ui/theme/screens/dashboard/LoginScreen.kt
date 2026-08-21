package com.example.jobfinder.ui.theme.screens.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.jobfinder.models.AuthUiState
import com.example.jobfinder.models.AuthViewModel
import com.example.jobfinder.navigation.ROUTE_HOME
import com.example.jobfinder.navigation.ROUTE_REGISTER

private val BackgroundColor = Color(0xFFF5F7FB)
private val PrimaryBlue = Color(0xFF2563EB)
private val DarkBlue = Color(0xFF173B8F)
private val SoftBlue = Color(0xFFEAF2FF)
private val DarkText = Color(0xFF172033)
private val GrayText = Color(0xFF6B7280)
private val BorderColor = Color(0xFFD9E1EE)
private val ErrorRed = Color(0xFFDC2626)

@Composable
fun LoginScreen(
    navController: NavHostController,
    authViewModel: AuthViewModel = viewModel()
) {
    var email by remember {
        mutableStateOf("")
    }

    var password by remember {
        mutableStateOf("")
    }

    var passwordVisible by remember {
        mutableStateOf(false)
    }

    val authState by
    authViewModel.authState.collectAsState()

    LaunchedEffect(authState) {
        if (authState is AuthUiState.Success) {

            navController.navigate(
                ROUTE_HOME
            ) {
                popUpTo(ROUTE_REGISTER) {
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
            .padding(
                horizontal = 20.dp,
                vertical = 18.dp
            ),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        // ==================================================
        // HEADER
        // ==================================================

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(215.dp)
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
                    .padding(24.dp)
            ) {

                Box(
                    modifier = Modifier
                        .size(54.dp)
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
                        imageVector =
                            Icons.Default.Work,
                        contentDescription =
                            "Job Finder",
                        tint = Color.White,
                        modifier = Modifier.size(30.dp)
                    )
                }

                Spacer(
                    modifier = Modifier.height(14.dp)
                )

                Text(
                    text = "Welcome Back",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White
                )

                Spacer(
                    modifier = Modifier.height(5.dp)
                )

                Text(
                    text =
                        "Sign in to continue to your Job Finder account.",
                    fontSize = 14.sp,
                    color =
                        Color.White.copy(
                            alpha = 0.86f
                        )
                )
            }
        }

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        // ==================================================
        // LOGIN CARD
        // ==================================================

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(26.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 3.dp
            )
        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text(
                    text = "Sign In",
                    fontSize = 21.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkText
                )

                Spacer(
                    modifier = Modifier.height(16.dp)
                )

                // --------------------------------------------------
                // EMAIL
                // --------------------------------------------------

                OutlinedTextField(
                    value = email,
                    onValueChange = {
                        email = it
                        authViewModel.clearState()
                    },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    label = {
                        Text("Email Address")
                    },
                    placeholder = {
                        Text("you@example.com")
                    },
                    leadingIcon = {
                        Icon(
                            imageVector =
                                Icons.Default.Email,
                            contentDescription = "Email"
                        )
                    },
                    shape = RoundedCornerShape(16.dp),
                    colors = loginFieldColors()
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
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    label = {
                        Text("Password")
                    },
                    placeholder = {
                        Text("Enter your password")
                    },
                    leadingIcon = {
                        Icon(
                            imageVector =
                                Icons.Default.Lock,
                            contentDescription =
                                "Password"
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
                                    if (passwordVisible) {
                                        Icons.Default.VisibilityOff
                                    } else {
                                        Icons.Default.Visibility
                                    },
                                contentDescription =
                                    if (passwordVisible) {
                                        "Hide password"
                                    } else {
                                        "Show password"
                                    }
                            )
                        }
                    },
                    visualTransformation =
                        if (passwordVisible) {
                            VisualTransformation.None
                        } else {
                            PasswordVisualTransformation()
                        },
                    shape = RoundedCornerShape(16.dp),
                    colors = loginFieldColors()
                )

                Spacer(
                    modifier = Modifier.height(18.dp)
                )

                // ==================================================
                // ERROR
                // ==================================================

                if (authState is AuthUiState.Error) {

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(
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
                            fontWeight = FontWeight.Medium
                        )
                    }

                    Spacer(
                        modifier = Modifier.height(12.dp)
                    )
                }

                // ==================================================
                // SIGN IN
                // ==================================================

                Button(
                    onClick = {

                        authViewModel.login(
                            email = email,
                            password = password,
                            onSuccess = {}
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PrimaryBlue
                    ),
                    enabled =
                        authState !is AuthUiState.Loading
                ) {

                    if (
                        authState is AuthUiState.Loading
                    ) {

                        CircularProgressIndicator(
                            modifier = Modifier.size(23.dp),
                            color = Color.White,
                            strokeWidth = 2.5.dp
                        )

                    } else {

                        Icon(
                            imageVector =
                                Icons.Default.Work,
                            contentDescription = null,
                            modifier =
                                Modifier.size(20.dp)
                        )

                        Spacer(
                            modifier =
                                Modifier.size(8.dp)
                        )

                        Text(
                            text = "Sign In",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        Spacer(
            modifier = Modifier.height(14.dp)
        )

        // ==================================================
        // REGISTER
        // ==================================================

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = SoftBlue
            )
        ) {

            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment =
                    Alignment.CenterHorizontally
            ) {

                Text(
                    text = "New to Job Finder?",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkText
                )

                Spacer(
                    modifier = Modifier.height(4.dp)
                )

                Text(
                    text =
                        "Create a Job Seeker or Employer account.",
                    fontSize = 12.sp,
                    color = GrayText
                )

                Spacer(
                    modifier = Modifier.height(6.dp)
                )

                TextButton(
                    onClick = {

                        navController.navigate(
                            ROUTE_REGISTER
                        ) {
                            launchSingleTop = true
                        }
                    }
                ) {

                    Text(
                        text = "Create Account",
                        color = PrimaryBlue,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        Text(
            text =
                "Your account role is loaded automatically after sign in.",
            fontSize = 11.sp,
            color = GrayText
        )
    }
}

// ==========================================================
// FIELD COLORS
// ==========================================================

@Composable
private fun loginFieldColors() =
    OutlinedTextFieldDefaults.colors(
        focusedBorderColor = PrimaryBlue,
        unfocusedBorderColor = BorderColor,
        focusedLabelColor = PrimaryBlue,
        cursorColor = PrimaryBlue
    )

// ==========================================================
// PREVIEW
// ==========================================================

@Preview(
    showBackground = true,
    showSystemUi = true,
    backgroundColor = 0xFFF5F7FB
)
@Composable
fun LoginScreenPreview() {

    LoginPreviewContent()
}

@Composable
private fun LoginPreviewContent() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .padding(20.dp)
    ) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(215.dp)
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
                    .padding(24.dp)
            ) {

                Icon(
                    imageVector =
                        Icons.Default.Work,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(42.dp)
                )

                Spacer(
                    modifier = Modifier.height(12.dp)
                )

                Text(
                    text = "Welcome Back",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White
                )

                Spacer(
                    modifier = Modifier.height(5.dp)
                )

                Text(
                    text =
                        "Sign in to continue to your Job Finder account.",
                    fontSize = 13.sp,
                    color =
                        Color.White.copy(
                            alpha = 0.86f
                        )
                )
            }
        }

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(26.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 3.dp
            )
        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text(
                    text = "Sign In",
                    fontSize = 21.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkText
                )

                Spacer(
                    modifier = Modifier.height(16.dp)
                )

                OutlinedTextField(
                    value = "",
                    onValueChange = {},
                    modifier = Modifier.fillMaxWidth(),
                    enabled = false,
                    label = {
                        Text("Email Address")
                    },
                    leadingIcon = {
                        Icon(
                            imageVector =
                                Icons.Default.Email,
                            contentDescription = null
                        )
                    },
                    shape = RoundedCornerShape(16.dp)
                )

                Spacer(
                    modifier = Modifier.height(14.dp)
                )

                OutlinedTextField(
                    value = "",
                    onValueChange = {},
                    modifier = Modifier.fillMaxWidth(),
                    enabled = false,
                    label = {
                        Text("Password")
                    },
                    leadingIcon = {
                        Icon(
                            imageVector =
                                Icons.Default.Lock,
                            contentDescription = null
                        )
                    },
                    shape = RoundedCornerShape(16.dp)
                )

                Spacer(
                    modifier = Modifier.height(18.dp)
                )

                Button(
                    onClick = {},
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PrimaryBlue
                    )
                ) {

                    Icon(
                        imageVector =
                            Icons.Default.Work,
                        contentDescription = null
                    )

                    Spacer(
                        modifier = Modifier.size(8.dp)
                    )

                    Text(
                        text = "Sign In",
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(
            modifier = Modifier.height(14.dp)
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = SoftBlue
            )
        ) {

            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment =
                    Alignment.CenterHorizontally
            ) {

                Text(
                    text = "New to Job Finder?",
                    fontWeight = FontWeight.Bold,
                    color = DarkText
                )

                Text(
                    text =
                        "Create a Job Seeker or Employer account.",
                    fontSize = 12.sp,
                    color = GrayText
                )

                TextButton(
                    onClick = {}
                ) {
                    Text(
                        text = "Create Account",
                        color = PrimaryBlue,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}