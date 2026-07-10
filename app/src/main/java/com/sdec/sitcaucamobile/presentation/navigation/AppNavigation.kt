package com.sdec.sitcaucamobile.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.sdec.sitcaucamobile.presentation.dashboard.DashboardScreen
import com.sdec.sitcaucamobile.presentation.login.LoginScreen
import com.sdec.sitcaucamobile.presentation.splash.SplashScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {

        composable(Screen.Splash.route) {

            SplashScreen(navController)

        }

        composable(Screen.Login.route) {

            LoginScreen(navController)

        }

        composable(Screen.Dashboard.route) {

            DashboardScreen(navController)

        }

    }

}