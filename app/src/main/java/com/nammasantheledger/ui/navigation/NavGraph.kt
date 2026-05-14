package com.nammasantheledger.ui.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.nammasantheledger.ui.screens.AddTransactionScreen
import com.nammasantheledger.ui.screens.AuthScreen
import com.nammasantheledger.ui.screens.CustomerLedgerScreen
import com.nammasantheledger.ui.screens.CustomersScreen
import com.nammasantheledger.ui.screens.HomeScreen
import com.nammasantheledger.ui.screens.ProfileScreen
import com.nammasantheledger.ui.screens.SplashScreen
import com.nammasantheledger.ui.screens.SummaryScreen
import com.nammasantheledger.viewmodel.AuthViewModel
import com.nammasantheledger.viewmodel.CustomersViewModel
import com.nammasantheledger.viewmodel.HomeViewModel
import com.nammasantheledger.viewmodel.ProfileViewModel
import com.nammasantheledger.viewmodel.SummaryViewModel
import com.nammasantheledger.viewmodel.TransactionViewModel

@Composable
fun NammaSantheNavGraph(navController: NavHostController, startDestination: String = NavRoutes.Splash.route) {
    NavHost(navController = navController, startDestination = startDestination) {
        composable(NavRoutes.Splash.route) {
            SplashScreen(navController = navController, viewModel = hiltViewModel<AuthViewModel>())
        }
        composable(NavRoutes.Auth.route) {
            AuthScreen(navController = navController, viewModel = hiltViewModel<AuthViewModel>())
        }
        composable(NavRoutes.Home.route) {
            HomeScreen(navController = navController, viewModel = hiltViewModel<HomeViewModel>())
        }
        composable(NavRoutes.Customers.route) {
            CustomersScreen(navController = navController, viewModel = hiltViewModel<CustomersViewModel>())
        }
        composable(
            route = NavRoutes.CustomerLedger.route,
            arguments = listOf(navArgument("customerId") { type = NavType.LongType })
        ) { backStackEntry ->
            val customerId = backStackEntry.arguments?.getLong("customerId") ?: 0L
            CustomerLedgerScreen(
                navController = navController,
                customerId = customerId,
                viewModel = hiltViewModel<CustomersViewModel>()
            )
        }
        composable(NavRoutes.AddTransaction.route) {
            AddTransactionScreen(navController = navController, viewModel = hiltViewModel<TransactionViewModel>())
        }
        composable(NavRoutes.Summary.route) {
            SummaryScreen(navController = navController, viewModel = hiltViewModel<SummaryViewModel>())
        }
        composable(NavRoutes.Profile.route) {
            ProfileScreen(navController = navController, profileViewModel = hiltViewModel<ProfileViewModel>())
        }
    }
}
