package com.nammasantheledger.ui.screens

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.nammasantheledger.R
import com.nammasantheledger.ui.navigation.NavRoutes
import com.nammasantheledger.ui.theme.Clay
import com.nammasantheledger.ui.theme.DeepGreen
import com.nammasantheledger.viewmodel.AuthViewModel
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(navController: NavHostController, viewModel: AuthViewModel) {
    val started = remember { mutableStateOf(false) }
    val alpha by animateFloatAsState(if (started.value) 1f else 0f, animationSpec = tween(900))
    val scale by animateFloatAsState(
        if (started.value) 1f else 0.82f,
        animationSpec = tween(900, easing = FastOutSlowInEasing)
    )
    val isLoggedIn = viewModel.isLoggedIn.value

    LaunchedEffect(Unit) {
        started.value = true
        delay(1800)
        navController.navigate(if (isLoggedIn) NavRoutes.Home.route else NavRoutes.Auth.route) {
            popUpTo(NavRoutes.Splash.route) { inclusive = true }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(DeepGreen, Clay)))
    ) {
        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .alpha(alpha)
                .scale(scale),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(104.dp)
                    .background(Color.White.copy(alpha = 0.14f), RoundedCornerShape(28.dp)),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_santhe_logo),
                    contentDescription = "App logo",
                    modifier = Modifier.size(72.dp)
                )
            }
            Text("Namma-Santhe Ledger", style = MaterialTheme.typography.headlineMedium, color = Color.White)
            Text("Digital Khata for Every Santhe Vendor", style = MaterialTheme.typography.bodyMedium, color = Color.White.copy(alpha = 0.82f))
        }
    }
}
