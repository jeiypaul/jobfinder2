package com.example.jobfinder.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

import com.example.jobfinder.models.ApplicationViewModel
import com.example.jobfinder.models.JobViewModel
import com.example.jobfinder.models.ProfileViewModel

import com.example.jobfinder.ui.theme.screens.dashboard.LoginScreen
import com.example.jobfinder.ui.theme.screens.home.HomeScreen

import com.example.jobfinder.ui.theme.screens.jobs.AddJobScreen
import com.example.jobfinder.ui.theme.screens.jobs.ApplyJobScreen
import com.example.jobfinder.ui.theme.screens.jobs.EmployerApplicationsScreen
import com.example.jobfinder.ui.theme.screens.jobs.JobDetailsScreen
import com.example.jobfinder.ui.theme.screens.jobs.JobsScreen
import com.example.jobfinder.ui.theme.screens.jobs.MyApplicationsScreen

import com.example.jobfinder.ui.theme.screens.profile.EditProfileScreen
import com.example.jobfinder.ui.theme.screens.profile.ProfileScreen

import com.example.jobfinder.ui.theme.screens.register.RegisterScreen
import com.example.jobfinder.ui.theme.screens.splash.SplashScreen

import com.google.firebase.auth.FirebaseAuth
@Composable
fun AppNavHost(
    navController: NavHostController =
        rememberNavController()
) {

    NavHost(
        navController = navController,
        startDestination = ROUTE_SPLASH
    ) {

        // ==================================================
        // SPLASH
        // ==================================================

        composable(ROUTE_SPLASH) {

            SplashScreen(
                onFinished = {

                    val destination =
                        if (
                            FirebaseAuth
                                .getInstance()
                                .currentUser != null
                        ) {
                            ROUTE_HOME
                        } else {
                            ROUTE_LOGIN
                        }

                    navController.navigate(
                        destination
                    ) {
                        popUpTo(
                            ROUTE_SPLASH
                        ) {
                            inclusive = true
                        }

                        launchSingleTop = true
                    }
                }
            )
        }


        // ==================================================
        // LOGIN
        // ==================================================

        composable(ROUTE_LOGIN) {

            LoginScreen(
                navController = navController
            )
        }


        // ==================================================
        // REGISTER
        // ==================================================

        composable(ROUTE_REGISTER) {

            RegisterScreen(
                navController = navController
            )
        }


        // ==================================================
        // HOME
        // ==================================================

        composable(ROUTE_HOME) {

            HomeScreen(
                navController = navController
            )
        }


        // ==================================================
        // JOBS
        // ==================================================

        composable(ROUTE_JOBS) {

            val jobViewModel: JobViewModel =
                viewModel()

            JobsScreen(
                navController = navController,
                jobViewModel = jobViewModel
            )
        }


        // ==================================================
        // ADD JOB
        // ==================================================

        composable(ROUTE_ADD_JOB) {

            val jobViewModel: JobViewModel =
                viewModel()

            AddJobScreen(
                navController = navController,
                jobViewModel = jobViewModel
            )
        }


        // ==================================================
        // JOB DETAILS
        // ==================================================

        composable(
            route = "$ROUTE_JOB_DETAILS/{jobId}"
        ) { backStackEntry ->

            val jobId =
                backStackEntry.arguments
                    ?.getString("jobId")
                    ?.toIntOrNull()

            if (jobId != null) {

                val jobViewModel: JobViewModel =
                    viewModel()

                JobDetailsScreen(
                    jobId = jobId,
                    navController = navController,
                    jobViewModel = jobViewModel
                )
            }
        }


        // ==================================================
        // APPLY FOR JOB
        // ==================================================

        composable(
            route = "$ROUTE_APPLY_JOB/{jobId}"
        ) { backStackEntry ->

            val jobId =
                backStackEntry.arguments
                    ?.getString("jobId")
                    ?.toIntOrNull()

            if (jobId != null) {

                val jobViewModel: JobViewModel =
                    viewModel()

                val applicationViewModel:
                        ApplicationViewModel =
                    viewModel()

                ApplyJobScreen(
                    jobId = jobId,
                    navController = navController,
                    jobViewModel = jobViewModel,
                    applicationViewModel =
                        applicationViewModel
                )
            }
        }


        // ==================================================
        // JOB SEEKER - MY APPLICATIONS
        // ==================================================

        composable(
            ROUTE_MY_APPLICATIONS
        ) {

            val applicationViewModel:
                    ApplicationViewModel =
                viewModel()

            MyApplicationsScreen(
                navController = navController,
                applicationViewModel =
                    applicationViewModel
            )
        }


        // ==================================================
        // EMPLOYER - VIEW APPLICANTS
        // ==================================================

        composable(
            ROUTE_EMPLOYER_APPLICATIONS
        ) {

            val applicationViewModel:
                    ApplicationViewModel =
                viewModel()

            EmployerApplicationsScreen(
                navController = navController,
                applicationViewModel =
                    applicationViewModel
            )
        }


        // ==================================================
        // PROFILE
        // ==================================================

        composable(
            ROUTE_PROFILE
        ) { backStackEntry ->

            val profileViewModel:
                    ProfileViewModel =
                viewModel(backStackEntry)

            ProfileScreen(
                navController = navController,
                profileViewModel =
                    profileViewModel
            )
        }


        // ==================================================
        // EDIT PROFILE
        // ==================================================

        composable(
            ROUTE_EDIT_PROFILE
        ) {

            val profileEntry =
                navController.getBackStackEntry(
                    ROUTE_PROFILE
                )

            val profileViewModel:
                    ProfileViewModel =
                viewModel(profileEntry)

            EditProfileScreen(
                navController = navController,
                profileViewModel =
                    profileViewModel
            )
        }
    }
}