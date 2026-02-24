package com.fieldmate.app.data.model

import com.google.firebase.firestore.DocumentId

data class Game(
    @DocumentId
    val id: String = "",
    val teamId: String = "",
    val opponentTeamId: String? = null,
    val opponentName: String = "",
    val opponentId: String = "",
    val date: Long = System.currentTimeMillis(),
    val location: String = "",
    val homeScore: Int = 0,
    val awayScore: Int = 0,
    val duration: Int = 0, // em segundos
    val status: GameStatus = GameStatus.SCHEDULED,
    val playerStats: Map<String, PlayerGameStats> = emptyMap(),
    val attendance: Map<String, Boolean> = emptyMap(),
    val playerGoals: Map<String, Int> = emptyMap(),
    val playerRatings: Map<String, Int> = emptyMap()
)

enum class GameStatus {
    SCHEDULED,
    IN_PROGRESS,
    FINISHED,
    CANCELLED
}

data class PlayerGameStats(
    val playerId: String = "",
    val goals: Int = 0,
    val rating: Int = 0, // 1-5 estrelas
    val present: Boolean = false
)
