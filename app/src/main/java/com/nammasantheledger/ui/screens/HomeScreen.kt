package com.nammasantheledger.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.ReceiptLong
import androidx.compose.material.icons.rounded.TrendingUp
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import com.nammasantheledger.ui.components.FloatingBottomNavigation
import com.nammasantheledger.ui.components.GradientWelcomeCard
import com.nammasantheledger.ui.components.MetricCard
import com.nammasantheledger.ui.components.QuickActionCard
import com.nammasantheledger.ui.components.SantheTopBar
import com.nammasantheledger.ui.components.TransactionCard
import com.nammasantheledger.ui.navigation.NavRoutes
import com.nammasantheledger.ui.theme.Clay
import com.nammasantheledger.ui.theme.DeepGreen
import com.nammasantheledger.ui.theme.TopBarLavender
import com.nammasantheledger.ui.theme.WarmYellow
import com.nammasantheledger.viewmodel.HomeViewModel

@Composable
fun HomeScreen(navController: NavHostController, viewModel: HomeViewModel) {
    val dashboard by viewModel.dashboard.collectAsStateWithLifecycle()
    val infoMessage = remember { mutableStateOf<String?>(null) }

    Scaffold(
        topBar = {
            SantheTopBar(
                title = "Today's Sales",
                subtitle = "Due Rs ${dashboard.outstandingDues.toInt()}",
                onNotifications = { infoMessage.value = "No new reminders right now." },
                onProfile = { navController.navigate(NavRoutes.Profile.route) }
            )
        },
        bottomBar = { FloatingBottomNavigation(navController) }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                GradientWelcomeCard(
                    title = "Namaskara Vendor",
                    subtitle = "Track udari, dues, and collections in one compact ledger view",
                    amount = "Rs ${dashboard.todaysSales.toInt()}"
                )
            }
            infoMessage.value?.let { message ->
                item {
                    MetricCard("Updates", message, WarmYellow)
                }
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    MetricCard("Sales", "Rs ${dashboard.todaysSales.toInt()}", WarmYellow, modifier = Modifier.weight(1f))
                    MetricCard("Dues", "Rs ${dashboard.outstandingDues.toInt()}", Clay, modifier = Modifier.weight(1f))
                }
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    MetricCard("Customers", dashboard.totalCustomers.toString(), DeepGreen, modifier = Modifier.weight(1f))
                    MetricCard("Collections", "Rs ${dashboard.weeklyCollections.toInt()}", Clay, modifier = Modifier.weight(1f))
                }
            }
            item {
                Text("Quick Actions", style = MaterialTheme.typography.titleLarge)
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    QuickActionCard("Add Credit", "Record new udari fast", { navController.navigate(NavRoutes.AddTransaction.route) }, modifier = Modifier.weight(1f))
                    QuickActionCard("Payment", "Capture recovery entry", { navController.navigate(NavRoutes.AddTransaction.route) }, modifier = Modifier.weight(1f))
                }
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    QuickActionCard("Customer", "Create new ledger profile", { navController.navigate(NavRoutes.Customers.route) }, modifier = Modifier.weight(1f))
                    QuickActionCard("Summary", "Open charts and insights", { navController.navigate(NavRoutes.Summary.route) }, modifier = Modifier.weight(1f))
                }
            }
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    MiniInsightTile("Today", dashboard.todaysSales.toInt().toString(), Icons.Rounded.TrendingUp, modifier = Modifier.weight(1f))
                    MiniInsightTile("Pending", dashboard.pendingCustomers.size.toString(), Icons.Rounded.ReceiptLong, modifier = Modifier.weight(1f))
                    MiniInsightTile("People", dashboard.totalCustomers.toString(), Icons.Rounded.Groups, modifier = Modifier.weight(1f))
                }
            }
            item {
                Text("Recent Transactions", style = MaterialTheme.typography.titleLarge)
            }
            if (dashboard.recentTransactions.isEmpty()) {
                item {
                    MetricCard("No Transactions Yet", "Add your first credit or payment entry.", DeepGreen)
                }
            } else {
                items(dashboard.recentTransactions) { transaction ->
                    TransactionCard(transaction = transaction)
                }
            }
            item {
                Text("Pending Dues", style = MaterialTheme.typography.titleLarge)
            }
            if (dashboard.pendingCustomers.isEmpty()) {
                item {
                    MetricCard("All Settled", "No pending dues for now.", DeepGreen)
                }
            } else {
                items(dashboard.pendingCustomers) { customer ->
                    MetricCard(
                        label = customer.name,
                        value = "Rs ${customer.pendingBalance.toInt()}",
                        accent = Clay
                    )
                }
            }
        }
    }
}

@Composable
private fun MiniInsightTile(
    label: String,
    value: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .background(TopBarLavender, RoundedCornerShape(18.dp))
            .padding(vertical = 12.dp, horizontal = 10.dp)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.fillMaxWidth()) {
            Icon(icon, contentDescription = null, tint = DeepGreen, modifier = Modifier.size(18.dp))
            Text(value, style = MaterialTheme.typography.titleMedium, color = DeepGreen)
            Text(label, style = MaterialTheme.typography.bodySmall, color = DeepGreen.copy(alpha = 0.7f))
        }
    }
}
