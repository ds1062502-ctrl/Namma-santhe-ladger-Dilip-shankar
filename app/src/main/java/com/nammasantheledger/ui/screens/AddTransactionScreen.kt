package com.nammasantheledger.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowDropDown
import androidx.compose.material.icons.rounded.Person
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import com.nammasantheledger.data.model.TransactionType
import com.nammasantheledger.ui.components.FloatingBottomNavigation
import com.nammasantheledger.ui.components.GradientWelcomeCard
import com.nammasantheledger.ui.components.SantheTopBar
import com.nammasantheledger.ui.navigation.NavRoutes
import com.nammasantheledger.ui.theme.Clay
import com.nammasantheledger.ui.theme.DeepGreen
import com.nammasantheledger.ui.theme.TopBarLavender
import com.nammasantheledger.viewmodel.TransactionViewModel

@Composable
fun AddTransactionScreen(navController: NavHostController, viewModel: TransactionViewModel) {
    val customers by viewModel.customers.collectAsStateWithLifecycle()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val expanded = remember { mutableStateOf(false) }
    val snackbarHostState = remember { SnackbarHostState() }
    val keypad = listOf("1", "2", "3", "4", "5", "6", "7", "8", "9", ".", "0", "<")

    LaunchedEffect(uiState.message) {
        uiState.message?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.clearMessage()
        }
    }

    Scaffold(
        topBar = {
            SantheTopBar(
                title = "Add Transaction",
                onProfile = { navController.navigate(NavRoutes.Profile.route) }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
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
                Box(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color.White, RoundedCornerShape(18.dp))
                            .clickable { expanded.value = true }
                            .padding(horizontal = 14.dp, vertical = 16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(34.dp)
                                    .background(TopBarLavender, RoundedCornerShape(12.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Rounded.Person, contentDescription = null, tint = DeepGreen)
                            }
                            androidx.compose.foundation.layout.Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Text("Select Customer", style = MaterialTheme.typography.labelLarge, color = DeepGreen)
                                Text(
                                    customers.firstOrNull { it.id == uiState.selectedCustomerId }?.name ?: "Tap to choose customer",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = if (uiState.selectedCustomerId == null) DeepGreen.copy(alpha = 0.58f) else DeepGreen
                                )
                            }
                        }
                        Icon(Icons.Rounded.ArrowDropDown, contentDescription = null, tint = Clay)
                    }
                    DropdownMenu(
                        expanded = expanded.value,
                        onDismissRequest = { expanded.value = false }
                    ) {
                        customers.forEach { customer ->
                            DropdownMenuItem(
                                text = { Text("${customer.name} | Rs ${customer.pendingBalance.toInt()}") },
                                onClick = {
                                    viewModel.selectCustomer(customer.id)
                                    expanded.value = false
                                }
                            )
                        }
                    }
                }
            }
            item {
                GradientWelcomeCard(
                    title = "Amount",
                    subtitle = "Fast udari or payment entry for the santhe rush",
                    amount = if (uiState.amountInput.isBlank()) "Rs 0" else "Rs ${uiState.amountInput}"
                )
            }
            item {
                AnimatedVisibility(visible = uiState.selectedCustomerId != null) {
                    OutlinedTextField(
                        value = uiState.note,
                        onValueChange = viewModel::updateNote,
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Notes") }
                    )
                }
            }
            item {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(3),
                    userScrollEnabled = false,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(248.dp)
                ) {
                    items(keypad) { digit ->
                        Card(
                            onClick = {
                                if (digit == "<") viewModel.backspace() else viewModel.appendDigit(digit)
                            },
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            modifier = Modifier
                                .padding(1.dp)
                                .fillMaxWidth()
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(56.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = digit,
                                    style = MaterialTheme.typography.titleLarge,
                                    color = DeepGreen
                                )
                            }
                        }
                    }
                }
            }
            item {
                OutlinedButton(onClick = viewModel::clearAmount, modifier = Modifier.fillMaxWidth()) {
                    Text("Clear")
                }
            }
            item {
                Button(
                    onClick = {
                        viewModel.submit(TransactionType.CREDIT) {
                            navController.navigate(NavRoutes.Home.route)
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Add Udari")
                }
            }
            item {
                Button(
                    onClick = {
                        viewModel.submit(TransactionType.PAYMENT) {
                            navController.navigate(NavRoutes.Home.route)
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Payment Received")
                }
            }
        }
    }
}
