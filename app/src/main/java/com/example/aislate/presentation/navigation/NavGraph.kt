package com.example.aislate.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.aislate.presentation.screens.add.AddToolScreen
import com.example.aislate.presentation.screens.details.GroupDetailScreen
import com.example.aislate.presentation.screens.home.HomeScreen

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            HomeScreen(
                onGroupClick = { groupId -> navController.navigate("detail/$groupId") },
                onAddClick = { navController.navigate("add") }
            )
        }

        composable(
            route = "detail/{groupId}",
            arguments = listOf(navArgument("groupId") { type = NavType.LongType })
        ) { backStackEntry ->
            val groupId = backStackEntry.arguments?.getLong("groupId") ?: return@composable
            GroupDetailScreen(
                groupId = groupId,
                onBack = { navController.popBackStack() },
                onAddTool = { gId -> navController.navigate("add?groupId=$gId") }
            )
        }

        composable(
            route = "add?groupId={groupId}",
            arguments = listOf(navArgument("groupId") { type = NavType.LongType; defaultValue = -1L })
        ) {
            AddToolScreen(
                onSuccess = { navController.popBackStack() },
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}