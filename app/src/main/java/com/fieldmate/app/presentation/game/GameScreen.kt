// presentation/game/GameScreen.kt
package com.fieldmate.app.presentation.game

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.SportsSoccer
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.fieldmate.app.presentation.components.FieldMateTopBar
import com.fieldmate.app.presentation.theme.Verde
import com.fieldmate.app.presentation.theme.Vermelho

@Composable
fun GameScreen(
    gameId: String,
    onNavigateBack: () -> Unit,
    onNavigateToRating: () -> Unit = {},
    gameViewModel: GameViewModel = hiltViewModel()
) {
    val currentGame by gameViewModel.currentGame.collectAsState()
    val timerSeconds by gameViewModel.timerSeconds.collectAsState()
    val isTimerRunning by gameViewModel.isTimerRunning.collectAsState()
    val homeScore by gameViewModel.homeScore.collectAsState()
    val awayScore by gameViewModel.awayScore.collectAsState()
    val teamPlayers by gameViewModel.teamPlayers.collectAsState()
    val playerGoals by gameViewModel.playerGoals.collectAsState()
    val gameState by gameViewModel.gameState.collectAsState()

    LaunchedEffect(gameId) {
        gameViewModel.loadGame(gameId)
    }

    LaunchedEffect(gameState) {
        if (gameState is GameState.GameFinished) {
            onNavigateToRating()
        }
    }

    // Loading state
    if (gameState is GameState.Initial || currentGame == null) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                CircularProgressIndicator(color = Verde)
                Text(
                    text = "Carregando jogo...",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
        return
    }

    // Error state
    if (gameState is GameState.Error) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.padding(32.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Error,
                    contentDescription = null,
                    tint = Vermelho,
                    modifier = Modifier.size(64.dp)
                )
                Text(
                    text = "Erro ao carregar jogo",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = (gameState as GameState.Error).message,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                    textAlign = TextAlign.Center
                )
                Button(
                    onClick = onNavigateBack,
                    colors = ButtonDefaults.buttonColors(containerColor = Verde)
                ) {
                    Text("Voltar", color = Color.Black)
                }
            }
        }
        return
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
        ) {
            FieldMateTopBar(
                title = "JOGO AO VIVO",
                subtitle = currentGame?.opponentName ?: "Carregando...",
                onBackClick = onNavigateBack
            )

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .weight(1f),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Cronômetro
                item {
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = MaterialTheme.colorScheme.surface,
                        tonalElevation = 4.dp
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            Text(
                                text = "CRONÔMETRO",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                            )

                            Text(
                                text = formatTime(timerSeconds),
                                style = MaterialTheme.typography.displayLarge.copy(
                                    fontSize = 56.sp,
                                    fontWeight = FontWeight.Bold
                                ),
                                color = Verde
                            )

                            Row(
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Button(
                                    onClick = { gameViewModel.toggleTimer() },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = if (isTimerRunning) Verde.copy(alpha = 0.2f) else Verde
                                    ),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Icon(
                                        imageVector = if (isTimerRunning) Icons.Default.Pause else Icons.Default.PlayArrow,
                                        contentDescription = null
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(if (isTimerRunning) "PAUSAR" else "INICIAR")
                                }

                                OutlinedButton(
                                    onClick = { gameViewModel.resetTimer() },
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text("🔄 RESET", color = Vermelho)
                                }
                            }
                        }
                    }
                }

                // Placar
                item {
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = MaterialTheme.colorScheme.surface,
                        tonalElevation = 4.dp
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceEvenly,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                // Time da casa
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(
                                        text = "Leões",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                    )
                                    Text(
                                        text = homeScore.toString(),
                                        style = MaterialTheme.typography.displayLarge.copy(
                                            fontSize = 64.sp,
                                            fontWeight = FontWeight.Bold
                                        ),
                                        color = Verde
                                    )
                                }

                                Text(
                                    text = "VS",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                                )

                                // Time adversário
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(
                                        text = currentGame?.opponentName ?: "Adversário",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                    )
                                    Text(
                                        text = awayScore.toString(),
                                        style = MaterialTheme.typography.displayLarge.copy(
                                            fontSize = 64.sp,
                                            fontWeight = FontWeight.Bold
                                        ),
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        IconButton(
                                            onClick = { gameViewModel.removeAwayGoal() },
                                            modifier = Modifier
                                                .size(40.dp)
                                                .clip(CircleShape)
                                                .background(Vermelho.copy(alpha = 0.2f))
                                        ) {
                                            Text("-", fontSize = 24.sp, color = Vermelho)
                                        }
                                        IconButton(
                                            onClick = { gameViewModel.addAwayGoal() },
                                            modifier = Modifier
                                                .size(40.dp)
                                                .clip(CircleShape)
                                                .background(Verde.copy(alpha = 0.2f))
                                        ) {
                                            Text("+", fontSize = 24.sp, color = Verde)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                // Contabilizar Gols
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.SportsSoccer,
                            contentDescription = null,
                            tint = Verde
                        )
                        Text(
                            text = "CONTABILIZAR GOLS",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                // Lista de jogadores
                if (teamPlayers.isEmpty()) {
                    item {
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
                                CircularProgressIndicator(color = Verde)
                                Text(
                                    text = "Carregando jogadores...",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                )
                            }
                        }
                    }
                } else {
                    itemsIndexed(
                        items = teamPlayers,
                        key = { _, player -> player.userId }
                    ) { index, player ->
                        val goals = playerGoals[player.userId] ?: 0

                        PlayerGoalCard(
                            playerNumber = player.number ?: (index + 1),
                            playerName = player.nickname.ifEmpty { player.displayName },
                            playerPosition = player.position.name,
                            goals = goals,
                            onAddGoal = {
                                gameViewModel.updatePlayerGoals(player.userId, goals + 1)
                                gameViewModel.addHomeGoal()
                            },
                            onRemoveGoal = {
                                if (goals > 0) {
                                    gameViewModel.updatePlayerGoals(player.userId, goals - 1)
                                    gameViewModel.removeHomeGoal()
                                }
                            }
                        )
                    }
                }

                item {
                    Spacer(modifier = Modifier.height(100.dp))
                }
            }
        }

        // Botão de encerrar jogo
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            contentAlignment = Alignment.BottomCenter
        ) {
            Button(
                onClick = {
                    gameViewModel.finishGame()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Verde
                ),
                shape = RoundedCornerShape(16.dp),
                enabled = gameState !is GameState.GameFinished
            ) {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = null,
                    tint = Color.Black
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (gameState is GameState.GameFinished) "FINALIZANDO..." else "ENCERRAR JOGO",
                    color = Color.Black,
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
}

@Composable
fun PlayerGoalCard(
    playerNumber: Int,
    playerName: String,
    playerPosition: String,
    goals: Int,
    onAddGoal: () -> Unit,
    onRemoveGoal: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 2.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Número e info do jogador
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(Verde.copy(alpha = 0.15f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = playerNumber.toString(),
                        style = MaterialTheme.typography.titleMedium,
                        color = Verde,
                        fontWeight = FontWeight.Bold
                    )
                }

                Column {
                    Text(
                        text = playerName,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = playerPosition,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )
                }
            }

            // Controles de gols
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onRemoveGoal,
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(Vermelho.copy(alpha = 0.2f))
                ) {
                    Text("-", fontSize = 24.sp, color = Vermelho, fontWeight = FontWeight.Bold)
                }

                Text(
                    text = goals.toString(),
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.widthIn(min = 32.dp)
                )

                IconButton(
                    onClick = onAddGoal,
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(Verde.copy(alpha = 0.2f))
                ) {
                    Text("+", fontSize = 24.sp, color = Verde, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

// Função auxiliar para formatar tempo
private fun formatTime(seconds: Int): String {
    val minutes = seconds / 60
    val secs = seconds % 60
    return String.format("%02d:%02d", minutes, secs)
}