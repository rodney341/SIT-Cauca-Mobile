package com.sdec.sitcaucamobile.presentation.navigation

sealed class Screen(val route: String) {

    data object Splash : Screen("splash")

    data object Login : Screen("login")

    data object Dashboard : Screen("dashboard")

}