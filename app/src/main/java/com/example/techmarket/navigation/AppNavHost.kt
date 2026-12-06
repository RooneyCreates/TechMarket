
package com.example.techmarket.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

import com.example.techmarket.ui.screens.activity.purchasescreen
import com.example.techmarket.ui.screens.activity.sellscreen
import com.example.techmarket.ui.screens.auth.loginscreen
import com.example.techmarket.ui.screens.auth.registerscreen
import com.example.techmarket.ui.screens.home.homescreen
import com.example.techmarket.ui.screens.profile.profilescreen
import com.example.techmarket.ui.screens.splash.splashscreen
import com.example.techmarket.ui.screens.onboarding.Onboarding1screen
import com.example.techmarket.ui.screens.onboarding2.Onboarding2screen

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = ROUT_SPLASH
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {

        composable(ROUT_SPLASH) {
            splashscreen(navController)
        }

        composable(ROUT_ONBOARDING1) {
            Onboarding1screen(navController)
        }

        composable(ROUT_ONBOARDING2) {
            Onboarding2screen(navController)
        }

        composable(ROUT_LOGIN) {
            loginscreen(navController)
        }

        composable(ROUT_REGISTER) {
            registerscreen(navController)
        }

        composable(ROUT_HOME) {
            homescreen(navController)
        }

        composable(ROUT_PROFILE) {
            profilescreen(navController)
        }

        composable(ROUT_PURCHASE) {
            purchasescreen(navController)
        }

        composable(ROUT_SELL) {
            sellscreen(navController)
        }
    }
}
