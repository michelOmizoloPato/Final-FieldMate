// presentation/game/GameViewModel.kt
package com.fieldmate.app.presentation.game

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fieldmate.app.data.model.Game
import com.fieldmate.app.data.model.GameStatus
import com.fieldmate.app.data.model.Player
import com.fieldmate.app.domain.repository.GameRepository
import com.fieldmate.app.domain.repository.PlayerRepository
import com.fieldmate.app.domain.repository.TeamRepository
import com.fieldmate.app.util.Resource
import com.google.firebase.firestore.FirebaseFirestore
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

@HiltViewModel
class GameViewModel @Inject constructor(
    private val gameRepository: GameRepository,
    private val playerRepository: PlayerRepository,
    private val teamRepository: TeamRepository,
    private val firestore: FirebaseFirestore
) : ViewModel() {

    private val _gameState = MutableStateFlow<GameState>(GameState.Initial)
    val gameState: StateFlow<GameState> = _gameState.asStateFlow()

    private val _teamPlayers = MutableStateFlow<List<Player>>(emptyList())
    val teamPlayers: StateFlow<List<Player>> = _teamPlayers.asStateFlow()

    private val _currentGame = MutableStateFlow<Game?>(null)
    val currentGame: StateFlow<Game?> = _currentGame.asStateFlow()

    private val _timerSeconds = MutableStateFlow(0)
    val timerSeconds: StateFlow<Int> = _timerSeconds.asStateFlow()

    private val _isTimerRunning = MutableStateFlow(false)
    val isTimerRunning: StateFlow<Boolean> = _isTimerRunning.asStateFlow()

    private var timerJob: Job? = null

    private val _homeScore = MutableStateFlow(0)
    val homeScore: StateFlow<Int> = _homeScore.asStateFlow()

    private val _awayScore = MutableStateFlow(0)
    val awayScore: StateFlow<Int> = _awayScore.asStateFlow()

    private val _playerGoals = MutableStateFlow<Map<String, Int>>(emptyMap())
    val playerGoals: StateFlow<Map<String, Int>> = _playerGoals.asStateFlow()

    private val _playerRatings = MutableStateFlow<Map<String, Int>>(emptyMap())
    val playerRatings: StateFlow<Map<String, Int>> = _playerRatings.asStateFlow()

    fun createGame(game: Game) {
        viewModelScope.launch {
            gameRepository.createGame(game).collect { result ->
                when (result) {
                    is Resource.Success -> {
                        loadGame(result.data!!)
                    }
                    is Resource.Error -> {
                        _gameState.value = GameState.Error(result.message ?: "Erro ao criar jogo")
                    }
                    else -> {}
                }
            }
        }
    }

    fun loadGame(gameId: String) {
        viewModelScope.launch {
            Log.d("GameViewModel", "===========================================")
            Log.d("GameViewModel", "🎮 CARREGANDO JOGO")
            Log.d("GameViewModel", "📝 GameId: $gameId")
            Log.d("GameViewModel", "===========================================")

            gameRepository.getGame(gameId).collect { result ->
                when (result) {
                    is Resource.Success -> {
                        _currentGame.value = result.data

                        Log.d("GameViewModel", "✅ Jogo carregado com sucesso")
                        Log.d("GameViewModel", "📋 Dados do jogo:")
                        Log.d("GameViewModel", "   Oponente: ${result.data?.opponentName}")
                        Log.d("GameViewModel", "   TeamId: ${result.data?.teamId}")
                        Log.d("GameViewModel", "   Status: ${result.data?.status}")

                        _homeScore.value = result.data?.homeScore ?: 0
                        _awayScore.value = result.data?.awayScore ?: 0
                        _playerGoals.value = result.data?.playerGoals ?: emptyMap()
                        _playerRatings.value = result.data?.playerRatings ?: emptyMap()
                        _timerSeconds.value = result.data?.duration ?: 0
                        _gameState.value = GameState.Success

                        result.data?.teamId?.let { teamId ->
                            Log.d("GameViewModel", "🎯 Iniciando carregamento de jogadores")
                            Log.d("GameViewModel", "📝 TeamId para busca: $teamId")
                            loadTeamPlayers(teamId)
                        } ?: run {
                            Log.e("GameViewModel", "❌ ERRO: Game não tem teamId!")
                            Log.e("GameViewModel", "Verifique se o jogo foi criado corretamente")
                        }
                    }
                    is Resource.Error -> {
                        Log.e("GameViewModel", "❌ Erro ao carregar jogo: ${result.message}")
                        _gameState.value = GameState.Error(result.message ?: "Erro ao carregar jogo")
                    }
                    else -> {
                        Log.d("GameViewModel", "⏳ Carregando...")
                    }
                }
            }
        }
    }

    private fun loadTeamPlayers(teamId: String) {
        viewModelScope.launch {
            try {
                Log.d("GameViewModel", "🔄 Chamando PlayerRepository...")
                val players = playerRepository.getPlayersByTeam(teamId)
                _teamPlayers.value = players

                Log.d("GameViewModel", "===========================================")
                Log.d("GameViewModel", "✅ JOGADORES RECEBIDOS NO VIEWMODEL")
                Log.d("GameViewModel", "📊 Total: ${players.size}")
                players.forEach { player ->
                    Log.d("GameViewModel", "   - $${player.displayName.ifEmpty { player.nickname }} ($${player.userId})")
                }
                Log.d("GameViewModel", "===========================================")
            } catch (e: Exception) {
                _teamPlayers.value = emptyList()
                Log.e("GameViewModel", "❌ Erro ao carregar jogadores: ${e.message}", e)
            }
        }
    }

    fun toggleTimer() {
        if (_isTimerRunning.value) {
            pauseTimer()
        } else {
            startTimer()
        }
    }

    private fun startTimer() {
        _isTimerRunning.value = true
        timerJob = viewModelScope.launch {
            while (_isTimerRunning.value) {
                delay(1000)
                _timerSeconds.value += 1
            }
        }
    }

    private fun pauseTimer() {
        _isTimerRunning.value = false
        timerJob?.cancel()
    }

    fun resetTimer() {
        pauseTimer()
        _timerSeconds.value = 0
    }

    fun addHomeGoal() {
        _homeScore.value += 1
        updateScore()
    }

    fun removeHomeGoal() {
        if (_homeScore.value > 0) {
            _homeScore.value -= 1
            updateScore()
        }
    }

    fun addAwayGoal() {
        _awayScore.value += 1
        updateScore()
    }

    fun removeAwayGoal() {
        if (_awayScore.value > 0) {
            _awayScore.value -= 1
            updateScore()
        }
    }

    private fun updateScore() {
        val gameId = _currentGame.value?.id ?: return
        viewModelScope.launch {
            try {
                firestore.collection("games")
                    .document(gameId)
                    .update(
                        mapOf(
                            "homeScore" to _homeScore.value,
                            "awayScore" to _awayScore.value
                        )
                    )
                    .await()
            } catch (e: Exception) {
                Log.e("GameViewModel", "❌ Erro ao atualizar placar: ${e.message}")
            }
        }
    }

    fun updatePlayerGoals(playerId: String, goals: Int) {
        Log.d("GameViewModel", "🔵 Atualizando gols do jogador $$playerId: $$goals")

        val updatedGoals = _playerGoals.value.toMutableMap()
        updatedGoals[playerId] = goals
        _playerGoals.value = updatedGoals

        Log.d("GameViewModel", "🟢 Estado atualizado: ${_playerGoals.value}")

        val gameId = _currentGame.value?.id ?: return
        viewModelScope.launch {
            try {
                firestore.collection("games")
                    .document(gameId)
                    .update("playerGoals", _playerGoals.value)
                    .await()
                Log.d("GameViewModel", "✅ Gols salvos com sucesso")
            } catch (e: Exception) {
                Log.e("GameViewModel", "❌ Erro ao salvar gols: ${e.message}")
            }
        }
    }

    fun getPlayerGoals(playerId: String): Int {
        return _playerGoals.value[playerId] ?: 0
    }

    fun updatePlayerRating(playerId: String, rating: Int) {
        Log.d("GameViewModel", "⭐ Atualizando avaliação do jogador $$playerId: $$rating")

        _playerRatings.value = _playerRatings.value + (playerId to rating)

        Log.d("GameViewModel", "🟢 Avaliações atualizadas: ${_playerRatings.value}")

        val gameId = _currentGame.value?.id ?: return
        viewModelScope.launch {
            try {
                firestore.collection("games")
                    .document(gameId)
                    .update("playerRatings", _playerRatings.value)
                    .await()
                Log.d("GameViewModel", "✅ Avaliações salvas com sucesso")
            } catch (e: Exception) {
                Log.e("GameViewModel", "❌ Erro ao salvar avaliações: ${e.message}")
            }
        }
    }

    fun getPlayerRating(playerId: String): Int {
        return _playerRatings.value[playerId] ?: 0
    }

    fun updateAttendance(attendance: Map<String, Boolean>) {
        val gameId = _currentGame.value?.id ?: return
        viewModelScope.launch {
            gameRepository.updateAttendance(gameId, attendance).collect {}
        }
    }

    fun finishGame() {
        pauseTimer()
        val gameId = _currentGame.value?.id ?: return

        viewModelScope.launch {
            try {
                val updatedGame = _currentGame.value?.copy(
                    duration = _timerSeconds.value,
                    status = GameStatus.FINISHED,
                    homeScore = _homeScore.value,
                    awayScore = _awayScore.value,
                    playerGoals = _playerGoals.value,
                    playerRatings = _playerRatings.value
                )

                if (updatedGame != null) {
                    gameRepository.updateGame(updatedGame).collect { result ->
                        when (result) {
                            is Resource.Success -> {
                                // Atualiza os gols no perfil de cada jogador
                                updatePlayerProfileGoals()
                                _gameState.value = GameState.GameFinished
                            }
                            is Resource.Error -> {
                                _gameState.value = GameState.Error(result.message ?: "Erro ao finalizar jogo")
                            }
                            else -> {}
                        }
                    }
                }
            } catch (e: Exception) {
                _gameState.value = GameState.Error(e.message ?: "Erro ao finalizar jogo")
            }
        }
    }

    private suspend fun updatePlayerProfileGoals() {
        try {
            _playerGoals.value.forEach { (userId, goalsInGame) ->
                if (goalsInGame > 0) {
                    val userDoc = firestore.collection("users")
                        .document(userId)
                        .get()
                        .await()

                    val currentTotalGoals = (userDoc.get("totalGoals") as? Long)?.toInt() ?: 0
                    val newTotalGoals = currentTotalGoals + goalsInGame

                    firestore.collection("users")
                        .document(userId)
                        .update("totalGoals", newTotalGoals)
                        .await()

                    Log.d("GameViewModel", "✅ Gols atualizados para $$userId: $$currentTotalGoals -> $newTotalGoals")
                }
            }
        } catch (e: Exception) {
            Log.e("GameViewModel", "❌ Erro ao atualizar gols dos jogadores: ${e.message}")
        }
    }
}

sealed class GameState {
    object Initial : GameState()
    object Success : GameState()
    object GameFinished : GameState()
    data class Error(val message: String) : GameState()
}