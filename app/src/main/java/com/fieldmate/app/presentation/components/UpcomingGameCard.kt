package com.fieldmate.app.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.fieldmate.app.data.model.Game
import com.fieldmate.app.presentation.theme.Verde
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun UpcomingGameCard(
    game: Game,
    currentTeamId: String,
    onClick: () -> Unit
) {
    val isHome = game.teamId == currentTeamId
    val opponentName = game.opponentName

    // Formatar data e hora
    val dateFormat = SimpleDateFormat("EEE, dd/MM", Locale("pt", "BR"))
    val timeFormat = SimpleDateFormat("HH:mm", Locale.getDefault())
    val gameDate = Date(game.date)

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 2.dp
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Ícone de calendário
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(
                        color = Verde.copy(alpha = 0.15f),
                        shape = RoundedCornerShape(12.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "📅",
                    style = MaterialTheme.typography.titleLarge
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            // Informações do jogo
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = if (isHome) "vs $opponentName" else "@ $opponentName",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "${dateFormat.format(gameDate)}, ${timeFormat.format(gameDate)} · ${game.location}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )
            }

            // Seta
            Icon(
                imageVector = androidx.compose.material.icons.Icons.Default.ChevronRight,
                contentDescription = "Ver detalhes",
                tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
            )
        }
    }
}