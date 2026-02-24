package com.fieldmate.app.data.repository

import com.fieldmate.app.data.model.Team
import com.fieldmate.app.data.model.User
import com.fieldmate.app.domain.repository.TeamRepository
import com.fieldmate.app.util.Resource
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.callbackFlow
import com.fieldmate.app.data.model.Game
import com.fieldmate.app.data.model.GameStatus
import com.google.firebase.firestore.FieldValue

class TeamRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore
) : TeamRepository {

    override suspend fun createTeam(team: Team): Flow<Resource<String>> = flow {
        try {
            emit(Resource.Loading())

            // Adicionar timestamp atual
            val teamWithTimestamp = team.copy(
                createdAt = System.currentTimeMillis()
            )

            // Criar time no Firestore
            val docRef = firestore.collection("teams").add(teamWithTimestamp).await()

            // Adicionar time ao usuário
            firestore.collection("users")
                .document(team.adminId)
                .update("teamIds", FieldValue.arrayUnion(docRef.id))
                .await()

            emit(Resource.Success(docRef.id))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Erro ao criar time"))
        }
    }

    override suspend fun getUpcomingGames(teamId: String): Flow<Resource<List<Game>>> = flow {
        try {
            emit(Resource.Loading())

            // 1. Buscar o time para pegar a lista de IDs dos jogos
            val teamSnapshot = firestore.collection("teams").document(teamId).get().await()
            val team = teamSnapshot.toObject(Team::class.java)
                ?: throw Exception("Time não encontrado")

            // 2. Buscar os jogos agendados (não finalizados)
            val games = mutableListOf<Game>()
            for (gameId in team.upcomingGames) {
                try {
                    val gameSnapshot = firestore.collection("games").document(gameId).get().await()
                    val game = gameSnapshot.toObject(Game::class.java)?.copy(id = gameSnapshot.id)

                    // Só adicionar se for SCHEDULED ou IN_PROGRESS
                    if (game != null && (game.status == GameStatus.SCHEDULED || game.status == GameStatus.IN_PROGRESS)) {
                        games.add(game)
                    }
                } catch (e: Exception) {
                    android.util.Log.e("TeamRepository", "Erro ao buscar jogo $gameId", e)
                }
            }

            // 3. Ordenar por data (mais próximo primeiro)
            val sortedGames = games.sortedBy { it.date }

            emit(Resource.Success(sortedGames))
        } catch (e: Exception) {
            android.util.Log.e("TeamRepository", "Erro ao buscar próximos jogos", e)
            emit(Resource.Error(e.message ?: "Erro ao buscar próximos jogos"))
        }
    }

    /*override fun getAllTeams(): Flow<List<Team>> = callbackFlow {
        val listener = firestore.collection("teams")
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    android.util.Log.e("TeamRepository", "Erro ao buscar times", error)
                    trySend(emptyList())
                    return@addSnapshotListener
                }

                val teams = snapshot?.documents?.mapNotNull { doc ->
                    try {
                        doc.toObject(Team::class.java)?.copy(id = doc.id)
                    } catch (e: Exception) {
                        android.util.Log.e("TeamRepository", "Erro ao converter time", e)
                        null
                    }
                } ?: emptyList()

                trySend(teams)
            }

        awaitClose { listener.remove() }
    }*/

    override suspend fun getAllTeams(): List<Team> {
        return try {
            firestore.collection("teams")
                .whereEqualTo("visible", true)
                .get()
                .await()
                .documents
                .mapNotNull { it.toObject(Team::class.java)?.copy(id = it.id) }
        } catch (e: Exception) {
            emptyList()
        }
    }


    override suspend fun getTeam(teamId: String): Flow<Resource<Team>> = flow {
        try {
            emit(Resource.Loading())
            val snapshot = firestore.collection("teams").document(teamId).get().await()
            val team = snapshot.toObject(Team::class.java)
                ?: throw Exception("Time não encontrado")
            emit(Resource.Success(team))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Erro ao buscar time"))
        }
    }

    override suspend fun getAvailablePlayers(teamId: String): Flow<Resource<List<User>>> = flow {
        try {
            emit(Resource.Loading())

            // Buscar o time para pegar a lista de jogadores atuais
            val teamSnapshot = firestore.collection("teams").document(teamId).get().await()
            val team = teamSnapshot.toObject(Team::class.java)
                ?: throw Exception("Time não encontrado")

            // Buscar todos os usuários
            val usersSnapshot = firestore.collection("users").get().await()

            // Filtrar: remover jogadores que já estão no time ou têm solicitação pendente
            val availablePlayers = usersSnapshot.documents
                .mapNotNull { it.toObject(User::class.java) }
                .filter { user ->
                    // Não mostrar se já é jogador
                    !team.playerIds.contains(user.id) &&
                            // Não mostrar se já tem solicitação pendente
                            !team.pendingRequests.contains(user.id) &&
                            // Não mostrar se é admin
                            !team.adminIds.contains(user.id) &&
                            // Só mostrar se tem posição definida (perfil completo)
                            user.position != null
                }
                .sortedBy { it.displayName }

            emit(Resource.Success(availablePlayers))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Erro ao buscar jogadores"))
        }
    }

    override suspend fun invitePlayerToTeam(teamId: String, playerId: String): Flow<Resource<Unit>> = flow {
        try {
            emit(Resource.Loading())

            // Adicionar jogador diretamente ao time
            firestore.collection("teams")
                .document(teamId)
                .update("playerIds", FieldValue.arrayUnion(playerId))
                .await()

            // Adicionar time ao jogador
            firestore.collection("users")
                .document(playerId)
                .update("teamIds", FieldValue.arrayUnion(teamId))
                .await()

            emit(Resource.Success(Unit))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Erro ao convidar jogador"))
        }
    }

    override suspend fun getUserTeams(userId: String): Flow<Resource<List<Team>>> = flow {
        try {
            emit(Resource.Loading())
            val snapshot = firestore.collection("teams")
                .whereArrayContains("playerIds", userId)
                .get()
                .await()

            val teams = snapshot.documents.mapNotNull { it.toObject(Team::class.java) }
            emit(Resource.Success(teams))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Erro ao buscar times"))
        }
    }

    override suspend fun updateTeam(team: Team): Flow<Resource<Unit>> = flow {
        try {
            emit(Resource.Loading())
            firestore.collection("teams").document(team.id).set(team).await()
            emit(Resource.Success(Unit))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Erro ao atualizar time"))
        }
    }



    override suspend fun deleteTeam(teamId: String): Flow<Resource<Unit>> = flow {
        try {
            emit(Resource.Loading())
            firestore.collection("teams").document(teamId).delete().await()
            emit(Resource.Success(Unit))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Erro ao deletar time"))
        }
    }

    override suspend fun addPlayerToTeam(teamId: String, playerId: String): Flow<Resource<Unit>> = flow {
        try {
            emit(Resource.Loading())

            // Adicionar jogador ao time
            firestore.collection("teams")
                .document(teamId)
                .update("playerIds", FieldValue.arrayUnion(playerId))
                .await()

            // Adicionar time ao jogador
            firestore.collection("users")
                .document(playerId)
                .update("teamIds", FieldValue.arrayUnion(teamId))
                .await()

            emit(Resource.Success(Unit))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Erro ao adicionar jogador"))
        }
    }

    override suspend fun removePlayerFromTeam(teamId: String, playerId: String): Flow<Resource<Unit>> = flow {
        try {
            emit(Resource.Loading())

            // Remover jogador do time
            firestore.collection("teams")
                .document(teamId)
                .update("playerIds", FieldValue.arrayRemove(playerId))
                .await()

            // Remover time do jogador
            firestore.collection("users")
                .document(playerId)
                .update("teamIds", FieldValue.arrayRemove(teamId))
                .await()

            emit(Resource.Success(Unit))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Erro ao remover jogador"))
        }
    }

    override suspend fun searchTeams(query: String): Flow<Resource<List<Team>>> = flow {
        try {
            emit(Resource.Loading())
            val snapshot = firestore.collection("teams")
                .whereEqualTo("visible", true)  // ← Mudou
                .get()
                .await()

            val teams = snapshot.documents
                .mapNotNull { it.toObject(Team::class.java) }
                .filter { team ->
                    team.name.contains(query, ignoreCase = true)
                }

            emit(Resource.Success(teams))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Erro ao buscar times"))
        }
    }

    override suspend fun getAllPublicTeams(): Flow<Resource<List<Team>>> = flow {
        try {
            emit(Resource.Loading())
            val snapshot = firestore.collection("teams")
                .whereEqualTo("visible", true)  // ← Mudou
                .get()
                .await()

            val teams = snapshot.documents.mapNotNull { it.toObject(Team::class.java) }
            emit(Resource.Success(teams))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Erro ao buscar times"))
        }
    }

    override suspend fun requestToJoinTeam(teamId: String, userId: String): Flow<Resource<Unit>> = flow {
        try {
            emit(Resource.Loading())

            // Adicionar usuário à lista de solicitações pendentes
            firestore.collection("teams")
                .document(teamId)
                .update("pendingRequests", FieldValue.arrayUnion(userId))
                .await()

            emit(Resource.Success(Unit))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Erro ao solicitar entrada"))
        }
    }

    override suspend fun approveJoinRequest(teamId: String, userId: String): Flow<Resource<Unit>> = flow {
        try {
            android.util.Log.d("TeamRepository", "Approving: teamId=$teamId, userId=$userId")
            emit(Resource.Loading())

            // 1. Remover da lista de pendentes
            firestore.collection("teams")
                .document(teamId)
                .update("pendingRequests", FieldValue.arrayRemove(userId))
                .await()

            android.util.Log.d("TeamRepository", "Removed from pendingRequests")

            // 2. Adicionar aos jogadores do time
            firestore.collection("teams")
                .document(teamId)
                .update("playerIds", FieldValue.arrayUnion(userId))
                .await()

            android.util.Log.d("TeamRepository", "Added to playerIds")

            // 3. Adicionar time ao usuário
            firestore.collection("users")
                .document(userId)
                .update("teamIds", FieldValue.arrayUnion(teamId))
                .await()

            android.util.Log.d("TeamRepository", "Added team to user")

            emit(Resource.Success(Unit))
        } catch (e: Exception) {
            android.util.Log.e("TeamRepository", "Error approving: ${e.message}", e)
            emit(Resource.Error(e.message ?: "Erro ao aprovar solicitação"))
        }
    }

    override suspend fun rejectJoinRequest(teamId: String, userId: String): Flow<Resource<Unit>> = flow {
        try {
            emit(Resource.Loading())

            // Remover da lista de pendentes
            firestore.collection("teams")
                .document(teamId)
                .update("pendingRequests", FieldValue.arrayRemove(userId))
                .await()

            emit(Resource.Success(Unit))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Erro ao rejeitar solicitação"))
        }
    }

    override suspend fun getTeamPlayers(teamId: String): Flow<Resource<List<User>>> = flow {
        try {
            emit(Resource.Loading())

            // Buscar time
            val teamSnapshot = firestore.collection("teams").document(teamId).get().await()
            val team = teamSnapshot.toObject(Team::class.java)
                ?: throw Exception("Time não encontrado")

            // Buscar jogadores
            val players = mutableListOf<User>()
            for (playerId in team.playerIds) {
                val userSnapshot = firestore.collection("users").document(playerId).get().await()
                userSnapshot.toObject(User::class.java)?.let { players.add(it) }
            }

            emit(Resource.Success(players))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Erro ao buscar jogadores"))
        }
    }

    override suspend fun getPendingRequests(teamId: String): Flow<Resource<List<User>>> = flow {
        try {
            emit(Resource.Loading())

            // Buscar time
            val teamSnapshot = firestore.collection("teams").document(teamId).get().await()
            val team = teamSnapshot.toObject(Team::class.java)
                ?: throw Exception("Time não encontrado")

            // Buscar usuários pendentes
            val pendingUsers = mutableListOf<User>()
            for (userId in team.pendingRequests) {
                val userSnapshot = firestore.collection("users").document(userId).get().await()
                userSnapshot.toObject(User::class.java)?.let { pendingUsers.add(it) }
            }

            emit(Resource.Success(pendingUsers))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Erro ao buscar solicitações"))
        }
    }
}