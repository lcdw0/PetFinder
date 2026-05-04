package com.example.petfinder.ui.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.petfinder.ui.screen.AuthScreen
import com.example.petfinder.ui.screen.CreateReportScreen
import com.example.petfinder.ui.screen.EditPostScreen
import com.example.petfinder.ui.screen.EditProfileScreen
import com.example.petfinder.ui.screen.HomeScreen
import com.example.petfinder.ui.screen.MyPostsScreen
import com.example.petfinder.ui.screen.ProfileScreen
import com.example.petfinder.ui.screen.RegisterScreen
import com.example.petfinder.ui.screen.ReportDetailScreen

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
                    navController.navigate("main") {
                        popUpTo("auth") { inclusive = true }
                    }
                },
                onRegisterClick = {
                    navController.navigate("register")
                }
            )
        }

        composable("register") {
            RegisterScreen(
                onCreateAccountClick = {
                    navController.navigate("main") {
                        popUpTo("auth") { inclusive = true }
                    }
                },
                onBackToLoginClick = {
                    navController.popBackStack()
                }
            )
        }

        composable("main") {
            MainScreen(
                onLogoutClick = {
                    navController.navigate("auth") {
                        popUpTo("main") { inclusive = true }
                    }
                }
            )
        }
    }
}

@Composable
fun MainScreen(
    onLogoutClick: () -> Unit
) {
    val bottomNavController = rememberNavController()

    val items = listOf(
        BottomNavItem.Home,
        BottomNavItem.NewReport,
        BottomNavItem.Profile
    )

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = Color.White,
                tonalElevation = 6.dp
            ) {
                val navBackStackEntry =
                    bottomNavController.currentBackStackEntryAsState().value

                val currentRoute = navBackStackEntry?.destination?.route

                items.forEach { item ->
                    val isSelected = currentRoute == item.route

                    NavigationBarItem(
                        selected = isSelected,
                        onClick = {
                            bottomNavController.navigate(item.route) {
                                popUpTo(
                                    bottomNavController.graph.findStartDestination().id
                                ) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = {
                            if (item == BottomNavItem.NewReport) {
                                Box(
                                    modifier = Modifier
                                        .size(50.dp)
                                        .background(
                                            color = Color(0xFF1B5E4B),
                                            shape = CircleShape
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = item.icon,
                                        contentDescription = item.title,
                                        tint = Color.White
                                    )
                                }
                            } else {
                                Icon(
                                    imageVector = item.icon,
                                    contentDescription = item.title,
                                    tint = if (isSelected) {
                                        Color(0xFF1B5E4B)
                                    } else {
                                        Color.Gray
                                    }
                                )
                            }
                        },
                        label = {
                            if (item != BottomNavItem.NewReport) {
                                Text(
                                    text = item.title,
                                    color = if (isSelected) {
                                        Color(0xFF1B5E4B)
                                    } else {
                                        Color.Gray
                                    }
                                )
                            }
                        },
                        alwaysShowLabel = true
                    )
                }
            }
        }
    ) { innerPadding ->

        NavHost(
            navController = bottomNavController,
            startDestination = BottomNavItem.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(BottomNavItem.Home.route) {
                HomeScreen(
                    onReportClick = {
                        bottomNavController.navigate("report_detail")
                    }
                )
            }

            composable(BottomNavItem.NewReport.route) {
                CreateReportScreen(
                    onSaveReportClick = {
                        bottomNavController.navigate(BottomNavItem.Home.route)
                    },
                    onBackClick = {
                        bottomNavController.navigate(BottomNavItem.Home.route)
                    }
                )
            }

            composable(BottomNavItem.Profile.route) {
                ProfileScreen(
                    onEditProfileClick = {
                        bottomNavController.navigate("edit_profile")
                    },
                    onMyPostsClick = {
                        bottomNavController.navigate("my_posts")
                    },
                    onLogoutClick = onLogoutClick
                )
            }

            composable("report_detail") {
                ReportDetailScreen(
                    onBackClick = {
                        bottomNavController.popBackStack()
                    }
                )
            }

            composable("my_posts") {
                MyPostsScreen(
                    onBackClick = {
                        bottomNavController.popBackStack()
                    },
                    onEditPostClick = {
                        bottomNavController.navigate("edit_post")
                    }
                )
            }

            composable("edit_post") {
                EditPostScreen(
                    onBackClick = {
                        bottomNavController.popBackStack()
                    }
                )
            }

            composable("edit_profile") {
                EditProfileScreen(
                    onBackClick = {
                        bottomNavController.popBackStack()
                    }
                )
            }
        }
    }
}