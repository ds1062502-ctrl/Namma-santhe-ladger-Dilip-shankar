package com.nammasantheledger.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.size
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import com.nammasantheledger.R
import com.nammasantheledger.ui.components.AuthActionCard
import com.nammasantheledger.ui.components.RoundedInput
import com.nammasantheledger.ui.navigation.NavRoutes
import com.nammasantheledger.ui.theme.Beige
import com.nammasantheledger.ui.theme.DeepGreen
import com.nammasantheledger.viewmodel.AuthViewModel

@Composable
fun AuthScreen(navController: NavHostController, viewModel: AuthViewModel) {
    val isCreateAccount = remember { mutableStateOf(false) }
    val form by viewModel.form.collectAsStateWithLifecycle()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(uiState.message) {
        uiState.message?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.clearMessage()
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        containerColor = Color.Transparent
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(listOf(DeepGreen, Beige)))
                .padding(padding)
                .padding(20.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.Center)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("Namma-Santhe Ledger", style = MaterialTheme.typography.headlineLarge, color = Color.White)
                    Text(
                        "Digital khata that feels simple even on a busy santhe day",
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color.White.copy(alpha = 0.86f)
                    )
                }
                AuthActionCard(
                    title = if (isCreateAccount.value) "Create Account" else "Sign In",
                    subtitle = if (isCreateAccount.value) {
                        "Create your vendor account once and continue with secure local sign-in."
                    } else {
                        "Sign in with your registered mobile number or email."
                    },
                    buttonLabel = if (isCreateAccount.value) "Create Account" else "Sign In",
                    secondaryLabel = if (isCreateAccount.value) "Already have an account?" else "New vendor? Create account",
                    onPrimary = {
                        if (isCreateAccount.value) {
                            viewModel.createAccount {
                                isCreateAccount.value = false
                            }
                        } else {
                            viewModel.signIn {
                                navController.navigate(NavRoutes.Home.route) {
                                    popUpTo(NavRoutes.Auth.route) { inclusive = true }
                                }
                            }
                        }
                    },
                    onSecondary = { isCreateAccount.value = !isCreateAccount.value }
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_santhe_logo),
                        contentDescription = "App logo",
                        modifier = Modifier
                            .align(Alignment.CenterHorizontally)
                            .size(60.dp)
                            .padding(vertical = 6.dp)
                    )
                    RoundedInput("Mobile Number / Email", form.contact) { value ->
                        viewModel.updateForm { it.copy(contact = value) }
                    }
                    RoundedInput("Password", form.password) { value ->
                        viewModel.updateForm { it.copy(password = value) }
                    }
                    if (isCreateAccount.value) {
                        RoundedInput("Full Name", form.fullName) { value ->
                            viewModel.updateForm { it.copy(fullName = value) }
                        }
                        RoundedInput("Shop Name", form.shopName) { value ->
                            viewModel.updateForm { it.copy(shopName = value) }
                        }
                        RoundedInput("Village Name", form.villageName) { value ->
                            viewModel.updateForm { it.copy(villageName = value) }
                        }
                    }
                }
            }
        }
    }
}
