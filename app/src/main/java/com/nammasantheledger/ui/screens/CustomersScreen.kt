package com.nammasantheledger.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import com.nammasantheledger.ui.components.CustomerCard
import com.nammasantheledger.ui.components.FloatingBottomNavigation
import com.nammasantheledger.ui.components.RoundedInput
import com.nammasantheledger.ui.components.SantheTopBar
import com.nammasantheledger.ui.navigation.NavRoutes
import com.nammasantheledger.viewmodel.CustomersViewModel

@Composable
fun CustomersScreen(navController: NavHostController, viewModel: CustomersViewModel) {
    val customers by viewModel.customers.collectAsStateWithLifecycle()
    val form by viewModel.form.collectAsStateWithLifecycle()
    val query by viewModel.query.collectAsStateWithLifecycle()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val openDialog = remember { mutableStateOf(false) }
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(uiState.message) {
        uiState.message?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.clearMessage()
        }
    }

    Scaffold(
        topBar = {
            SantheTopBar(
                title = "Customers",
                onNotifications = { viewModel.showMessage("No new payment alerts right now.") },
                onProfile = { navController.navigate(NavRoutes.Profile.route) }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        bottomBar = { FloatingBottomNavigation(navController) },
        floatingActionButton = {
            FloatingActionButton(onClick = { openDialog.value = true }) {
                Icon(Icons.Rounded.Add, contentDescription = "Add customer")
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                RoundedInput("Search by name or mobile", query, onValueChange = viewModel::updateSearch)
            }
            items(customers) { customer ->
                CustomerCard(
                    customer = customer,
                    onClick = { navController.navigate(NavRoutes.CustomerLedger.create(customer.id)) },
                    onReminderClick = { viewModel.showMessage("Reminder ready for ${customer.name}.") },
                    onCallClick = { viewModel.showMessage("Call ${customer.mobileNumber} from your device.") }
                )
            }
        }
    }

    if (openDialog.value) {
        AlertDialog(
            onDismissRequest = { openDialog.value = false },
            title = { Text("Add Customer", style = MaterialTheme.typography.titleLarge) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    RoundedInput("Customer Name", form.name) { value ->
                        viewModel.updateForm { it.copy(name = value) }
                    }
                    RoundedInput("Mobile Number", form.mobileNumber) { value ->
                        viewModel.updateForm { it.copy(mobileNumber = value) }
                    }
                    RoundedInput("Shop Name", form.shopName) { value ->
                        viewModel.updateForm { it.copy(shopName = value) }
                    }
                    RoundedInput("Village Name", form.villageName) { value ->
                        viewModel.updateForm { it.copy(villageName = value) }
                    }
                    RoundedInput("Notes", form.notes) { value ->
                        viewModel.updateForm { it.copy(notes = value) }
                    }
                }
            },
            confirmButton = {
                Button(onClick = { viewModel.addCustomer { openDialog.value = false } }) {
                    Text("Save")
                }
            },
            dismissButton = {
                TextButton(onClick = { openDialog.value = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}
