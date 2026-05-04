package com.example.petfinder.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(
    val route: String,
    val title: String,
    val icon: ImageVector
) {
    object Home : BottomNavItem("home", "Inicio", Icons.Default.Home)
    object NewReport : BottomNavItem("new_report", "Nuevo reporte", Icons.Default.AddCircle)
    object Profile : BottomNavItem("profile", "Perfil", Icons.Default.Person)
}