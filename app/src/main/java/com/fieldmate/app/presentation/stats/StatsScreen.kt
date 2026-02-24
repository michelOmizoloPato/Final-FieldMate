package com.fieldmate.app.presentation.stats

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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.fieldmate.app.presentation.components.FieldMateTopBar
import com.fieldmate.app.presentation.theme.Amarelo
import com.fieldmate.app.presentation.theme.Verde

@Composable
fun StatsScreen(
    teamId: String,
    onNavigateBack: () -> Unit,
    viewModel: StatsViewModel = hiltViewModel()
) {
    // Mock de dados - TODO: Carregar dados reais
    val playerStats = remember {
        listOf(
            PlayerStats("Felipe Rocha", "ATA", 8, 10, 4),
            PlayerStats("Diego Santos", "MEI", 5, 10, 5),
            PlayerStats("André Melo", "ATA", 6, 9, 4),
            PlayerStats("Mateus Souza", "VOL", 3, 10, 4),
            PlayerStats("Bruno Lima", "LAT", 2, 9, 3),
            PlayerStats("Rafael Costa", "ZAG", 1, 10, 4),
            PlayerStats("Lucas Silva", "GOL", 0, 8, 5)
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        FieldMateTopBar(
            title = "ESTATÍSTICAS",
            subtitle = "Desempenho dos jogadores",
            onBackClick = onNavigateBack
        )

        Surface(
            modifier = Modifier.fillMaxSize(),
            shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp),
            color = MaterialTheme.colorScheme.surface,
            border = androidx.compose.foundation.BorderStroke(
                1.dp,
                MaterialTheme.colorScheme.outline
            )
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize()
            ) {
                // Header da tabela
                item {
                    StatsTableHeader()
                }

                // Linhas de dados
                items(playerStats) { stats ->
                    StatsTableRow(stats)
                }

                item {
                    Spacer(modifier = Modifier.height(80.dp))
                }
            }
        }
    }
}

@Composable
fun StatsTableHeader() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Verde.copy(alpha = 0.08f))
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.outline
            )
            .padding(horizontal = 14.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        StatsHeaderCell("Jogador", Modifier.weight(2f), TextAlign.Start)
        StatsHeaderCell("POS", Modifier.weight(1f))
        StatsHeaderCell("⚽", Modifier.weight(1f))
        StatsHeaderCell("JG", Modifier.weight(1f))
        StatsHeaderCell("★", Modifier.weight(1f))
    }
}

@Composable
fun StatsHeaderCell(
    text: String,
    modifier: Modifier = Modifier,
    textAlign: TextAlign = TextAlign.Center
) {
    Text(
        text = text,
        style = MaterialTheme.typography.labelMedium,
        color = Verde,
        modifier = modifier,
        textAlign = textAlign
    )
}

@Composable
fun StatsTableRow(stats: PlayerStats) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
            )
            .padding(horizontal = 14.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Nome e posição
        Column(modifier = Modifier.weight(2f)) {
            Text(
                text = stats.name,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = stats.position,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )
        }

        // Badge de posição
        Surface(
            modifier = Modifier.weight(1f),
            shape = RoundedCornerShape(6.dp),
            color = Verde.copy(alpha = 0.15f)
        ) {
            Text(
                text = stats.position,
                style = MaterialTheme.typography.labelMedium,
                color = Verde,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
            )
        }

        // Gols
        Text(
            text = stats.goals.toString(),
            style = MaterialTheme.typography.bodyLarge,
            color = Verde,
            modifier = Modifier.weight(1f),
            textAlign = TextAlign.Center
        )

        // Jogos
        Text(
            text = stats.games.toString(),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
            modifier = Modifier.weight(1f),
            textAlign = TextAlign.Center
        )

        // Rating (estrelas)
        Row(
            modifier = Modifier.weight(1f),
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = "★".repeat(stats.rating),
                style = MaterialTheme.typography.bodySmall,
                color = Amarelo
            )
        }
    }
}

data class PlayerStats(
    val name: String,
    val position: String,
    val goals: Int,
    val games: Int,
    val rating: Int
)
