package com.fieldmate.app.domain.repository

import com.fieldmate.app.data.model.Player

interface PlayerRepository {
    suspend fun getPlayersByTeam(teamId: String): List<Player>
    suspend fun getPlayerById(playerId: String): Player?
    suspend fun addPlayer(player: Player): Result<String>
    suspend fun updatePlayer(player: Player): Result<Unit>


}