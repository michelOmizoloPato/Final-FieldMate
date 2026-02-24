package com.fieldmate.app.data.repository

import android.util.Log
import com.fieldmate.app.data.model.Game
import com.fieldmate.app.data.model.GameStatus
import com.fieldmate.app.data.model.PlayerGameStats
import com.fieldmate.app.domain.repository.GameRepository
import com.fieldmate.app.util.Resource
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.ChevronRight

class GameRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore
) : GameRepository {

    override suspend fun createGame(game: Game): Flow<Resource<String>> = flow {
        try {
            emit(Resource.Loading())

            // 1. Criar o jogo
            val docRef = firestore.collection("games").add(game).await()
            val gameId = docRef.id

            android.util.Log.d("GameRepository", "✅ Jogo criado: $gameId")

            // 2. Adicionar ao time mandante
            firestore.collection("teams")
                .document(game.teamId)
                .update("upcomingGames", FieldValue.arrayUnion(gameId))
                .await()

            android.util.Log.d("GameRepository", "✅ Adicionado ao time: ${game.teamId}")

            // 3. Adicionar ao time adversário
            if (game.opponentId.isNotBlank()) {
                firestore.collection("teams")
                    .document(game.opponentId)
                    .update("upcomingGames", FieldValue.arrayUnion(gameId))
                    .await()

                android.util.Log.d("GameRepository", "✅ Adicionado ao adversário: ${game.opponentId}")
            }

            emit(Resource.Success(gameId))
        } catch (e: Exception) {
            android.util.Log.e("GameRepository", "❌ Erro", e)
            emit(Resource.Error(e.message ?: "Erro ao criar jogo"))
        }
    }

    override suspend fun getGame(gameId: String): Flow<Resource<Game>> = flow {
        try {
            emit(Resource.Loading())
            val snapshot = firestore.collection("games").document(gameId).get().await()
            val game = snapshot.toObject(Game::class.java) 
                ?: throw Exception("Jogo não encontrado")
            emit(Resource.Success(game))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Erro ao buscar jogo"))
        }
    }

    override suspend fun getTeamGames(teamId: String): Flow<Resource<List<Game>>> = flow {
        try {
            emit(Resource.Loading())
            val snapshot = firestore.collection("games")
                .whereEqualTo("teamId", teamId)
                .orderBy("date")
                .get()
                .await()
            
            val games = snapshot.documents.mapNotNull { it.toObject(Game::class.java) }
            emit(Resource.Success(games))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Erro ao buscar jogos"))
        }
    }

    override suspend fun updateGame(game: Game): Flow<Resource<Unit>> = flow {
        try {
            emit(Resource.Loading())
            firestore.collection("games").document(game.id).set(game).await()
            emit(Resource.Success(Unit))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Erro ao atualizar jogo"))
        }
    }

    override suspend fun updatePlayerRatings(
        gameId: String,
        playerRatings: Map<String, Int>
    ): Flow<Resource<Unit>> = flow {
        try {
            emit(Resource.Loading())
            firestore.collection("games")
                .document(gameId)
                .update("playerRatings", playerRatings)
                .await()
            emit(Resource.Success(Unit))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Erro ao atualizar avaliações"))
        }
    }

    override suspend fun updateGameScore(
        gameId: String, 
        homeScore: Int, 
        awayScore: Int
    ): Flow<Resource<Unit>> = flow {
        try {
            emit(Resource.Loading())
            firestore.collection("games")
                .document(gameId)
                .update(
                    mapOf(
                        "homeScore" to homeScore,
                        "awayScore" to awayScore
                    )
                )
                .await()
            emit(Resource.Success(Unit))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Erro ao atualizar placar"))
        }
    }

    override suspend fun updatePlayerStats(
        gameId: String,
        playerId: String,
        stats: PlayerGameStats
    ): Flow<Resource<Unit>> = flow {
        try {
            emit(Resource.Loading())
            firestore.collection("games")
                .document(gameId)
                .update("playerStats.$playerId", stats)
                .await()
            emit(Resource.Success(Unit))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Erro ao atualizar estatísticas"))
        }
    }

    override suspend fun getUpcomingGamesByTeam(teamId: String): List<Game> {
        return try {
            // Busca jogos onde o time é o mandante OU o visitante
            val homeGames = firestore.collection("games")
                .whereEqualTo("teamId", teamId)
                .whereIn("status", listOf("SCHEDULED", "IN_PROGRESS"))
                .get()
                .await()
                .documents
                .mapNotNull { it.toObject(Game::class.java)?.copy(id = it.id) }

            val awayGames = firestore.collection("games")
                .whereEqualTo("opponentTeamId", teamId)
                .whereIn("status", listOf("SCHEDULED", "IN_PROGRESS"))
                .get()
                .await()
                .documents
                .mapNotNull { it.toObject(Game::class.java)?.copy(id = it.id) }

            // Combina e ordena por data
            (homeGames + awayGames)
                .distinctBy { it.id }
                .sortedBy { it.date }
        } catch (e: Exception) {
            Log.e("GameRepository", "Erro ao buscar jogos: ${e.message}")
            emptyList()
        }
    }

    override suspend fun updateAttendance(
        gameId: String,
        attendance: Map<String, Boolean>
    ): Flow<Resource<Unit>> = flow {
        try {
            emit(Resource.Loading())
            firestore.collection("games")
                .document(gameId)
                .update("attendance", attendance)
                .await()
            emit(Resource.Success(Unit))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Erro ao atualizar presença"))
        }
    }

    override suspend fun updatePlayerGoals(
        gameId: String,
        playerGoals: Map<String, Int>
    ): Flow<Resource<Unit>> = flow {
        try {
            emit(Resource.Loading())
            firestore.collection("games")
                .document(gameId)
                .update("playerGoals", playerGoals)
                .await()
            emit(Resource.Success(Unit))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Erro ao atualizar gols"))
        }
    }


    override suspend fun finishGame(gameId: String): Flow<Resource<Unit>> = flow {
        try {
            emit(Resource.Loading())
            firestore.collection("games")
                .document(gameId)
                .update("status", GameStatus.FINISHED.name)
                .await()
            emit(Resource.Success(Unit))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Erro ao finalizar jogo"))
        }
    }
}
