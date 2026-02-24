/*
package com.fieldmate.app.presentation.game

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.fieldmate.app.presentation.components.FieldMateTopBar
import com.fieldmate.app.presentation.components.PlayerCard
import com.fieldmate.app.presentation.components.PrimaryButton

@Composable
fun AttendanceScreen(
    gameId: String,
    onNavigateToGame: () -> Unit,
    onNavigateBack: () -> Unit,
    viewModel: GameViewModel = hiltViewModel()
) {
    // Mock de jogadores - TODO: Carregar do time
    val players = remember {
        listOf(
            "Lucas Silva" to "GOL",
            "Rafael Costa" to "ZAG",
            "Bruno Lima" to "LAT",
            "Mateus Souza" to "VOL",
            "Diego Santos" to "MEI",
            "Felipe Rocha" to "ATA"
        )
    }

    var attendance by remember {
        mutableStateOf(players.associate { it.first to true })
    }

    LaunchedEffect(gameId) {
        viewModel.loadGame(gameId)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        FieldMateTopBar(
            title = "PRESENÇA",
            subtitle = "Confirme os jogadores",
            onBackClick = onNavigateBack
        )

        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Notificação
            item {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        MaterialTheme.colorScheme.outline
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(text = "📬", style = MaterialTheme.typography.bodyLarge)
                        Text(
                            text = "Notificação enviada para todos os jogadores",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                        )
                    }
                }
            }

            // Header da lista
            item {
                Text(
                    text = "CONFIRME A PRESENÇA MANUALMENTE",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }

            // Lista de jogadores
            items(players.withIndex().toList()) { (index, player) ->
                PlayerCard(
                    number = index + 1,
                    name = player.first,
                    position = player.second
                ) {
                    Switch(
                        checked = attendance[player.first] ?: false,
                        onCheckedChange = { checked ->
                            attendance = attendance + (player.first to checked)
                        },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = MaterialTheme.colorScheme.primary,
                            checkedTrackColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)
                        )
                    )
                }
            }

            item {
                Spacer(modifier = Modifier.height(80.dp))
            }
        }

        // Botão fixo no bottom
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shadowElevation = 8.dp
        ) {
            Box(
                modifier = Modifier
                    .background(MaterialTheme.colorScheme.background)
                    .padding(16.dp)
            ) {
                PrimaryButton(
                    text = "INICIAR JOGO →",
                    onClick = {
                        viewModel.updateAttendance(attendance)
                        onNavigateToGame()
                    }
                )
            }
        }
    }
}
*/
