package com.example.petfinder.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.petfinder.ui.screen.AuthScreen
import com.example.petfinder.ui.screen.CreateReportScreen
import com.example.petfinder.ui.screen.HomeScreen
import com.example.petfinder.ui.screen.ProfileScreen
import com.example.petfinder.ui.screen.ReportDetailScreen
import com.example.petfinder.ui.screen.AuthScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "auth"
    ) {
        composable("auth") {
            AuthScreen(
                onLoginClick = {
                    navController.navigate("home") {
                        popUpTo("auth") { inclusive = true }
                    }
                }
            )
        }

        composable("home") {
            HomeScreen(
                onCreateReportClick = {
                    navController.navigate("create_report")
                },
                onReportClick = {
                    navController.navigate("report_detail")
                },
                onProfileClick = {
                    navController.navigate("profile")
                }
            )
        }

        composable("create_report") {
            CreateReportScreen(
                onSaveReportClick = {
                    navController.navigate("home") {
                        popUpTo("home") { inclusive = false }
                    }
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable("report_detail") {
            ReportDetailScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable("profile") {
            ProfileScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                onLogoutClick = {
                    navController.navigate("auth") {
                        popUpTo("home") { inclusive = true }
                    }
                }
            )
        }
    }
}