package com.example.loginscreencompose

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun MyAppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Routes.login, builder = {
        composable(Routes.login) {
            Login(navController)
        }
        composable(Routes.details + "/{name}") {
            val name =  it.arguments?.getString("name")
            DetailsScreen(name ?: "No Name")
        }
    })
}

