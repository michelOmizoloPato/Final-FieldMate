package com.fieldmate.app.presentation.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.fieldmate.app.data.model.PlayerPosition
import com.fieldmate.app.presentation.components.FieldMateTextField
import com.fieldmate.app.presentation.components.FieldMateTopBar
import com.fieldmate.app.presentation.components.PrimaryButton
import com.fieldmate.app.presentation.profile.ProfileViewModel

@Composable
fun ProfileScreen(
    onNavigateToHome: () -> Unit,
    authViewModel: AuthViewModel = hiltViewModel(),
    profileViewModel: ProfileViewModel = hiltViewModel()
) {
    val currentUser by authViewModel.currentUser.collectAsState()
    val uiState by profileViewModel.uiState.collectAsState()

    LaunchedEffect(uiState.isSuccess) {
        if (uiState.isSuccess) {
            onNavigateToHome()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        FieldMateTopBar(
            title = "CRIAR PERFIL",
            subtitle = "Jogador"
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Avatar picker
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.surface)
                    .border(
                        width = 2.dp,
                        color = MaterialTheme.colorScheme.outline,
                        shape = CircleShape
                    )
                    .clickable { /* TODO: Image picker */ },
                contentAlignment = Alignment.Center
            ) {
                Text(text = "👤", style = MaterialTheme.typography.displayMedium)
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Nome completo
            Column {
                Text(
                    text = "NOME COMPLETO",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                    modifier = Modifier.padding(bottom = 6.dp)
                )
                FieldMateTextField(
                    value = uiState.name,
                    onValueChange = { profileViewModel.updateName(it) },
                    placeholder = "Seu nome"
                )
            }

            // Idade
            Column {
                Text(
                    text = "IDADE",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                    modifier = Modifier.padding(bottom = 6.dp)
                )
                FieldMateTextField(
                    value = uiState.age?.toString() ?: "",
                    onValueChange = { profileViewModel.updateAge(it) },
                    placeholder = "Ex: 22",
                    keyboardType = KeyboardType.Number
                )
            }

            // Apelido
            Column {
                Text(
                    text = "APELIDO",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                    modifier = Modifier.padding(bottom = 6.dp)
                )
                FieldMateTextField(
                    value = uiState.nickname,
                    onValueChange = { profileViewModel.updateNickname(it) },
                    placeholder = "Como te chamam no campo"
                )
            }

            // Posição - CORRIGIDO
            Column {
                Text(
                    text = "POSIÇÃO",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                    modifier = Modifier.padding(bottom = 6.dp)
                )

                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Primeira linha
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        PositionButton(
                            position = PlayerPosition.GOL,
                            isSelected = uiState.position == PlayerPosition.GOL,
                            onClick = { profileViewModel.updatePosition(PlayerPosition.GOL) },
                            modifier = Modifier.weight(1f)
                        )
                        PositionButton(
                            position = PlayerPosition.ZAG,
                            isSelected = uiState.position == PlayerPosition.ZAG,
                            onClick = { profileViewModel.updatePosition(PlayerPosition.ZAG) },
                            modifier = Modifier.weight(1f)
                        )
                        PositionButton(
                            position = PlayerPosition.LAT,
                            isSelected = uiState.position == PlayerPosition.LAT,
                            onClick = { profileViewModel.updatePosition(PlayerPosition.LAT) },
                            modifier = Modifier.weight(1f)
                        )
                    }

                    // Segunda linha
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        PositionButton(
                            position = PlayerPosition.VOL,
                            isSelected = uiState.position == PlayerPosition.VOL,
                            onClick = { profileViewModel.updatePosition(PlayerPosition.VOL) },
                            modifier = Modifier.weight(1f)
                        )
                        PositionButton(
                            position = PlayerPosition.MEI,
                            isSelected = uiState.position == PlayerPosition.MEI,
                            onClick = { profileViewModel.updatePosition(PlayerPosition.MEI) },
                            modifier = Modifier.weight(1f)
                        )
                        PositionButton(
                            position = PlayerPosition.ATA,
                            isSelected = uiState.position == PlayerPosition.ATA,
                            onClick = { profileViewModel.updatePosition(PlayerPosition.ATA) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            PrimaryButton(
                text = "CRIAR PERFIL",
                onClick = {
                    currentUser?.let { user ->
                        profileViewModel.saveProfile(
                            userId = user.id,
                            email = user.email,
                            photoUrl = user.photoUrl
                        )
                    }
                },
                enabled = uiState.name.isNotBlank() && uiState.nickname.isNotBlank()
            )
        }
    }
}

@Composable
fun PositionButton(
    position: PlayerPosition,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .height(48.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(
                if (isSelected)
                    MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)
                else
                    MaterialTheme.colorScheme.surface
            )
            .border(
                width = 1.dp,
                color = if (isSelected)
                    MaterialTheme.colorScheme.primary
                else
                    MaterialTheme.colorScheme.outline,
                shape = RoundedCornerShape(10.dp)
            )
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = position.name,
            style = MaterialTheme.typography.labelMedium,
            color = if (isSelected)
                MaterialTheme.colorScheme.primary
            else
                MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
        )
    }
}