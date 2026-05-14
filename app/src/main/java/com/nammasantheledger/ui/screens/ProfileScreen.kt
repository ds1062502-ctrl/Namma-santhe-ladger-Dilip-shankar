package com.nammasantheledger.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import com.nammasantheledger.ui.components.FloatingBottomNavigation
import com.nammasantheledger.ui.components.SantheTopBar
import com.nammasantheledger.ui.navigation.NavRoutes
import com.nammasantheledger.ui.theme.Clay
import com.nammasantheledger.ui.theme.DeepGreen
import com.nammasantheledger.viewmodel.ProfileViewModel

@Composable
fun ProfileScreen(navController: NavHostController, profileViewModel: ProfileViewModel) {
    val profile by profileViewModel.profile.collectAsStateWithLifecycle()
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
                title = "Profile",
                onNotifications = { message.value = "No new shop updates right now." },
                onProfile = { message.value = "You are already viewing your profile." }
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
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                ProfileInfoCard("Shop Information", profile.shopName, Clay)
            }
            item {
                ProfileInfoCard("User Details", profile.fullName, DeepGreen)
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                    ProfileInfoCard("Village", profile.villageName, Clay, modifier = Modifier.weight(1f))
                    ProfileInfoCard("Contact", profile.contact, DeepGreen, modifier = Modifier.weight(1f))
                }
            }
            item {
                ProfileInfoCard("Backup & Restore", "Local device backup placeholder", Clay)
            }
            item {
                Button(
                    onClick = {
                        profileViewModel.logout()
                        navController.navigate(NavRoutes.Auth.route) {
                            popUpTo(NavRoutes.Home.route) { inclusive = true }
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Logout")
                }
            }
        }
    }
}

@Composable
private fun ProfileInfoCard(
    label: String,
    value: String,
    accent: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier.fillMaxWidth()
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = androidx.compose.ui.graphics.Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(10.dp)
                        .background(accent, CircleShape)
                )
                Text(label, style = androidx.compose.material3.MaterialTheme.typography.bodyMedium)
            }
            Text(value, style = androidx.compose.material3.MaterialTheme.typography.titleMedium, color = DeepGreen)
        }
    }
}
