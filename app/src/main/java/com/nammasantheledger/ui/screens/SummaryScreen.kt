package com.nammasantheledger.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import com.nammasantheledger.ui.components.DuesPieChart
import com.nammasantheledger.ui.components.FloatingBottomNavigation
import com.nammasantheledger.ui.components.MetricCard
import com.nammasantheledger.ui.components.SalesBarChart
import com.nammasantheledger.ui.components.SantheTopBar
import com.nammasantheledger.ui.theme.Clay
import com.nammasantheledger.ui.theme.DeepGreen
import com.nammasantheledger.ui.theme.WarmYellow
import com.nammasantheledger.viewmodel.SummaryViewModel

@Composable
fun SummaryScreen(navController: NavHostController, viewModel: SummaryViewModel) {
    val summaries by viewModel.summaries.collectAsStateWithLifecycle()
    val points by viewModel.salesPoints.collectAsStateWithLifecycle()
    val today = summaries.firstOrNull()
    val message = remember { mutableStateOf<String?>(null) }
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(message.value) {
        message.value?.let {
            snackbarHostState.showSnackbar(it)
            message.value = null
        }
    }

    Scaffold(
        topBar = {
            SantheTopBar(
                title = "Summary",
                onNotifications = { message.value = "Analytics synced for the latest entries." },
                onProfile = { navController.navigate(com.nammasantheledger.ui.navigation.NavRoutes.Profile.route) }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        bottomBar = { FloatingBottomNavigation(navController) }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item { Text("Analytics Dashboard", style = MaterialTheme.typography.titleLarge) }
            item { MetricCard("Daily Sales", "Rs ${(today?.dailySales ?: 0.0).toInt()}", WarmYellow) }
            item { MetricCard("Collection Reports", "Rs ${(today?.collections ?: 0.0).toInt()}", DeepGreen) }
            item { MetricCard("Outstanding Dues", "Rs ${(today?.outstandingDues ?: 0.0).toInt()}", Clay) }
            item { MetricCard("Profit Overview", "Rs ${(today?.profitOverview ?: 0.0).toInt()}", DeepGreen) }
            item { SalesBarChart(points) }
            item { DuesPieChart((today?.outstandingDues ?: 0.0).toFloat(), (today?.collections ?: 0.0).toFloat()) }
        }
    }
}
