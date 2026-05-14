package com.nammasantheledger.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.AssistChip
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
import com.nammasantheledger.data.model.TransactionType
import com.nammasantheledger.ui.components.GradientWelcomeCard
import com.nammasantheledger.ui.components.LedgerEntryCard
import com.nammasantheledger.ui.components.SantheTopBar
import com.nammasantheledger.viewmodel.CustomersViewModel

@Composable
fun CustomerLedgerScreen(
    navController: NavHostController,
    customerId: Long,
    viewModel: CustomersViewModel
) {
    val customer by viewModel.customer(customerId).collectAsStateWithLifecycle()
    val ledger by viewModel.ledger(customerId).collectAsStateWithLifecycle()
    val runningBalances = ledger.runningBalances(initial = customer?.pendingBalance ?: 0.0)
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
                title = customer?.name ?: "Ledger",
                showBack = true,
                onBack = { navController.popBackStack() },
                onNotifications = { message.value = "No new reminders for this customer." },
                onProfile = { navController.navigate(com.nammasantheledger.ui.navigation.NavRoutes.Profile.route) }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                GradientWelcomeCard(
                    title = customer?.shopName ?: "Customer Ledger",
                    subtitle = "${customer?.villageName ?: ""} | ${customer?.mobileNumber ?: ""}",
                    amount = "Total Due Rs ${(customer?.pendingBalance ?: 0.0).toInt()}"
                )
            }
            item {
                AssistChip(onClick = { message.value = "Showing all ledger entries." }, label = { Text("All") })
            }
            itemsIndexed(ledger) { index, transaction ->
                LedgerEntryCard(
                    type = transaction.type,
                    amount = transaction.amount,
                    note = transaction.note,
                    createdAt = transaction.createdAt,
                    runningBalance = runningBalances.getOrElse(index) { 0.0 }
                )
            }
        }
    }
}

private fun List<com.nammasantheledger.data.model.TransactionEntity>.runningBalances(initial: Double): List<Double> {
    var balance = initial
    return map { transaction ->
        val current = balance
        balance = when (transaction.type) {
            TransactionType.CREDIT -> (balance - transaction.amount).coerceAtLeast(0.0)
            TransactionType.PAYMENT -> balance + transaction.amount
        }
        current
    }
}
