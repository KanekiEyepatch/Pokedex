package com.example.pokedex.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.pokedex.presentation.ui.screens.DetailsScreen
import com.example.pokedex.presentation.ui.screens.HomeScreen

@Composable
fun NavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {

        composable("home") {
            HomeScreen(
                navController = navController
            )
        }

        composable(
            route = "details/{name}",
            arguments = listOf(navArgument("name") { type = NavType.StringType })
        ) { backStackEntry ->

            val name = backStackEntry.arguments?.getString("name") ?: ""

            DetailsScreen(
                name = name,
                navController = navController
            )
        }
    }
}
