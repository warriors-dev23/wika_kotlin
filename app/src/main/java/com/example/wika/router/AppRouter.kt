package com.example.wika.router

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.wika.pages.HomeScreen
import com.example.wika.pages.auth.LoginScreen
import com.example.wika.pages.auth.SignUpScreen

@Composable
fun AppRouter() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = RouterName.LOGIN,
        enterTransition = { EnterTransition.None },
        exitTransition = { ExitTransition.None },
        popEnterTransition = { EnterTransition.None },
        popExitTransition = { ExitTransition.None }) {

        composable(RouterName.HOME) {
            HomeScreen(navController)
        }
        composable(RouterName.LOGIN) {
            LoginScreen(navController)
        }
        composable(RouterName.SIGN_UP) {
            SignUpScreen(navController)
        }
    }
}

