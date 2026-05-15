package com.hrms.karunadakoteguide.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.hrms.karunadakoteguide.data.AppData
import com.hrms.karunadakoteguide.presentation.screens.*

object AppRoutes {
    const val HOME = "home"
    const val DETAILS = "details"
    const val AUDIO = "audio"
    const val QUIZ = "quiz"
    const val AI_CHAT = "ai_chat"
}

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AppRoutes.HOME
    ) {

        // ---------------- HOME ----------------
        composable(AppRoutes.HOME) {
            HomeScreen(
                onFortClick = { fort ->
                    navController.navigate("${AppRoutes.DETAILS}/${fort.id}")
                }
            )
        }

        // ---------------- DETAILS ----------------
        composable(
            route = "${AppRoutes.DETAILS}/{fortId}",
            arguments = listOf(
                navArgument("fortId") { type = NavType.IntType }
            )
        ) { backStackEntry ->

            val fortId = backStackEntry.arguments?.getInt("fortId")
            val fort = AppData.forts.firstOrNull { it.id == fortId }

            fort?.let {

                FortDetailsScreen(
                    fort = it,
                    onBack = { navController.popBackStack() },

                    onListenClick = {
                        navController.navigate("${AppRoutes.AUDIO}/${it.id}")
                    },

                    onChallenge = {
                        navController.navigate("${AppRoutes.QUIZ}/${it.id}")
                    },

                    onAiGuide = {
                        navController.navigate(AppRoutes.AI_CHAT)
                    },

                    onSpotClick = { }
                )
            }
        }

        // ---------------- QUIZ ----------------
        composable(
            route = "${AppRoutes.QUIZ}/{fortId}",
            arguments = listOf(
                navArgument("fortId") { type = NavType.IntType }
            )
        ) { backStackEntry ->

            val fortId = backStackEntry.arguments?.getInt("fortId")

            if (fortId != null) {
                QuizScreen(
                    fortId = fortId,
                    onBack = { navController.popBackStack() }
                )
            }
        }

        // ---------------- AUDIO ----------------
        composable(
            route = "${AppRoutes.AUDIO}/{fortId}",
            arguments = listOf(
                navArgument("fortId") { type = NavType.IntType }
            )
        ) { backStackEntry ->

            val fortId = backStackEntry.arguments?.getInt("fortId")
            val fort = AppData.forts.firstOrNull { it.id == fortId }

            fort?.let {
                AudioPlayerScreen(
                    fort = it,
                    onBack = { navController.popBackStack() }
                )
            }
        }

        // ---------------- AI CHAT ----------------
        composable(AppRoutes.AI_CHAT) {
            AiChatScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}