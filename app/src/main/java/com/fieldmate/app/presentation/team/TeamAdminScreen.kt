package com.fieldmate.app.presentation.team

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.fieldmate.app.data.model.Game
import com.fieldmate.app.presentation.components.ActionCard
import com.fieldmate.app.presentation.components.FieldMateTopBar
import com.fieldmate.app.presentation.game.GameViewModel
import com.fieldmate.app.presentation.theme.Amarelo
import com.fieldmate.app.presentation.theme.Verde
import com.fieldmate.app.presentation.theme.VerdeDark
import com.fieldmate.app.presentation.theme.Vermelho
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun TeamAdminScreen(
    teamId: String,
    onNavigateBack: () -> Unit,
    onNavigateToAttendance: (String) -> Unit,
    onNavigateToGame: (String) -> Unit,
    onNavigateToStats: () -> Unit,
    teamViewModel: TeamViewModel = hiltViewModel(),
    gameViewModel: GameViewModel = hiltViewModel()
) {
    var showScheduleDialog by remember { mutableStateOf(false) }
    var showInviteDialog by remember { mutableStateOf(false) }
    var showPlayersDialog by remember { mutableStateOf(false) }

    val selectedTeam by teamViewModel.selectedTeam.collectAsState()
    val teamPlayers by teamViewModel.teamPlayers.collectAsState()
    val pendingRequests by teamViewModel.pendingRequests.collectAsState()
    val upcomingGames by teamViewModel.upcomingGames.collectAsState()

    var refreshKey by remember { mutableStateOf(0) }

    LaunchedEffect(teamId, refreshKey) {
        android.util.Log.d("TeamAdminScreen", "Loading data... (refreshKey=$refreshKey)")
        teamViewModel.loadTeam(teamId)
        teamViewModel.loadTeamPlayers(teamId)
        teamViewModel.loadPendingRequests(teamId)
        teamViewModel.loadUpcomingGames(teamId)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        FieldMateTopBar(
            title = "MEU TIME",
            subtitle = "Área do Administrador",
            onBackClick = onNavigateBack
        )

        selectedTeam?.let { team ->
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Hero card do time
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(20.dp))
                            .background(
                                brush = Brush.horizontalGradient(
                                    colors = listOf(VerdeDark, Verde.copy(alpha = 0.3f))
                                )
                            )
                            .padding(24.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(64.dp)
                                    .clip(CircleShape)
                                    .background(MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.15f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "🏆",
                                    style = MaterialTheme.typography.displayMedium
                                )
                            }
                            Text(
                                text = team.name.uppercase(),
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onPrimary
                            )
                            Text(
                                text = "${team.playerIds.size} jogadores · ${team.gameDay} ${team.gameTime} · ${team.location}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.7f)
                            )
                        }
                    }
                }

                // Solicitações Pendentes
                if (pendingRequests.isNotEmpty()) {
                    item {
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = Amarelo.copy(alpha = 0.1f),
                            border = androidx.compose.foundation.BorderStroke(1.dp, Amarelo)
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(
                                        text = "🔔",
                                        style = MaterialTheme.typography.titleMedium
                                    )
                                    Text(
                                        text = "SOLICITAÇÕES PENDENTES (${pendingRequests.size})",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = Amarelo
                                    )
                                }

                                Text(
                                    text = "${pendingRequests.size} ${if (pendingRequests.size == 1) "pessoa quer" else "pessoas querem"} entrar no time",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                                )
                            }
                        }
                    }

                    items(pendingRequests) { user ->
                        PendingRequestCard(
                            userName = user.displayName,
                            userPosition = user.position?.displayName ?: "Não informado",
                            userAge = user.age?.toString() ?: "N/A",
                            onApprove = {
                                teamViewModel.approveJoinRequest(teamId, user.id)
                                kotlinx.coroutines.MainScope().launch {
                                    delay(500)
                                    refreshKey++
                                }
                            },
                            onReject = {
                                teamViewModel.rejectJoinRequest(teamId, user.id)
                                kotlinx.coroutines.MainScope().launch {
                                    delay(500)
                                    refreshKey++
                                }
                            }
                        )
                    }
                }

                //ações administrativas
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        AdminButton(
                            icon = "👥",
                            label = "Ver Jogadores",
                            onClick = { showPlayersDialog = true },
                            modifier = Modifier.weight(1f)
                        )
                        AdminButton(
                            icon = "📨",
                            label = "Convidar Jogador",
                            onClick = { showInviteDialog = true },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                item {
                    AdminButton(
                        icon = "📅",
                        label = "Agendar Jogo",
                        onClick = { showScheduleDialog = true },
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                // SEÇÃO DE PRÓXIMOS JOGOS
                item {
                    Text(
                        text = "PRÓXIMOS JOGOS",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }

                if (upcomingGames.isEmpty()) {
                    item {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surface
                            ),
                            shape = RoundedCornerShape(16.dp)
                        ) {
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
                                    Icon(
                                        imageVector = Icons.Default.CalendarToday,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                                        modifier = Modifier.size(48.dp)
                                    )
                                    Text(
                                        text = "Nenhum jogo agendado",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                    )
                                }
                            }
                        }
                    }
                } else {
                    items(upcomingGames) { game ->
                        GameCard(
                            game = game,
                            onClick = { onNavigateToGame(game.id) }
                        )
                    }
                }

                // Estatísticas
                item {
                    ActionCard(
                        icon = "📊",
                        title = "Estatísticas do Time",
                        description = "Gols, notas e desempenho",
                        iconBackgroundColor = Amarelo,
                        onClick = onNavigateToStats
                    )
                }

                item { Spacer(modifier = Modifier.height(80.dp)) }
            }
        }
    }

    // Dialogs
    if (showScheduleDialog) {
        ScheduleGameDialog(
            teamId = teamId,
            onDismiss = {
                showScheduleDialog = false
                refreshKey++
            },
            onConfirm = { game ->
                gameViewModel.createGame(game)
                showScheduleDialog = false
                kotlinx.coroutines.MainScope().launch {
                    delay(500)
                    refreshKey++
                }
            }
        )
    }

    if (showPlayersDialog) {
        PlayersListDialog(
            players = teamPlayers,
            onDismiss = { showPlayersDialog = false },
            onRemovePlayer = { playerId ->
                teamViewModel.removePlayerFromTeam(teamId, playerId)
            }
        )
    }

    if (showInviteDialog) {
        InvitePlayerDialog(
            teamId = teamId,
            onDismiss = { showInviteDialog = false }
        )
    }
}

@Composable
fun GameCard(
    game: Game,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        shape = RoundedCornerShape(16.dp)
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
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(Verde.copy(alpha = 0.15f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.CalendarToday,
                        contentDescription = null,
                        tint = Verde,
                        modifier = Modifier.size(24.dp)
                    )
                }

                Column {
                    Text(
                        text = "vs ${game.opponentName}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = formatGameDate(game.date),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )
                    Text(
                        text = game.location,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )
                }
            }

            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
            )
        }
    }
}

private fun formatGameDate(timestamp: Long): String {
    val date = Date(timestamp)
    val format = SimpleDateFormat("EEE, dd/MM, HH:mm", Locale("pt", "BR"))
    return format.format(date)
}

@Composable
fun PendingRequestCard(
    userName: String,
    userPosition: String,
    userAge: String,
    onApprove: () -> Unit,
    onReject: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surface,
        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            MaterialTheme.colorScheme.outline
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(Verde.copy(alpha = 0.15f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = userName.firstOrNull()?.toString()?.uppercase() ?: "?",
                        style = MaterialTheme.typography.titleMedium,
                        color = Verde
                    )
                }

                Column {
                    Text(
                        text = userName,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "$userPosition · $userAge anos",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )
                }
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                IconButton(
                    onClick = onReject,
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(Vermelho.copy(alpha = 0.15f))
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Rejeitar",
                        tint = Vermelho
                    )
                }

                IconButton(
                    onClick = onApprove,
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(Verde.copy(alpha = 0.2f))
                ) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = "Aprovar",
                        tint = Verde
                    )
                }
            }
        }
    }
}

@Composable
fun AdminButton(
    icon: String,
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        modifier = modifier.height(80.dp),
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surface,
        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            MaterialTheme.colorScheme.outline
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = icon,
                style = MaterialTheme.typography.titleLarge
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f),
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
        }
    }
}

@Composable
fun PlayersListDialog(
    players: List<com.fieldmate.app.data.model.User>,
    onDismiss: () -> Unit,
    onRemovePlayer: (String) -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "JOGADORES DO TIME (${players.size})",
                style = MaterialTheme.typography.titleMedium
            )
        },
        text = {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(players) { player ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(CircleShape)
                                    .background(Verde.copy(alpha = 0.15f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = player.displayName.firstOrNull()?.toString()?.uppercase() ?: "?",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = Verde
                                )
                            }

                            Column {
                                Text(
                                    text = player.displayName,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                                Text(
                                    text = player.position?.displayName ?: "N/A",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                )
                            }
                        }

                        IconButton(
                            onClick = { onRemovePlayer(player.id) }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Remover",
                                tint = Vermelho
                            )
                        }
                    }
                    Divider()
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("FECHAR")
            }
        }
    )
}