// presentation/calendar/GoogleCalendarViewModel.kt
package com.fieldmate.app.presentation.calendar

import android.content.Intent
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fieldmate.app.data.model.GoogleCalendarEvent
import com.fieldmate.app.data.model.GoogleCalendarInfo
import com.fieldmate.app.data.repository.GoogleCalendarRepository
import com.fieldmate.app.domain.usecase.GoogleCalendarUseCase
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.common.api.ApiException
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GoogleCalendarViewModel @Inject constructor(
    private val googleCalendarUseCase: GoogleCalendarUseCase,
    private val googleCalendarRepository: GoogleCalendarRepository,
    private val googleSignInHandler: GoogleSignInHandler
) : ViewModel() {

    private val _signInState = MutableStateFlow<SignInState>(SignInState.Idle)
    val signInState: StateFlow<SignInState> = _signInState.asStateFlow()

    private val _calendarsState = MutableStateFlow<CalendarsState>(CalendarsState.Idle)
    val calendarsState: StateFlow<CalendarsState> = _calendarsState.asStateFlow()

    private val _eventsState = MutableStateFlow<EventsState>(EventsState.Idle)
    val eventsState: StateFlow<EventsState> = _eventsState.asStateFlow()

    private val _createEventState = MutableStateFlow<CreateEventState>(CreateEventState.Idle)
    val createEventState: StateFlow<CreateEventState> = _createEventState.asStateFlow()

    init {
        checkSignInStatus()
    }

    fun checkSignInStatus() {
        val account = googleSignInHandler.getLastSignedInAccount()
        if (account != null && googleSignInHandler.hasCalendarPermission()) {
            googleCalendarRepository.initializeCalendarService(account)
            _signInState.value = SignInState.SignedIn(account.email ?: "")
        } else {
            _signInState.value = SignInState.SignedOut
        }
    }

    fun getSignInIntent(): Intent {
        return googleSignInHandler.getSignInIntent()
    }

    fun handleSignInResult(data: Intent?) {
        viewModelScope.launch {
            try {
                val task = GoogleSignIn.getSignedInAccountFromIntent(data)
                val account = task.getResult(ApiException::class.java)

                if (account != null) {
                    googleCalendarRepository.initializeCalendarService(account)
                    _signInState.value = SignInState.SignedIn(account.email ?: "")
                } else {
                    _signInState.value = SignInState.Error("Falha ao fazer login")
                }
            } catch (e: ApiException) {
                // Mensagens de erro mais detalhadas
                val errorMessage = when (e.statusCode) {
                    7 -> "Erro de rede. Verifique sua conexão e tente novamente."
                    10 -> "Aplicativo não configurado. Verifique o SHA-1 no Google Cloud Console."
                    12501 -> "Login cancelado pelo usuário."
                    12502 -> "Erro de autenticação. Tente novamente."
                    else -> "Erro ${e.statusCode}: ${e.message}"
                }
                _signInState.value = SignInState.Error(errorMessage)
                android.util.Log.e("GoogleCalendar", "Erro de login: ${e.statusCode} - ${e.message}")
            }
        }
    }

    fun signOut() {
        googleSignInHandler.signOut {
            _signInState.value = SignInState.SignedOut
            googleCalendarRepository.clearService()
        }
    }

    fun loadCalendars() {
        viewModelScope.launch {
            _calendarsState.value = CalendarsState.Loading
            googleCalendarUseCase.getCalendars()
                .onSuccess { calendars ->
                    _calendarsState.value = CalendarsState.Success(calendars)
                }
                .onFailure { error ->
                    _calendarsState.value = CalendarsState.Error(
                        error.message ?: "Erro ao carregar calendários"
                    )
                }
        }
    }

    fun loadUpcomingEvents(maxResults: Int = 10) {
        viewModelScope.launch {
            _eventsState.value = EventsState.Loading
            googleCalendarUseCase.getUpcomingEvents(maxResults)
                .onSuccess { events ->
                    _eventsState.value = EventsState.Success(events)
                }
                .onFailure { error ->
                    _eventsState.value = EventsState.Error(
                        error.message ?: "Erro ao carregar eventos"
                    )
                }
        }
    }

    fun createGameEvent(
        title: String,
        description: String,
        location: String,
        gameDay: String,
        gameTime: String,
        createRecurring: Boolean = false,
        numberOfWeeks: Int = 4,
        attendees: List<String> = emptyList()
    ) {
        viewModelScope.launch {
            _createEventState.value = CreateEventState.Loading

            val result = if (createRecurring) {
                googleCalendarUseCase.createRecurringGameEvents(
                    title = title,
                    description = description,
                    location = location,
                    gameDay = gameDay,
                    gameTime = gameTime,
                    numberOfWeeks = numberOfWeeks,
                    attendees = attendees
                )
            } else {
                googleCalendarUseCase.createGameEvent(
                    title = title,
                    description = description,
                    location = location,
                    gameDay = gameDay,
                    gameTime = gameTime,
                    attendees = attendees
                )
            }

            result
                .onSuccess { eventId ->
                    _createEventState.value = CreateEventState.Success(eventId)
                }
                .onFailure { error ->
                    _createEventState.value = CreateEventState.Error(
                        error.message ?: "Erro ao criar evento"
                    )
                }
        }
    }

    fun deleteEvent(eventId: String) {
        viewModelScope.launch {
            googleCalendarUseCase.deleteEvent(eventId)
                .onSuccess {
                    loadUpcomingEvents()
                }
        }
    }

    fun searchTeamEvents(teamName: String) {
        viewModelScope.launch {
            _eventsState.value = EventsState.Loading
            googleCalendarUseCase.searchTeamEvents(teamName)
                .onSuccess { events ->
                    _eventsState.value = EventsState.Success(events)
                }
                .onFailure { error ->
                    _eventsState.value = EventsState.Error(
                        error.message ?: "Erro ao buscar eventos"
                    )
                }
        }
    }

    fun resetCreateEventState() {
        _createEventState.value = CreateEventState.Idle
    }
}

sealed class SignInState {
    object Idle : SignInState()
    object SignedOut : SignInState()
    data class SignedIn(val email: String) : SignInState()
    data class Error(val message: String) : SignInState()
}

sealed class CalendarsState {
    object Idle : CalendarsState()
    object Loading : CalendarsState()
    data class Success(val calendars: List<GoogleCalendarInfo>) : CalendarsState()
    data class Error(val message: String) : CalendarsState()
}

sealed class EventsState {
    object Idle : EventsState()
    object Loading : EventsState()
    data class Success(val events: List<GoogleCalendarEvent>) : EventsState()
    data class Error(val message: String) : EventsState()
}

sealed class CreateEventState {
    object Idle : CreateEventState()
    object Loading : CreateEventState()
    data class Success(val eventId: String) : CreateEventState()
    data class Error(val message: String) : CreateEventState()
}