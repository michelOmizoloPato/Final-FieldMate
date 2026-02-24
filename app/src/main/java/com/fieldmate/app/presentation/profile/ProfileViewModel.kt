package com.fieldmate.app.presentation.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fieldmate.app.data.model.PlayerPosition
import com.fieldmate.app.data.model.User
import com.fieldmate.app.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    fun updateName(name: String) {
        _uiState.value = _uiState.value.copy(name = name)
    }

    fun updateAge(age: String) {
        _uiState.value = _uiState.value.copy(age = age.toIntOrNull())
    }

    fun updateNickname(nickname: String) {
        _uiState.value = _uiState.value.copy(nickname = nickname)
    }

    fun updatePosition(position: PlayerPosition) {
        _uiState.value = _uiState.value.copy(position = position)
    }

    fun saveProfile(userId: String, email: String, photoUrl: String?) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            
            val user = User(
                id = userId,
                email = email,
                displayName = _uiState.value.name,
                photoUrl = photoUrl,
                age = _uiState.value.age,
                nickname = _uiState.value.nickname,
                position = _uiState.value.position
            )

            authRepository.updateUserProfile(user).collect { result ->
                when (result) {
                    is com.fieldmate.app.util.Resource.Success -> {
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            isSuccess = true
                        )
                    }
                    is com.fieldmate.app.util.Resource.Error -> {
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            error = result.message
                        )
                    }
                    else -> {}
                }
            }
        }
    }
}

data class ProfileUiState(
    val name: String = "",
    val age: Int? = null,
    val nickname: String = "",
    val position: PlayerPosition = PlayerPosition.ATA,
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val error: String? = null
)
