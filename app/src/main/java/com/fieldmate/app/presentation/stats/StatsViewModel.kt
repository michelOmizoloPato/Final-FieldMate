package com.fieldmate.app.presentation.stats

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fieldmate.app.domain.repository.GameRepository
import com.fieldmate.app.domain.repository.TeamRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class StatsViewModel @Inject constructor(
    private val gameRepository: GameRepository,
    private val teamRepository: TeamRepository
) : ViewModel() {

    private val _statsState = MutableStateFlow<StatsState>(StatsState.Loading)
    val statsState: StateFlow<StatsState> = _statsState.asStateFlow()

    fun loadTeamStats(teamId: String) {
        viewModelScope.launch {
            gameRepository.getTeamGames(teamId).collect { result ->
                when (result) {
                    is com.fieldmate.app.util.Resource.Success -> {
                        // TODO: Processar estatísticas dos jogos
                        _statsState.value = StatsState.Success(emptyList())
                    }
                    is com.fieldmate.app.util.Resource.Error -> {
                        _statsState.value = StatsState.Error(result.message ?: "Erro ao carregar estatísticas")
                    }
                    else -> {}
                }
            }
        }
    }
}

sealed class StatsState {
    object Loading : StatsState()
    data class Success(val stats: List<PlayerStats>) : StatsState()
    data class Error(val message: String) : StatsState()
}
