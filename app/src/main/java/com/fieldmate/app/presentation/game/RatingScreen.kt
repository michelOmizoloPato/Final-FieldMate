// presentation/game/RatingScreen.kt
package com.fieldmate.app.presentation.game

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.fieldmate.app.data.model.Player
import com.fieldmate.app.presentation.components.FieldMateTopBar
import com.fieldmate.app.presentation.theme.Verde
import com.fieldmate.app.presentation.theme.Vermelho

@Composable
fun RatingScreen(
    gameId: String,
    onNavigateBack: () -> Unit,
    gameViewModel: GameViewModel = hiltViewModel()
) {
    val teamPlayers by gameViewModel.teamPlayers.collectAsState()
    val currentGame by gameViewModel.currentGame.collectAsState()
    val playerRatings by gameViewModel.playerRatings.collectAsState() // ✅ OBSERVE AS AVALIAÇÕES

    LaunchedEffect(gameId) {
        if (gameViewModel.currentGame.value == null) {
            gameViewModel.loadGame(gameId)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        FieldMateTopBar(
            title = "AVALIAR JOGADORES",
            subtitle = currentGame?.opponentName ?: "",
            onBackClick = onNavigateBack
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .weight(1f),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = Verde.copy(alpha = 0.1f)
                    ),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            tint = Verde,
                            modifier = Modifier.size(32.dp)
                        )
                        Column {
                            Text(
                                text = "Avalie o desempenho",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "Dê uma nota de 1 a 10 para cada jogador",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                            )
                        }
                    }
                }
            }

            if (teamPlayers.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(32.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(color = Verde)
                    }
                }
            } else {
                itemsIndexed(
                    items = teamPlayers,
                    key = { _, player -> player.userId }
                ) { index, player ->
                    // ✅ USA O VALOR DO ESTADO OBSERVADO
                    val currentRating = playerRatings[player.userId] ?: 0

                    PlayerRatingCard(
                        player = player,
                        playerNumber = player.number ?: (index + 1),
                        currentRating = currentRating,
                        goals = gameViewModel.getPlayerGoals(player.userId),
                        onRatingChange = { rating ->
                            gameViewModel.updatePlayerRating(player.userId, rating)
                        }
                    )
                }
            }

            item {
                Spacer(modifier = Modifier.height(80.dp))
            }
        }

        // Botão de finalizar
        Surface(
            modifier = Modifier.fillMaxWidth(),
            tonalElevation = 8.dp,
            shadowElevation = 8.dp
        ) {
            Button(
                onClick = onNavigateBack,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Verde
                ),
                shape = RoundedCornerShape(16.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = null,
                    tint = Color.Black
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "CONCLUIR AVALIAÇÃO",
                    color = Color.Black,
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
}

@Composable
fun PlayerRatingCard(
    player: Player,
    playerNumber: Int,
    currentRating: Int,
    goals: Int,
    onRatingChange: (Int) -> Unit
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 2.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Header do jogador
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Número
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(Verde.copy(alpha = 0.15f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = playerNumber.toString(),
                        style = MaterialTheme.typography.titleLarge,
                        color = Verde,
                        fontWeight = FontWeight.Bold
                    )
                }

                // Info do jogador
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = player.nickname.ifEmpty { player.displayName },
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = player.position.name,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        )
                        if (goals > 0) {
                            Text(
                                text = "⚽ $goals gol${if (goals > 1) "s" else ""}",
                                style = MaterialTheme.typography.bodySmall,
                                color = Verde,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                // Nota atual
                if (currentRating > 0) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = when {
                            currentRating >= 8 -> Verde.copy(alpha = 0.2f)
                            currentRating >= 6 -> Color(0xFFFFA726).copy(alpha = 0.2f)
                            else -> Vermelho.copy(alpha = 0.2f)
                        }
                    ) {
                        Text(
                            text = currentRating.toString(),
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = when {
                                currentRating >= 8 -> Verde
                                currentRating >= 6 -> Color(0xFFFFA726)
                                else -> Vermelho
                            }
                        )
                    }
                }
            }

            // Estrelas de avaliação (1 a 10)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                (1..10).forEach { rating ->
                    IconButton(
                        onClick = {
                            onRatingChange(rating)
                        },
                        modifier = Modifier.size(36.dp)
                    ) {
                        Icon(
                            imageVector = if (rating <= currentRating) {
                                Icons.Default.Star
                            } else {
                                Icons.Default.StarBorder
                            },
                            contentDescription = "Nota $rating",
                            tint = if (rating <= currentRating) {
                                when {
                                    currentRating >= 8 -> Verde
                                    currentRating >= 6 -> Color(0xFFFFA726)
                                    else -> Vermelho
                                }
                            } else {
                                MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f)
                            },
                            modifier = Modifier.size(28.dp)
                        )
                    }
                }
            }

            // Labels de avaliação
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Ruim",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                )
                Text(
                    text = "Médio",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                )
                Text(
                    text = "Excelente",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                )
            }
        }
    }
}