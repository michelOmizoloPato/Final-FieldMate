// presentation/calendar/CalendarEventsScreen.kt
package com.fieldmate.app.presentation.calendar

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.fieldmate.app.presentation.components.CalendarEventCard
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalendarEventsScreen(
    onNavigateBack: () -> Unit,
    viewModel: GoogleCalendarViewModel = hiltViewModel()
) {
    val signInState by viewModel.signInState.collectAsState()
    val eventsState by viewModel.eventsState.collectAsState()

    LaunchedEffect(signInState) {
        if (signInState is SignInState.SignedIn) {
            viewModel.loadUpcomingEvents()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Meus Eventos") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Voltar")
                    }
                },
                actions = {
                    IconButton(onClick = { viewModel.loadUpcomingEvents() }) {
                        Icon(Icons.Default.Refresh, contentDescription = "Atualizar")
                    }
                }
            )
        }
    ) { paddingValues ->
        when (val state = eventsState) {
            is EventsState.Success -> {
                if (state.events.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(paddingValues),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("Nenhum evento encontrado")
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(paddingValues),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(state.events) { event ->
                            CalendarEventCard(
                                title = event.summary,
                                description = event.description,
                                location = event.location,
                                startTime = event.startTime.time,
                                endTime = event.endTime.time,
                                onDelete = {
                                    viewModel.deleteEvent(event.id)
                                }
                            )
                        }
                    }
                }
            }
            is EventsState.Loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
            is EventsState.Error -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = state.message,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
            else -> {}
        }
    }
}