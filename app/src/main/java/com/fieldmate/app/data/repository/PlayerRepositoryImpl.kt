// data/repository/PlayerRepositoryImpl.kt
package com.fieldmate.app.data.repository

import android.util.Log
import com.fieldmate.app.data.model.Player
import com.fieldmate.app.data.model.PlayerPosition
import com.fieldmate.app.domain.repository.PlayerRepository
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class PlayerRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore
) : PlayerRepository {

    override suspend fun getPlayersByTeam(teamId: String): List<Player> {
        return try {
            Log.d("PlayerRepository", "===========================================")
            Log.d("PlayerRepository", "🔍 INICIANDO busca de jogadores")
            Log.d("PlayerRepository", "📝 TeamId recebido: $teamId")
            Log.d("PlayerRepository", "===========================================")

            // Busca o time
            val teamDoc = firestore.collection("teams")
                .document(teamId)
                .get()
                .await()

            Log.d("PlayerRepository", "📄 Time existe? ${teamDoc.exists()}")

            if (!teamDoc.exists()) {
                Log.e("PlayerRepository", "❌ ERRO: Time não encontrado no Firestore!")
                Log.e("PlayerRepository", "Verifique se o teamId está correto: $teamId")
                return emptyList()
            }

            // Log de todos os campos do time
            Log.d("PlayerRepository", "📋 Dados do time:")
            teamDoc.data?.forEach { (key, value) ->
                Log.d("PlayerRepository", "   $key: $value")
            }

            val playerIds = teamDoc.get("playerIds") as? List<String> ?: emptyList()
            Log.d("PlayerRepository", "===========================================")
            Log.d("PlayerRepository", "👥 PlayerIds encontrados: ${playerIds.size}")
            playerIds.forEachIndexed { index, id ->
                Log.d("PlayerRepository", "   [$index] $id")
            }
            Log.d("PlayerRepository", "===========================================")

            if (playerIds.isEmpty()) {
                Log.e("PlayerRepository", "❌ ERRO: Array playerIds está vazio!")
                Log.e("PlayerRepository", "Certifique-se de adicionar jogadores ao time primeiro")
                return emptyList()
            }

            // Busca cada jogador
            val players = mutableListOf<Player>()

            playerIds.forEachIndexed { index, userId ->
                Log.d("PlayerRepository", "-------------------------------------------")
                Log.d("PlayerRepository", "🔍 Buscando jogador ${index + 1}/${playerIds.size}")
                Log.d("PlayerRepository", "📝 UserId: $userId")

                try {
                    val userDoc = firestore.collection("users")
                        .document(userId)
                        .get()
                        .await()

                    Log.d("PlayerRepository", "📄 Usuário existe? ${userDoc.exists()}")

                    if (userDoc.exists()) {
                        val data = userDoc.data
                        Log.d("PlayerRepository", "📋 Dados do usuário:")
                        data?.forEach { (key, value) ->
                            Log.d("PlayerRepository", "   $key: $value")
                        }

                        val displayName = data?.get("displayName") as? String ?: ""
                        val nickname = data?.get("nickname") as? String ?: ""
                        val positionStr = data?.get("position") as? String

                        Log.d("PlayerRepository", "🎯 Campos extraídos:")
                        Log.d("PlayerRepository", "   displayName: $displayName")
                        Log.d("PlayerRepository", "   nickname: $nickname")
                        Log.d("PlayerRepository", "   position: $positionStr")

                        val player = Player(
                            userId = userId,
                            displayName = displayName,
                            nickname = nickname,

                            position = parsePosition(positionStr),
                            photoUrl = data?.get("photoUrl") as? String,
                            number = (data?.get("number") as? Long)?.toInt(),

                            teamIds = (data?.get("teamIds") as? List<String>) ?: emptyList(),

                        )

                        players.add(player)
                        Log.d("PlayerRepository", "✅ Jogador adicionado: ${player.displayName.ifEmpty { player.nickname }}")
                    } else {
                        Log.e("PlayerRepository", "❌ Usuário $userId NÃO EXISTE no Firestore!")
                    }
                } catch (e: Exception) {
                    Log.e("PlayerRepository", "❌ ERRO ao buscar usuário $userId: ${e.message}", e)
                }
            }

            Log.d("PlayerRepository", "===========================================")
            Log.d("PlayerRepository", "✅ RESUMO FINAL:")
            Log.d("PlayerRepository", "   Total de IDs no time: ${playerIds.size}")
            Log.d("PlayerRepository", "   Total de jogadores carregados: ${players.size}")
            Log.d("PlayerRepository", "===========================================")

            // Ordena
            val sortedPlayers = players.sortedWith(
                compareBy(
                    { getPositionOrder(it.position) },
                    { it.number ?: 999 }
                )
            )

            Log.d("PlayerRepository", "📊 Jogadores ordenados:")
            sortedPlayers.forEachIndexed { index, player ->
                Log.d("PlayerRepository", "   ${index + 1}. ${player.displayName.ifEmpty { player.nickname }} - ${player.position} - Nº ${player.number ?: "S/N"}")
            }

            sortedPlayers

        } catch (e: Exception) {
            Log.e("PlayerRepository", "===========================================")
            Log.e("PlayerRepository", "❌ ERRO FATAL ao buscar jogadores!")
            Log.e("PlayerRepository", "Mensagem: ${e.message}")
            Log.e("PlayerRepository", "Stack trace:", e)
            Log.e("PlayerRepository", "===========================================")
            emptyList()
        }
    }

    // ✅ IMPLEMENTE os métodos faltantes (mesmo que não use agora)
    override suspend fun getPlayerById(playerId: String): Player? {
        return try {
            val userDoc = firestore.collection("users")
                .document(playerId)
                .get()
                .await()

            if (userDoc.exists()) {
                val data = userDoc.data
                Player(
                    userId = playerId,
                    displayName = data?.get("displayName") as? String ?: "",
                    nickname = data?.get("nickname") as? String ?: "",

                    position = parsePosition(data?.get("position") as? String),
                    photoUrl = data?.get("photoUrl") as? String,
                    number = (data?.get("number") as? Long)?.toInt(),

                    teamIds = (data?.get("teamIds") as? List<String>) ?: emptyList(),

                )
            } else {
                null
            }
        } catch (e: Exception) {
            Log.e("PlayerRepository", "Erro ao buscar jogador: ${e.message}")
            null
        }
    }

    override suspend fun addPlayer(player: Player): Result<String> {
        return try {
            firestore.collection("users")
                .document(player.userId)
                .set(player)
                .await()
            Result.success(player.userId)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun updatePlayer(player: Player): Result<Unit> {
        return try {
            firestore.collection("users")
                .document(player.userId)
                .set(player)
                .await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

     suspend fun deletePlayer(playerId: String): Result<Unit> {
        return try {
            firestore.collection("users")
                .document(playerId)
                .delete()
                .await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    private fun parsePosition(positionStr: String?): PlayerPosition {
        val position = when (positionStr?.uppercase()) {
            "GOL" -> PlayerPosition.GOL
            "ZAG" -> PlayerPosition.ZAG
            "LAT" -> PlayerPosition.LAT
            "VOL" -> PlayerPosition.VOL
            "MEI" -> PlayerPosition.MEI
            "ATA" -> PlayerPosition.ATA
            else -> PlayerPosition.ATA
        }
        Log.d("PlayerRepository", "🔄 Convertendo posição: '$positionStr' -> $position")
        return position
    }

    private fun getPositionOrder(position: PlayerPosition): Int {
        return when (position) {
            PlayerPosition.GOL -> 1
            PlayerPosition.ZAG -> 2
            PlayerPosition.LAT -> 3
            PlayerPosition.VOL -> 4
            PlayerPosition.MEI -> 5
            PlayerPosition.ATA -> 6
        }
    }
}