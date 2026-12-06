
package com.example.techmarket.ui.screens.onboarding2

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
import com.example.techmarket.navigation.ROUT_REGISTER

// TechMarket Luxury Colors
private val Gold = Color(0xFFC5A044)
private val DarkGold = Color(0xFF9A7628)
private val Black = Color(0xFF171717)
private val Grey = Color(0xFF777777)
private val White = Color(0xFFFFFFFF)

@Composable
fun Onboarding2screen(navController: NavController) {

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

        Spacer(modifier = Modifier.height(30.dp))

        // Onboarding Image
        Image(
            painter = painterResource(R.drawable.image2),
            contentDescription = "Fast Delivery",
            modifier = Modifier
                .fillMaxWidth()
                .height(230.dp)
        )

        Spacer(modifier = Modifier.height(30.dp))

        // Main Heading
        Text(
            text = "Fast Delivery",
            fontSize = 32.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Black,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(18.dp))

        // Description
        Text(
            text = "Discover a smarter way to shop with TechMarket. Explore the latest gadgets, electronics and accessories, all in one convenient place. Find products that match your needs, enjoy competitive prices and experience a seamless shopping journey. Your next favourite piece of technology is just a tap away.",

            fontSize = 14.sp,
            lineHeight = 23.sp,
            color = Grey,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(35.dp))

        // Next Button
        Button(
            onClick = {
                navController.navigate(ROUT_REGISTER)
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
                text = "Next",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp
            )
        }

        Spacer(modifier = Modifier.height(18.dp))

        // Brand Tagline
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
fun Onboardingscreen2screenpreview() {
    Onboarding2screen(rememberNavController())
}
