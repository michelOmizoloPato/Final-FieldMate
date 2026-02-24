package com.fieldmate.app.presentation.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.fieldmate.app.presentation.auth.AuthViewModel
import com.fieldmate.app.presentation.components.ActionCard
import com.fieldmate.app.presentation.components.FieldMateTopBar
import com.fieldmate.app.presentation.team.CreateTeamDialog
import com.fieldmate.app.presentation.team.TeamViewModel
import com.fieldmate.app.presentation.team.TeamsState
import com.fieldmate.app.presentation.theme.Amarelo
import com.fieldmate.app.presentation.theme.Verde

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onNavigateToTeamDetail: (String) -> Unit,
    onNavigateToTeamAdmin: (String) -> Unit,
    authViewModel: AuthViewModel = hiltViewModel(),
    teamViewModel: TeamViewModel = hiltViewModel()
) {
    var searchQuery by remember { mutableStateOf("") }
    var showCreateDialog by remember { mutableStateOf(false) }

    val currentUser by authViewModel.currentUser.collectAsState()
    val teamsState by teamViewModel.teamsState.collectAsState()

    // Carregar times do usuário ao iniciar
    LaunchedEffect(currentUser) {
        currentUser?.let { user ->
            teamViewModel.loadUserTeams(user.id)
        }
    }

    Scaffold(
        topBar = {
            FieldMateTopBar(
                title = "TIMES",
                subtitle = "Gerencie seus times",
                actions = {
                    IconButton(onClick = { authViewModel.signOut() }) {
                        Icon(
                            imageVector = Icons.Default.Logout,
                            contentDescription = "Sair",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Barra de busca
            item {
                SearchBar(
                    query = searchQuery,
                    onQueryChange = { query ->
                        searchQuery = query
                        if (query.isNotEmpty()) {
                            teamViewModel.searchTeams(query)
                        } else {
                            currentUser?.let { user ->
                                teamViewModel.loadUserTeams(user.id)
                            }
                        }
                    }
                )
            }

            item { Spacer(modifier = Modifier.height(10.dp)) }

            // Botão Criar Time
            item {
                ActionCard(
                    icon = "➕",
                    title = "Criar Time",
                    description = "Funde um novo time",
                    iconBackgroundColor = Amarelo,
                    onClick = { showCreateDialog = true }
                )
            }

            item {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "MEUS TIMES",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                    modifier = Modifier.padding(bottom = 10.dp)
                )
            }

            // Lista de times
            when (val state = teamsState) {
                is TeamsState.Success -> {
                    if (state.teams.isEmpty()) {
                        item {
                            EmptyTeamsMessage(
                                message = if (searchQuery.isNotEmpty())
                                    "Nenhum time encontrado"
                                else
                                    "Você ainda não faz parte de nenhum time"
                            )
                        }
                    } else {
                        items(
                            items = state.teams,
                            key = { team -> team.id }
                        ) { team ->
                            TeamListItem(
                                teamName = team.name,
                                teamDescription = team.description,
                                playerCount = team.playerIds.size,
                                maxPlayers = team.maxPlayers,
                                schedule = "${team.gameDay} ${team.gameTime}",
                                location = team.location,
                                isUserAdmin = currentUser?.let {
                                    team.adminIds.contains(it.id)
                                } ?: false,
                                hasPendingRequest = currentUser?.let {
                                    team.pendingRequests.contains(it.id)
                                } ?: false,
                                onClick = {
                                    if (currentUser?.let { team.adminIds.contains(it.id) } == true) {
                                        onNavigateToTeamAdmin(team.id)
                                    } else {
                                        onNavigateToTeamDetail(team.id)
                                    }
                                }
                            )
                        }
                    }
                }
                is TeamsState.Loading -> {
                    item {
                        LoadingIndicator()
                    }
                }
                is TeamsState.Error -> {
                    item {
                        ErrorMessage(message = state.message)
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(80.dp)) }
        }
    }

    if (showCreateDialog) {
        CreateTeamDialog(
            onDismiss = { showCreateDialog = false },
            onSuccess = { teamId ->
                showCreateDialog = false
                onNavigateToTeamAdmin(teamId)
            }
        )
    }
}

@Composable
private fun SearchBar(
    query: String,
    onQueryChange: (String) -> Unit
) {
    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        placeholder = { Text("Procurar time...") },
        leadingIcon = {
            Icon(Icons.Default.Search, contentDescription = "Buscar")
        },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = MaterialTheme.colorScheme.outline,
            unfocusedBorderColor = MaterialTheme.colorScheme.outline
        ),
        singleLine = true
    )
}

@Composable
private fun EmptyTeamsMessage(message: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(32.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "⚽",
                style = MaterialTheme.typography.displayMedium
            )
            Text(
                text = message,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )
        }
    }
}

@Composable
private fun LoadingIndicator() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(32.dp),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}

@Composable
private fun ErrorMessage(message: String) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.errorContainer
    ) {
        Text(
            text = message,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onErrorContainer,
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Composable
fun TeamListItem(
    teamName: String,
    teamDescription: String,
    playerCount: Int,
    maxPlayers: Int,
    schedule: String,
    location: String,
    isUserAdmin: Boolean,
    hasPendingRequest: Boolean,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            MaterialTheme.colorScheme.outline
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                // Logo do time
                TeamLogo()

                Column(
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    // Nome e badges
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = teamName,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        if (isUserAdmin) {
                            Badge(text = "ADMIN", color = Verde)
                        }

                        if (hasPendingRequest) {
                            Badge(text = "PENDENTE", color = Amarelo)
                        }
                    }

                    // Descrição
                    if (teamDescription.isNotBlank()) {
                        Text(
                            text = teamDescription,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                            maxLines = 1
                        )
                    }

                    // Info do time
                    Text(
                        text = "$playerCount/$maxPlayers jogadores · $schedule",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )

                    // Localização
                    Text(
                        text = "📍 $location",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )
                }
            }

            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = "Ver detalhes",
                tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
            )
        }
    }
}

@Composable
private fun TeamLogo() {
    Box(
        modifier = Modifier
            .size(48.dp)
            .background(
                color = Amarelo.copy(alpha = 0.1f),
                shape = CircleShape
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "⚽",
            style = MaterialTheme.typography.titleMedium
        )
    }
}

@Composable
private fun Badge(
    text: String,
    color: androidx.compose.ui.graphics.Color
) {
    Surface(
        shape = RoundedCornerShape(4.dp),
        color = color.copy(alpha = 0.15f)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = color,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
        )
    }
}