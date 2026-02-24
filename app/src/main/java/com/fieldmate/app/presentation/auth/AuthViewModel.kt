package com.fieldmate.app.presentation.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fieldmate.app.data.model.User
import com.fieldmate.app.domain.repository.AuthRepository
import com.fieldmate.app.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _authState = MutableStateFlow<AuthState>(AuthState.Initial)
    val authState: StateFlow<AuthState> = _authState.asStateFlow()

    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser: StateFlow<User?> = _currentUser.asStateFlow()

    init {
        observeAuthState()
    }

    private fun observeAuthState() {
        viewModelScope.launch {
            authRepository.getCurrentUser().collect { user ->
                _currentUser.value = user
            }
        }
    }

    fun signInWithEmail(email: String, password: String) {
        viewModelScope.launch {
            authRepository.signInWithEmail(email, password).collect { result ->
                when (result) {
                    is Resource.Loading -> {
                        _authState.value = AuthState.Loading
                    }
                    is Resource.Success -> {
                        _authState.value = AuthState.Success(result.data!!)
                    }
                    is Resource.Error -> {
                        _authState.value = AuthState.Error(result.message ?: "Erro desconhecido")
                    }
                }
            }
        }
    }



    fun signUpWithEmail(email: String, password: String, name: String) {
        viewModelScope.launch {
            authRepository.signUpWithEmail(email, password, name).collect { result ->
                when (result) {
                    is Resource.Loading -> {
                        _authState.value = AuthState.Loading
                    }
                    is Resource.Success -> {
                        _authState.value = AuthState.Success(result.data!!)
                    }
                    is Resource.Error -> {
                        _authState.value = AuthState.Error(result.message ?: "Erro desconhecido")
                    }
                }
            }
        }
    }

    fun signOut() {
        viewModelScope.launch {
            authRepository.signOut().collect { result ->
                when (result) {
                    is Resource.Success -> {
                        _authState.value = AuthState.SignedOut
                    }
                    is Resource.Error -> {
                        _authState.value = AuthState.Error(result.message ?: "Erro ao sair")
                    }
                    else -> {}
                }
            }
        }
    }

    fun resetPassword(email: String) {
        viewModelScope.launch {
            authRepository.resetPassword(email).collect { result ->
                when (result) {
                    is Resource.Success -> {
                        _authState.value = AuthState.PasswordResetSent
                    }
                    is Resource.Error -> {
                        _authState.value = AuthState.Error(result.message ?: "Erro ao enviar email")
                    }
                    else -> {}
                }
            }
        }
    }

    fun resetState() {
        _authState.value = AuthState.Initial
    }
}

sealed class AuthState {
    object Initial : AuthState()
    object Loading : AuthState()
    data class Success(val user: User) : AuthState()
    data class Error(val message: String) : AuthState()
    object SignedOut : AuthState()
    object ProfileUpdated : AuthState()
    object PasswordResetSent : AuthState()
}