package com.fieldmate.app.domain.repository

import com.fieldmate.app.data.model.Game
import com.fieldmate.app.data.model.PlayerGameStats
import com.fieldmate.app.util.Resource
import kotlinx.coroutines.flow.Flow

interface GameRepository {
    suspend fun createGame(game: Game): Flow<Resource<String>>
    suspend fun getGame(gameId: String): Flow<Resource<Game>>
    suspend fun getTeamGames(teamId: String): Flow<Resource<List<Game>>>
    suspend fun updateGame(game: Game): Flow<Resource<Unit>>
    suspend fun updateGameScore(gameId: String, homeScore: Int, awayScore: Int): Flow<Resource<Unit>>
    suspend fun updatePlayerStats(gameId: String, playerId: String, stats: PlayerGameStats): Flow<Resource<Unit>>
    suspend fun updateAttendance(gameId: String, attendance: Map<String, Boolean>): Flow<Resource<Unit>>
    suspend fun finishGame(gameId: String): Flow<Resource<Unit>>
    suspend fun updatePlayerGoals(gameId: String, playerGoals: Map<String, Int>): Flow<Resource<Unit>>

    suspend fun updatePlayerRatings(gameId: String, playerRatings: Map<String, Int>): Flow<Resource<Unit>>

    suspend fun getUpcomingGamesByTeam(teamId: String): List<Game>
}
