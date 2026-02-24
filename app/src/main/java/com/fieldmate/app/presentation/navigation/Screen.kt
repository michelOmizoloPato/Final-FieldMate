package com.fieldmate.app.presentation.navigation

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Register : Screen("register")  // ← NOVO
    object Profile : Screen("profile")
    object Home : Screen("home")
    object TeamDetail : Screen("team_detail/{teamId}") {
        fun createRoute(teamId: String) = "team_detail/$teamId"
    }
    object TeamAdmin : Screen("team_admin/{teamId}") {
        fun createRoute(teamId: String) = "team_admin/$teamId"
    }
    object Attendance : Screen("attendance/{gameId}") {
        fun createRoute(gameId: String) = "attendance/$gameId"
    }
    object Game : Screen("game/{gameId}") {
        fun createRoute(gameId: String) = "game/$gameId"
    }
    object Rating : Screen("rating/{gameId}") {
        fun createRoute(gameId: String) = "rating/$gameId"
    }
    object Stats : Screen("stats/{teamId}") {
        fun createRoute(teamId: String) = "stats/$teamId"
    }
}