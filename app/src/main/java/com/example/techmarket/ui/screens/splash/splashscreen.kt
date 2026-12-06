
package com.example.techmarket.ui.screens.splash

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.techmarket.R
import com.example.techmarket.navigation.ROUT_ONBOARDING1
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

// TechMarket Luxury Color Palette
private val LuxuryGold = Color(0xFFC5A044)
private val LightGold = Color(0xFFE5CD8B)
private val DarkGold = Color(0xFF9A7628)
private val BackgroundWhite = Color(0xFFFFFFFF)
private val PrimaryText = Color(0xFF171717)
private val SecondaryText = Color(0xFF888888)

@Composable
fun splashscreen(navController: NavController) {

    val logoAlpha = remember { Animatable(0f) }
    val logoScale = remember { Animatable(0.85f) }

    LaunchedEffect(Unit) {

        // Logo entrance animation
        launch {
            logoAlpha.animateTo(
                targetValue = 1f,
                animationSpec = tween(1200)
            )
        }

        launch {
            logoScale.animateTo(
                targetValue = 1f,
                animationSpec = tween(1200)
            )
        }

        // Splash screen duration
        delay(3000)

        // Navigate to registration
        navController.navigate(ROUT_ONBOARDING1) {
            popUpTo(ROUT_ONBOARDING1) {
                inclusive = false
            }
            launchSingleTop = true
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundWhite),
        contentAlignment = Alignment.Center
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            // Brand Logo
            Image(
                painter = painterResource(id = R.drawable.logo2),
                contentDescription = "TechMarket Logo",
                modifier = Modifier
                    .size(190.dp)
                    .graphicsLayer {
                        alpha = logoAlpha.value
                    }
                    .scale(logoScale.value)
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Brand Name
            Text(
                text = "TECHMARKET",
                fontSize = 30.sp,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 4.sp,
                color = LuxuryGold
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Brand Tagline
            Text(
                text = "TECHNOLOGY. ELEVATED.",
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium,
                letterSpacing = 2.5.sp,
                color = SecondaryText
            )
        }

        // Bottom Loading Section
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .height(100.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            CircularProgressIndicator(
                modifier = Modifier.size(25.dp),
                color = LuxuryGold,
                trackColor = LightGold.copy(alpha = 0.25f),
                strokeWidth = 2.dp
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "PREPARING YOUR EXPERIENCE",
                fontSize = 9.sp,
                fontWeight = FontWeight.Medium,
                letterSpacing = 1.5.sp,
                color = DarkGold
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun splashscreenpreview() {
    splashscreen(rememberNavController())
}
