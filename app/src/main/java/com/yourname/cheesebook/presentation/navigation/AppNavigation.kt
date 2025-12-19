package com.yourname.cheesebook.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.yourname.cheesebook.presentation.screens.CheeseDetailScreen
import com.yourname.cheesebook.presentation.screens.CheeseListScreen
@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.CheeseList.route
    ) {
        composable(Screen.CheeseList.route) {
            CheeseListScreen(navController = navController)
        }

        composable("${Screen.CheeseDetail.route}/{cheeseId}") { backStackEntry ->
            val cheeseId = backStackEntry.arguments?.getString("cheeseId")?.toIntOrNull()
            cheeseId?.let {
                CheeseDetailScreen(
                    navController = navController,
                    cheeseId = it
                )
            }
        }
    }
}
