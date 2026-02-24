package com.fieldmate.app.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.fieldmate.app.presentation.auth.AuthViewModel
import com.fieldmate.app.presentation.auth.LoginScreen
import com.fieldmate.app.presentation.auth.ProfileScreen
import com.fieldmate.app.presentation.auth.RegisterScreen
//import com.fieldmate.app.presentation.game.AttendanceScreen
import com.fieldmate.app.presentation.game.GameScreen
import com.fieldmate.app.presentation.game.RatingScreen
import com.fieldmate.app.presentation.home.HomeScreen
import com.fieldmate.app.presentation.stats.StatsScreen
import com.fieldmate.app.presentation.team.TeamAdminScreen
import com.fieldmate.app.presentation.team.TeamDetailScreen

@Composable
fun NavGraph(
    navController: NavHostController,
    authViewModel: AuthViewModel = hiltViewModel()
) {
    val currentUser by authViewModel.currentUser.collectAsState()

    // Observar mudanças no usuário e navegar automaticamente
    LaunchedEffect(currentUser) {
        val currentRoute = navController.currentBackStackEntry?.destination?.route

        when {
            // Usuário deslogou
            currentUser == null && currentRoute != Screen.Login.route && currentRoute != Screen.Register.route -> {
                navController.navigate(Screen.Login.route) {
                    popUpTo(0) { inclusive = true }
                }
            }
            // Usuário logado mas sem perfil completo
            currentUser != null && currentUser?.position == null && currentRoute != Screen.Profile.route -> {
                // Não fazer nada se já estiver na tela de registro
                if (currentRoute != Screen.Register.route) {
                    navController.navigate(Screen.Profile.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            }
            // Usuário logado com perfil completo
            currentUser != null && currentUser?.position != null &&
                    (currentRoute == Screen.Login.route || currentRoute == Screen.Register.route || currentRoute == Screen.Profile.route) -> {
                navController.navigate(Screen.Home.route) {
                    popUpTo(0) { inclusive = true }
                }
            }
        }
    }

    NavHost(
        navController = navController,
        startDestination = Screen.Login.route
    ) {
        // Login
        composable(Screen.Login.route) {
            LoginScreen(
                onNavigateToRegister = {
                    navController.navigate(Screen.Register.route)
                },
                onNavigateToProfile = {
                    navController.navigate(Screen.Profile.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onNavigateToHome = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }

        // Registro
        composable(Screen.Register.route) {
            RegisterScreen(
                onNavigateBack = {
                    navController.popBackStack()
                },
                onNavigateToProfile = {
                    navController.navigate(Screen.Profile.route) {
                        popUpTo(Screen.Register.route) { inclusive = true }
                    }
                }
            )
        }

        // Profile
        composable(Screen.Profile.route) {
            ProfileScreen(
                onNavigateToHome = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Profile.route) { inclusive = true }
                    }
                }
            )
        }

        // Home
        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToTeamDetail = { teamId ->
                    navController.navigate(Screen.TeamDetail.createRoute(teamId))
                },
                onNavigateToTeamAdmin = { teamId ->
                    navController.navigate(Screen.TeamAdmin.createRoute(teamId))
                }
            )
        }

        // Team Detail
        composable(
            route = "team_detail/{teamId}",
            arguments = listOf(navArgument("teamId") { type = NavType.StringType })
        ) { backStackEntry ->
            val teamId = backStackEntry.arguments?.getString("teamId") ?: return@composable
            TeamDetailScreen(
                teamId = teamId,
                onNavigateBack = { navController.popBackStack() },
                /*onNavigateToGame = { gameId ->  // ✅ ESTE PARÂMETRO ESTAVA FALTANDO
                    navController.navigate("game/$gameId")*/

            )
        }

        // Team Admin
        composable(
            route = Screen.TeamAdmin.route,
            arguments = listOf(navArgument("teamId") { type = NavType.StringType })
        ) { backStackEntry ->
            val teamId = backStackEntry.arguments?.getString("teamId") ?: return@composable
            TeamAdminScreen(
                teamId = teamId,
                onNavigateBack = { navController.popBackStack() },
                onNavigateToAttendance = { gameId ->
                    navController.navigate(Screen.Attendance.createRoute(gameId))
                },
                onNavigateToGame = { gameId ->
                    navController.navigate(Screen.Game.createRoute(gameId))
                },
                onNavigateToStats = {
                    navController.navigate(Screen.Stats.createRoute(teamId))
                }
            )
        }

        /*// Attendance
        composable(
            route = Screen.Attendance.route,
            arguments = listOf(navArgument("gameId") { type = NavType.StringType })
        ) { backStackEntry ->
            val gameId = backStackEntry.arguments?.getString("gameId") ?: return@composable
            AttendanceScreen(
                gameId = gameId,
                onNavigateToGame = {
                    navController.navigate(Screen.Game.createRoute(gameId)) {
                        popUpTo(Screen.Attendance.route) { inclusive = true }
                    }
                },
                onNavigateBack = { navController.popBackStack() }
            )
        }*/

        // Game
        composable(
            route = Screen.Game.route,
            arguments = listOf(navArgument("gameId") { type = NavType.StringType })
        ) { backStackEntry ->
            val gameId = backStackEntry.arguments?.getString("gameId") ?: return@composable
            GameScreen(
                gameId = gameId,
                onNavigateToRating = {
                    navController.navigate(Screen.Rating.createRoute(gameId))
                },
                onNavigateBack = { navController.popBackStack() }
            )
        }

        // Rating
        composable(
            route = "game/{gameId}",
            arguments = listOf(navArgument("gameId") { type = NavType.StringType })
        ) { backStackEntry ->
            val gameId = backStackEntry.arguments?.getString("gameId") ?: ""
            GameScreen(
                gameId = gameId,
                onNavigateBack = { navController.navigateUp() },
                onNavigateToRating = {
                    navController.navigate("rating/$gameId") {
                        popUpTo("game/$gameId") { inclusive = true }
                    }
                }
            )
        }

// Rota da RatingScreen:
        composable(
            route = "rating/{gameId}",
            arguments = listOf(navArgument("gameId") { type = NavType.StringType })
        ) { backStackEntry ->
            val gameId = backStackEntry.arguments?.getString("gameId") ?: ""
            RatingScreen(
                gameId = gameId,
                onNavigateBack = {
                    navController.navigate("home") {
                        popUpTo("rating/$gameId") { inclusive = true }
                    }
                }
            )
        }

        // Stats
        composable(
            route = Screen.Stats.route,
            arguments = listOf(navArgument("teamId") { type = NavType.StringType })
        ) { backStackEntry ->
            val teamId = backStackEntry.arguments?.getString("teamId") ?: return@composable
            StatsScreen(
                teamId = teamId,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}