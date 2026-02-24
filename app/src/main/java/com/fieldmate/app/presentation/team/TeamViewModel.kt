package com.fieldmate.app.presentation.team

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fieldmate.app.data.model.Game
import com.fieldmate.app.data.model.Team
import com.fieldmate.app.data.model.User
import com.fieldmate.app.domain.repository.TeamRepository
import com.fieldmate.app.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TeamViewModel @Inject constructor(
    private val teamRepository: TeamRepository
) : ViewModel() {

    // ✅ ADICIONADO: Estado para um time específico
    private val _teamState = MutableStateFlow<TeamState>(TeamState.Idle)
    val teamState: StateFlow<TeamState> = _teamState.asStateFlow()

    private val _teamsState = MutableStateFlow<TeamsState>(TeamsState.Loading)
    val teamsState: StateFlow<TeamsState> = _teamsState.asStateFlow()

    private val _selectedTeam = MutableStateFlow<Team?>(null)
    val selectedTeam: StateFlow<Team?> = _selectedTeam.asStateFlow()

    private val _allTeams = MutableStateFlow<List<Team>>(emptyList())
    val allTeams: StateFlow<List<Team>> = _allTeams.asStateFlow()

    private val _createTeamState = MutableStateFlow<CreateTeamState>(CreateTeamState.Initial)
    val createTeamState: StateFlow<CreateTeamState> = _createTeamState.asStateFlow()

    private val _teamPlayers = MutableStateFlow<List<User>>(emptyList())
    val teamPlayers: StateFlow<List<User>> = _teamPlayers.asStateFlow()

    private val _pendingRequests = MutableStateFlow<List<User>>(emptyList())
    val pendingRequests: StateFlow<List<User>> = _pendingRequests.asStateFlow()

    private val _joinRequestState = MutableStateFlow<JoinRequestState>(JoinRequestState.Initial)
    val joinRequestState: StateFlow<JoinRequestState> = _joinRequestState.asStateFlow()

    private val _upcomingGames = MutableStateFlow<List<Game>>(emptyList())
    val upcomingGames: StateFlow<List<Game>> = _upcomingGames.asStateFlow()

    private val _availablePlayers = MutableStateFlow<List<User>>(emptyList())
    val availablePlayers: StateFlow<List<User>> = _availablePlayers.asStateFlow()

    private val _invitePlayerState = MutableStateFlow<InvitePlayerState>(InvitePlayerState.Initial)
    val invitePlayerState: StateFlow<InvitePlayerState> = _invitePlayerState.asStateFlow()

    fun loadAllTeams() {
        viewModelScope.launch {
            try {
                val teams = teamRepository.getAllTeams()
                _allTeams.value = teams
            } catch (e: Exception) {
                Log.e("TeamViewModel", "Erro ao carregar times: ${e.message}")
            }
        }
    }

    fun loadUpcomingGames(teamId: String) {
        viewModelScope.launch {
            teamRepository.getUpcomingGames(teamId).collect { result ->
                when (result) {
                    is Resource.Success -> {
                        _upcomingGames.value = result.data ?: emptyList()
                        Log.d("TeamViewModel", "✅ ${result.data?.size} jogos carregados")
                    }
                    is Resource.Error -> {
                        Log.e("TeamViewModel", "❌ Erro: ${result.message}")
                        _upcomingGames.value = emptyList()
                    }
                    is Resource.Loading -> {
                        // Loading
                    }
                }
            }
        }
    }

    fun loadUserTeams(userId: String) {
        viewModelScope.launch {
            teamRepository.getUserTeams(userId).collect { result ->
                _teamsState.value = when (result) {
                    is Resource.Loading -> TeamsState.Loading
                    is Resource.Success -> TeamsState.Success(result.data ?: emptyList())
                    is Resource.Error -> TeamsState.Error(result.message ?: "Erro ao carregar times")
                }
            }
        }
    }

    fun loadAllPublicTeams() {
        viewModelScope.launch {
            teamRepository.getAllPublicTeams().collect { result ->
                _teamsState.value = when (result) {
                    is Resource.Loading -> TeamsState.Loading
                    is Resource.Success -> TeamsState.Success(result.data ?: emptyList())
                    is Resource.Error -> TeamsState.Error(result.message ?: "Erro ao carregar times")
                }
            }
        }
    }

    // ✅ ATUALIZADO: Agora também atualiza teamState
    fun loadTeam(teamId: String) {
        viewModelScope.launch {
            _teamState.value = TeamState.Loading
            teamRepository.getTeam(teamId).collect { result ->
                when (result) {
                    is Resource.Loading -> {
                        _teamState.value = TeamState.Loading
                    }
                    is Resource.Success -> {
                        val team = result.data
                        _selectedTeam.value = team
                        if (team != null) {
                            _teamState.value = TeamState.Success(team)
                        } else {
                            _teamState.value = TeamState.Error("Time não encontrado")
                        }
                    }
                    is Resource.Error -> {
                        val errorMsg = result.message ?: "Erro ao carregar time"
                        _teamState.value = TeamState.Error(errorMsg)
                        _teamsState.value = TeamsState.Error(errorMsg)
                    }
                }
            }
        }
    }

    fun createTeam(team: Team) {
        viewModelScope.launch {
            teamRepository.createTeam(team).collect { result ->
                _createTeamState.value = when (result) {
                    is Resource.Loading -> CreateTeamState.Loading
                    is Resource.Success -> CreateTeamState.Success(result.data!!)
                    is Resource.Error -> CreateTeamState.Error(result.message ?: "Erro ao criar time")
                }
            }
        }
    }

    fun searchTeams(query: String) {
        viewModelScope.launch {
            teamRepository.searchTeams(query).collect { result ->
                _teamsState.value = when (result) {
                    is Resource.Loading -> TeamsState.Loading
                    is Resource.Success -> TeamsState.Success(result.data ?: emptyList())
                    is Resource.Error -> TeamsState.Error(result.message ?: "Erro na busca")
                }
            }
        }
    }

    fun requestToJoinTeam(teamId: String, userId: String) {
        viewModelScope.launch {
            teamRepository.requestToJoinTeam(teamId, userId).collect { result ->
                _joinRequestState.value = when (result) {
                    is Resource.Loading -> JoinRequestState.Loading
                    is Resource.Success -> {
                        loadTeam(teamId) // Recarregar time
                        JoinRequestState.Success
                    }
                    is Resource.Error -> JoinRequestState.Error(result.message ?: "Erro ao solicitar")
                }
            }
        }
    }

    fun cancelJoinRequest(teamId: String, userId: String) {
        viewModelScope.launch {
            teamRepository.rejectJoinRequest(teamId, userId).collect { result ->
                when (result) {
                    is Resource.Success -> {
                        loadTeam(teamId)
                    }
                    else -> {}
                }
            }
        }
    }

    fun leaveTeam(teamId: String, userId: String) {
        viewModelScope.launch {
            teamRepository.removePlayerFromTeam(teamId, userId).collect { result ->
                when (result) {
                    is Resource.Success -> {
                        loadTeam(teamId)
                    }
                    else -> {}
                }
            }
        }
    }

    fun loadTeamPlayers(teamId: String) {
        viewModelScope.launch {
            teamRepository.getTeamPlayers(teamId).collect { result ->
                when (result) {
                    is Resource.Success -> {
                        _teamPlayers.value = result.data ?: emptyList()
                    }
                    else -> {}
                }
            }
        }
    }

    fun loadPendingRequests(teamId: String) {
        viewModelScope.launch {
            teamRepository.getPendingRequests(teamId).collect { result ->
                when (result) {
                    is Resource.Success -> {
                        _pendingRequests.value = result.data ?: emptyList()
                    }
                    else -> {}
                }
            }
        }
    }

    fun approveJoinRequest(teamId: String, userId: String) {
        Log.d("TeamViewModel", "Approving request: teamId=$teamId, userId=$userId")
        viewModelScope.launch {
            teamRepository.approveJoinRequest(teamId, userId).collect { result ->
                Log.d("TeamViewModel", "Approve result: $result")
                when (result) {
                    is Resource.Success -> {
                        Log.d("TeamViewModel", "Approved! Reloading data...")
                        loadTeam(teamId)
                        loadPendingRequests(teamId)
                        loadTeamPlayers(teamId)
                    }
                    is Resource.Error -> {
                        Log.e("TeamViewModel", "Error approving: ${result.message}")
                    }
                    else -> {}
                }
            }
        }
    }

    fun rejectJoinRequest(teamId: String, userId: String) {
        Log.d("TeamViewModel", "Rejecting request: teamId=$teamId, userId=$userId")
        viewModelScope.launch {
            teamRepository.rejectJoinRequest(teamId, userId).collect { result ->
                Log.d("TeamViewModel", "Reject result: $result")
                when (result) {
                    is Resource.Success -> {
                        Log.d("TeamViewModel", "Rejected! Reloading data...")
                        loadTeam(teamId)
                        loadPendingRequests(teamId)
                    }
                    is Resource.Error -> {
                        Log.e("TeamViewModel", "Error rejecting: ${result.message}")
                    }
                    else -> {}
                }
            }
        }
    }

    fun removePlayerFromTeam(teamId: String, playerId: String) {
        viewModelScope.launch {
            teamRepository.removePlayerFromTeam(teamId, playerId).collect { result ->
                when (result) {
                    is Resource.Success -> {
                        loadTeamPlayers(teamId)
                        loadTeam(teamId)
                    }
                    is Resource.Error -> {
                        // Pode adicionar tratamento de erro aqui se quiser
                    }
                    else -> {}
                }
            }
        }
    }

    fun loadAvailablePlayers(teamId: String) {
        viewModelScope.launch {
            teamRepository.getAvailablePlayers(teamId).collect { result ->
                when (result) {
                    is Resource.Success -> _availablePlayers.value = result.data ?: emptyList()
                    is Resource.Error -> _availablePlayers.value = emptyList()
                    else -> {}
                }
            }
        }
    }

    fun invitePlayer(teamId: String, playerId: String) {
        viewModelScope.launch {
            _invitePlayerState.value = InvitePlayerState.Loading
            teamRepository.invitePlayerToTeam(teamId, playerId).collect { result ->
                _invitePlayerState.value = when (result) {
                    is Resource.Success -> InvitePlayerState.Success
                    is Resource.Error -> InvitePlayerState.Error(result.message ?: "Erro ao convidar jogador")
                    else -> InvitePlayerState.Initial
                }
            }
        }
    }

    fun resetCreateState() {
        _createTeamState.value = CreateTeamState.Initial
    }

    fun resetInviteState() {
        _invitePlayerState.value = InvitePlayerState.Initial
    }

    fun resetJoinRequestState() {
        _joinRequestState.value = JoinRequestState.Initial
    }
}

// ✅ ADICIONADO: Estado para um time específico
sealed class TeamState {
    object Idle : TeamState()
    object Loading : TeamState()
    data class Success(val team: Team) : TeamState()
    data class Error(val message: String) : TeamState()
}

sealed class TeamsState {
    object Loading : TeamsState()
    data class Success(val teams: List<Team>) : TeamsState()
    data class Error(val message: String) : TeamsState()
}

sealed class CreateTeamState {
    object Initial : CreateTeamState()
    object Loading : CreateTeamState()
    data class Success(val teamId: String) : CreateTeamState()
    data class Error(val message: String) : CreateTeamState()
}

sealed class InvitePlayerState {
    object Initial : InvitePlayerState()
    object Loading : InvitePlayerState()
    object Success : InvitePlayerState()
    data class Error(val message: String) : InvitePlayerState()
}

sealed class JoinRequestState {
    object Initial : JoinRequestState()
    object Loading : JoinRequestState()
    object Success : JoinRequestState()
    data class Error(val message: String) : JoinRequestState()
}