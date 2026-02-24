package com.fieldmate.app.presentation.team

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.hilt.navigation.compose.hiltViewModel
import com.fieldmate.app.data.model.Team
import com.fieldmate.app.presentation.auth.AuthViewModel
import com.fieldmate.app.presentation.components.FieldMateTextField
import com.fieldmate.app.presentation.components.PrimaryButton

@Composable
fun CreateTeamDialog(
    onDismiss: () -> Unit,
    onSuccess: (String) -> Unit,
    authViewModel: AuthViewModel = hiltViewModel(),
    teamViewModel: TeamViewModel = hiltViewModel()
) {
    var teamName by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var gameDay by remember { mutableStateOf("") }
    var gameTime by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var city by remember { mutableStateOf("") }
    var maxPlayers by remember { mutableStateOf("20") }
    var showError by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf("") }

    val currentUser by authViewModel.currentUser.collectAsState()
    val createTeamState by teamViewModel.createTeamState.collectAsState()

    LaunchedEffect(createTeamState) {
        when (createTeamState) {
            is CreateTeamState.Success -> {
                val teamId = (createTeamState as CreateTeamState.Success).teamId
                onSuccess(teamId)
                teamViewModel.resetCreateState()
            }
            is CreateTeamState.Error -> {
                errorMessage = (createTeamState as CreateTeamState.Error).message
                showError = true
            }
            else -> {}
        }
    }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.surfaceVariant
        ) {
            Column(
                modifier = Modifier
                    .padding(24.dp)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "CRIAR TIME",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                    IconButton(onClick = onDismiss) {
                        Text(
                            text = "✕",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        )
                    }
                }

                FieldMateTextField(
                    value = teamName,
                    onValueChange = {
                        teamName = it
                        showError = false
                    },
                    placeholder = "Nome do time"
                )

                FieldMateTextField(
                    value = description,
                    onValueChange = { description = it },
                    placeholder = "Descrição (opcional)"
                )

                FieldMateTextField(
                    value = gameDay,
                    onValueChange = { gameDay = it },
                    placeholder = "Dia dos jogos (ex: Sábados)"
                )

                FieldMateTextField(
                    value = gameTime,
                    onValueChange = { gameTime = it },
                    placeholder = "Horário (ex: 09:00)"
                )

                FieldMateTextField(
                    value = location,
                    onValueChange = { location = it },
                    placeholder = "Local dos jogos"
                )

                FieldMateTextField(
                    value = city,
                    onValueChange = { city = it },
                    placeholder = "Cidade"
                )

                FieldMateTextField(
                    value = maxPlayers,
                    onValueChange = { maxPlayers = it },
                    placeholder = "Máximo de jogadores",
                    keyboardType = androidx.compose.ui.text.input.KeyboardType.Number
                )

                if (showError) {
                    Text(
                        text = errorMessage,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.error
                    )
                }

                PrimaryButton(
                    text = if (createTeamState is CreateTeamState.Loading)
                        "CRIANDO..."
                    else
                        "CRIAR TIME ⚽",
                    onClick = {
                        when {
                            teamName.isBlank() -> {
                                errorMessage = "Digite o nome do time"
                                showError = true
                            }
                            gameDay.isBlank() -> {
                                errorMessage = "Digite o dia dos jogos"
                                showError = true
                            }
                            gameTime.isBlank() -> {
                                errorMessage = "Digite o horário"
                                showError = true
                            }
                            location.isBlank() -> {
                                errorMessage = "Digite o local"
                                showError = true
                            }
                            currentUser == null -> {
                                errorMessage = "Usuário não encontrado"
                                showError = true
                            }
                            else -> {
                                val team = Team(
                                    name = teamName,
                                    description = description.ifBlank { "" },
                                    adminId = currentUser!!.id,
                                    adminIds = listOf(currentUser!!.id),
                                    playerIds = listOf(currentUser!!.id),
                                    pendingRequests = emptyList(),
                                    gameDay = gameDay,
                                    gameTime = gameTime,
                                    location = location,
                                    city = city.ifBlank { null },
                                    maxPlayers = maxPlayers.toIntOrNull() ?: 20,
                                    visible = true,
                                    foundedYear = null,
                                    logo = null
                                )
                                teamViewModel.createTeam(team)
                            }
                        }
                    },
                    enabled = createTeamState !is CreateTeamState.Loading
                )
            }
        }
    }
}