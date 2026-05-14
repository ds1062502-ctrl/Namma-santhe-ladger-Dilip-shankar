package com.nammasantheledger.ui.navigation

sealed class NavRoutes(val route: String) {
    data object Splash : NavRoutes("splash")
    data object Auth : NavRoutes("auth")
    data object Home : NavRoutes("home")
    data object Customers : NavRoutes("customers")
    data object AddTransaction : NavRoutes("add_transaction")
    data object Summary : NavRoutes("summary")
    data object Profile : NavRoutes("profile")
    data object CustomerLedger : NavRoutes("customer_ledger/{customerId}") {
        fun create(customerId: Long) = "customer_ledger/$customerId"
    }
}
