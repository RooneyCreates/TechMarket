
package com.example.techmarket.ui.screens.onboarding

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.techmarket.R
import com.example.techmarket.navigation.ROUT_ONBOARDING2

// TechMarket Luxury Colors
private val Gold = Color(0xFFC5A044)
private val DarkGold = Color(0xFF9A7628)
private val Black = Color(0xFF171717)
private val Grey = Color(0xFF777777)
private val White = Color(0xFFFFFFFF)

@Composable
fun Onboarding1screen(navController: NavController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(White)
            .padding(horizontal = 28.dp, vertical = 24.dp),

        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        // Brand Identity
        Text(
            text = "TECHMARKET",
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 4.sp,
            color = Gold
        )

        Spacer(modifier = Modifier.height(25.dp))

        // Main Heading
        Text(
            text = "Shop Now,\nLive Better.",
            fontSize = 32.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Black,
            textAlign = TextAlign.Center,
            lineHeight = 40.sp
        )

        Spacer(modifier = Modifier.height(25.dp))

        // Onboarding Image
        Image(
            painter = painterResource(R.drawable.image1),
            contentDescription = "TechMarket Shopping",
            modifier = Modifier
                .fillMaxWidth()
                .height(230.dp)
        )

        Spacer(modifier = Modifier.height(28.dp))

        // Description
        Text(
            text = "TechMarket makes shopping for technology products easier, faster and more convenient. Discover a wide range of quality electronics and accessories, compare products, explore competitive prices, and shop from the comfort of your home. With a simple, user-friendly experience and everything you need in one place, TechMarket brings technology shopping closer to you.",

            fontSize = 14.sp,
            lineHeight = 23.sp,
            color = Grey,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(35.dp))

        // Get Started Button
        Button(
            onClick = {
                navController.navigate(ROUT_ONBOARDING2)
            },

            colors = ButtonDefaults.buttonColors(
                containerColor = Gold,
                contentColor = White
            ),

            shape = RoundedCornerShape(14.dp),

            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),

            elevation = ButtonDefaults.buttonElevation(
                defaultElevation = 4.dp,
                pressedElevation = 1.dp
            )

        ) {
            Text(
                text = "Get Started",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp
            )
        }

        Spacer(modifier = Modifier.height(18.dp))

        // Bottom Tagline
        Text(
            text = "TECHNOLOGY. ELEVATED.",
            fontSize = 10.sp,
            fontWeight = FontWeight.Medium,
            letterSpacing = 2.sp,
            color = DarkGold
        )
    }
}

@Preview(showBackground = true)
@Composable
fun Onboardingscreen1screenpreview() {
    Onboarding1screen(rememberNavController())
}
