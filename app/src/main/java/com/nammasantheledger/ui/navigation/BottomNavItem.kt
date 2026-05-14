package com.nammasantheledger.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountCircle
import androidx.compose.material.icons.rounded.AddCircle
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Insights
import androidx.compose.ui.graphics.vector.ImageVector

data class BottomNavItem(
    val route: String,
    val label: String,
    val icon: ImageVector
)

val bottomNavItems = listOf(
    BottomNavItem(NavRoutes.Home.route, "Home", Icons.Rounded.Home),
    BottomNavItem(NavRoutes.Customers.route, "Customers", Icons.Rounded.Groups),
    BottomNavItem(NavRoutes.AddTransaction.route, "Add", Icons.Rounded.AddCircle),
    BottomNavItem(NavRoutes.Summary.route, "Summary", Icons.Rounded.Insights),
    BottomNavItem(NavRoutes.Profile.route, "Profile", Icons.Rounded.AccountCircle)
)
