package com.santheconnect.app.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddLocation
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(
    val route: String,
    val label: String,
    val icon: ImageVector
) {
    object Home : BottomNavItem(NavRoutes.HOME, "Home", Icons.Filled.Home)
    object Map : BottomNavItem(NavRoutes.MAP, "Map", Icons.Filled.Map)
    object Add : BottomNavItem(NavRoutes.ADD_LOCATION, "Add", Icons.Filled.AddLocation)
    object Profile : BottomNavItem(NavRoutes.PROFILE, "Profile", Icons.Filled.Person)
}