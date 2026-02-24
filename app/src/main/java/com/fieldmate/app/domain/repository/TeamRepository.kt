package com.fieldmate.app.domain.repository

import com.fieldmate.app.data.model.Game
import com.fieldmate.app.data.model.Team
import com.fieldmate.app.data.model.User
import com.fieldmate.app.util.Resource
import kotlinx.coroutines.flow.Flow

interface TeamRepository {
    suspend fun createTeam(team: Team): Flow<Resource<String>>
    suspend fun getTeam(teamId: String): Flow<Resource<Team>>
    suspend fun getUserTeams(userId: String): Flow<Resource<List<Team>>>
    suspend fun updateTeam(team: Team): Flow<Resource<Unit>>
    suspend fun deleteTeam(teamId: String): Flow<Resource<Unit>>
    suspend fun addPlayerToTeam(teamId: String, playerId: String): Flow<Resource<Unit>>
    suspend fun removePlayerFromTeam(teamId: String, playerId: String): Flow<Resource<Unit>>
    suspend fun searchTeams(query: String): Flow<Resource<List<Team>>>
    suspend fun getAllPublicTeams(): Flow<Resource<List<Team>>>
    suspend fun requestToJoinTeam(teamId: String, userId: String): Flow<Resource<Unit>>
    suspend fun approveJoinRequest(teamId: String, userId: String): Flow<Resource<Unit>>
    suspend fun rejectJoinRequest(teamId: String, userId: String): Flow<Resource<Unit>>
    suspend fun getTeamPlayers(teamId: String): Flow<Resource<List<User>>>
    suspend fun getPendingRequests(teamId: String): Flow<Resource<List<User>>>
    suspend fun getAvailablePlayers(teamId: String): Flow<Resource<List<User>>>
    suspend fun invitePlayerToTeam(teamId: String, playerId: String): Flow<Resource<Unit>>

    suspend fun getUpcomingGames(teamId: String): Flow<Resource<List<Game>>>

    suspend fun getAllTeams(): List<Team>
}

