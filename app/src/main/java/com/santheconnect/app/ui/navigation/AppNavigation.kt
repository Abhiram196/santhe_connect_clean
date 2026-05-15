package com.santheconnect.app.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.santheconnect.app.ui.screens.AddLocationScreen
import com.santheconnect.app.ui.screens.HomeScreen
import com.santheconnect.app.ui.screens.MapScreen
import com.santheconnect.app.ui.screens.ProfileScreen
import com.santheconnect.app.ui.theme.DarkBrown
import com.santheconnect.app.ui.theme.KarnatakaGold
import com.santheconnect.app.ui.theme.LightCream
import com.santheconnect.app.viewmodel.AddLocationViewModel
import com.santheconnect.app.viewmodel.LocationViewModel

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    val locationViewModel: LocationViewModel = viewModel()
    val addLocationViewModel: AddLocationViewModel = viewModel()

    val bottomItems = listOf(
        BottomNavItem.Home,
        BottomNavItem.Map,
        BottomNavItem.Add,
        BottomNavItem.Profile
    )

    Scaffold(

        bottomBar = {

            NavigationBar(
                containerColor = LightCream
            ) {

                val navBackStackEntry by navController.currentBackStackEntryAsState()

                val currentDestination = navBackStackEntry?.destination

                bottomItems.forEach { item ->

                    NavigationBarItem(

                        icon = {
                            Icon(
                                imageVector = item.icon,
                                contentDescription = item.label
                            )
                        },

                        label = {
                            Text(item.label)
                        },

                        selected =
                            currentDestination?.hierarchy?.any {
                                it.route == item.route
                            } == true,

                        onClick = {

                            navController.navigate(item.route) {

                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }

                                launchSingleTop = true
                                restoreState = true
                            }
                        },

                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = KarnatakaGold,
                            selectedTextColor = KarnatakaGold,
                            unselectedIconColor = DarkBrown,
                            unselectedTextColor = DarkBrown,
                            indicatorColor = KarnatakaGold.copy(alpha = 0.15f)
                        )
                    )
                }
            }
        }

    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = NavRoutes.HOME,
            modifier = Modifier.padding(innerPadding)
        ) {

            composable(NavRoutes.HOME) {
                HomeScreen(
                    viewModel = locationViewModel
                )
            }

            composable(NavRoutes.MAP) {

                MapScreen(
                    viewModel = locationViewModel
                )
            }

            composable(NavRoutes.ADD_LOCATION) {

                AddLocationScreen(
                    viewModel = addLocationViewModel
                )
            }

            composable(NavRoutes.PROFILE) {

                ProfileScreen()
            }
        }
    }
}