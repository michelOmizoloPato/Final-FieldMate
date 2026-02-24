// presentation/team/TeamDetailScreen.kt
package com.fieldmate.app.presentation.team

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import com.fieldmate.app.data.model.User
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.fieldmate.app.data.model.Team
import com.fieldmate.app.presentation.auth.AuthViewModel
import com.fieldmate.app.presentation.calendar.GoogleCalendarViewModel
import com.fieldmate.app.presentation.calendar.SignInState
import com.fieldmate.app.presentation.calendar.CreateEventState
import com.fieldmate.app.presentation.theme.Amarelo
import com.fieldmate.app.presentation.theme.Verde
import com.fieldmate.app.presentation.theme.Vermelho

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TeamDetailScreen(
    teamId: String,
    onNavigateBack: () -> Unit,
    teamViewModel: TeamViewModel = hiltViewModel(),
    authViewModel: AuthViewModel = hiltViewModel(),
    googleCalendarViewModel: GoogleCalendarViewModel = hiltViewModel()
) {
    // Estados
    val teamState by teamViewModel.teamState.collectAsState()
    val currentUser by authViewModel.currentUser.collectAsState()
    val signInState by googleCalendarViewModel.signInState.collectAsState()
    val createEventState by googleCalendarViewModel.createEventState.collectAsState()
    val teamPlayers by teamViewModel.teamPlayers.collectAsState()

    var showLeaveDialog by remember { mutableStateOf(false) }
    var showCancelRequestDialog by remember { mutableStateOf(false) }
    var showCalendarDialog by remember { mutableStateOf(false) }
    var showSuccessSnackbar by remember { mutableStateOf(false) }
    var successMessage by remember { mutableStateOf("") }

    // Launcher para Google Sign-In
    val signInLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        googleCalendarViewModel.handleSignInResult(result.data)
    }

    // Carregar time
    LaunchedEffect(teamId) {
        teamViewModel.loadTeam(teamId)
        teamViewModel.loadTeamPlayers(teamId)
    }

    // Observar estado de login do Google
    LaunchedEffect(signInState) {
        when (signInState) {
            is SignInState.Error -> {
                successMessage = (signInState as SignInState.Error).message
                showSuccessSnackbar = true
            }
            else -> {}
        }
    }

    // Observar criação de evento
    LaunchedEffect(createEventState) {
        when (val state = createEventState) {
            is CreateEventState.Success -> {
                successMessage = "✅ Evento(s) adicionado(s) ao Google Calendar!"
                showSuccessSnackbar = true
                showCalendarDialog = false
                googleCalendarViewModel.resetCreateEventState()
            }
            is CreateEventState.Error -> {
                successMessage = "❌ ${state.message}"
                showSuccessSnackbar = true
                googleCalendarViewModel.resetCreateEventState()
            }
            else -> {}
        }
    }

    Scaffold(
        topBar = {
            TeamDetailTopBar(
                teamName = (teamState as? TeamState.Success)?.team?.name ?: "Carregando...",
                onNavigateBack = onNavigateBack
            )
        },
        snackbarHost = {
            if (showSuccessSnackbar) {
                Snackbar(
                    modifier = Modifier.padding(16.dp),
                    action = {
                        TextButton(onClick = { showSuccessSnackbar = false }) {
                            Text("OK")
                        }
                    }
                ) {
                    Text(successMessage)
                }
            }
        }
    ) { paddingValues ->
        when (val state = teamState) {
            is TeamState.Success -> {
                val team = state.team
                val isUserInTeam = currentUser?.let { team.playerIds.contains(it.id) } ?: false
                val hasPendingRequest = currentUser?.let { team.pendingRequests.contains(it.id) } ?: false

                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentPadding = PaddingValues(20.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Header do Time
                    item {
                        TeamHeader(team = team)
                    }

                    // Informações do Time
                    item {
                        TeamInfoCard(team = team)
                    }

                    // Botão Google Calendar
                    item {
                        if (isUserInTeam) {  // ADICIONE ESTA CONDIÇÃO
                            GoogleCalendarButton(
                                signInState = signInState,
                                isUserInTeam = isUserInTeam,
                                onClick = {
                                    when (signInState) {
                                        is SignInState.SignedOut -> {
                                            val intent = googleCalendarViewModel.getSignInIntent()
                                            signInLauncher.launch(intent)
                                        }
                                        is SignInState.SignedIn -> {
                                            showCalendarDialog = true
                                        }
                                        else -> {}
                                    }
                                }
                            )
                        } else {
                            // Mostrar card explicativo para não-membros
                            GoogleCalendarLockedCard(
                                hasPendingRequest = hasPendingRequest
                            )
                        }
                    }

                    // Ações do Usuário
                    item {
                        UserActionsCard(
                            isUserInTeam = isUserInTeam,
                            hasPendingRequest = hasPendingRequest,
                            onJoinClick = {
                                currentUser?.let { user ->
                                    teamViewModel.requestToJoinTeam(teamId, user.id)
                                }
                            },
                            onLeaveClick = { showLeaveDialog = true },
                            onCancelRequestClick = { showCancelRequestDialog = true }
                        )
                    }

                    // Lista de Jogadores
                    item {
                        Text(
                            text = "JOGADORES (${team.playerIds.size}/${team.maxPlayers})",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        )
                    }

                    items(teamPlayers) { player ->  // ✅ Use teamPlayers
                        PlayerListItemWithData(
                            player = player,
                            isCurrentUser = currentUser?.id == player.id
                        )
                    }

                    // Espaçamento final
                    item {
                        Spacer(modifier = Modifier.height(80.dp))
                    }
                }
            }

            is TeamState.Loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            is TeamState.Error -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(
                            text = state.message,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.error
                        )
                        Button(onClick = { teamViewModel.loadTeam(teamId) }) {
                            Text("Tentar Novamente")
                        }
                    }
                }
            }

            is TeamState.Idle -> {
            }
        }
    }

    // Dialog de confirmação para sair do time
    if (showLeaveDialog) {
        AlertDialog(
            onDismissRequest = { showLeaveDialog = false },
            title = { Text("Sair do Time") },
            text = { Text("Tem certeza que deseja sair deste time?") },
            confirmButton = {
                Button(
                    onClick = {
                        currentUser?.let { user ->
                            teamViewModel.leaveTeam(teamId, user.id)
                        }
                        showLeaveDialog = false
                        onNavigateBack()
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Vermelho
                    )
                ) {
                    Text("Sair")
                }
            },
            dismissButton = {
                TextButton(onClick = { showLeaveDialog = false }) {
                    Text("Cancelar")
                }
            }
        )
    }

    // Dialog de confirmação para cancelar solicitação
    if (showCancelRequestDialog) {
        AlertDialog(
            onDismissRequest = { showCancelRequestDialog = false },
            title = { Text("Cancelar Solicitação") },
            text = { Text("Deseja cancelar sua solicitação para entrar neste time?") },
            confirmButton = {
                Button(
                    onClick = {
                        currentUser?.let { user ->
                            teamViewModel.cancelJoinRequest(teamId, user.id)
                        }
                        showCancelRequestDialog = false
                    }
                ) {
                    Text("Cancelar Solicitação")
                }
            },
            dismissButton = {
                TextButton(onClick = { showCancelRequestDialog = false }) {
                    Text("Voltar")
                }
            }
        )
    }

    // Dialog do Google Calendar
    if (showCalendarDialog && teamState is TeamState.Success) {
        val team = (teamState as TeamState.Success).team
        GoogleCalendarEventDialog(
            team = team,
            signInState = signInState,
            onDismiss = { showCalendarDialog = false },
            onSignOut = {
                googleCalendarViewModel.signOut()
                showCalendarDialog = false
            },
            onConfirm = { recurring, weeks, inviteTeam ->
                googleCalendarViewModel.createGameEvent(
                    title = "⚽ ${team.name}",
                    description = team.description,
                    location = team.location,
                    gameDay = team.gameDay,
                    gameTime = team.gameTime,
                    createRecurring = recurring,
                    numberOfWeeks = weeks,
                    attendees = emptyList()
                )
            },
            isLoading = createEventState is CreateEventState.Loading
        )
    }
}

@Composable
fun GoogleCalendarLockedCard(
    hasPendingRequest: Boolean
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Ícone de cadeado
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .background(
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Lock,
                    contentDescription = null,
                    modifier = Modifier.size(32.dp),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Título
            Text(
                text = "Google Calendar",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            // Mensagem
            Text(
                text = if (hasPendingRequest) {
                    "Você poderá adicionar jogos ao calendário após ser aceito no time"
                } else {
                    "Apenas membros do time podem adicionar jogos ao calendário"
                },
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f),
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )

            // Badge informativo
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = Amarelo.copy(alpha = 0.15f)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Info,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp),
                        tint = Amarelo
                    )
                    Text(
                        text = if (hasPendingRequest)
                            "Solicitação pendente"
                        else
                            "Solicite entrada no time",
                        style = MaterialTheme.typography.bodySmall,
                        color = Amarelo,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TeamDetailTopBar(
    teamName: String,
    onNavigateBack: () -> Unit
) {
    TopAppBar(
        title = {
            Text(
                text = teamName,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
        },
        navigationIcon = {
            IconButton(onClick = onNavigateBack) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Voltar"
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.surface,
            titleContentColor = MaterialTheme.colorScheme.onSurface
        )
    )
}

@Composable
fun PlayerListItemWithData(
    player: User,
    isCurrentUser: Boolean
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        color = if (isCurrentUser)
            MaterialTheme.colorScheme.primaryContainer
        else
            MaterialTheme.colorScheme.surface,
        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Avatar com inicial do nome
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(
                        if (isCurrentUser)
                            MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
                        else
                            MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = player.displayName.firstOrNull()?.uppercase() ?: "?",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                // Apelido em destaque
                Text(
                    text = player.nickname ?: player.displayName,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Bold
                )

                // Nome completo
                if (player.nickname != null && player.nickname != player.displayName) {
                    Text(
                        text = player.displayName,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                    )
                }

                // Idade e posição
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (player.age != null) {
                        Text(
                            text = "${player.age} anos",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        )
                        Text(
                            text = "•",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
                        )
                    }

                    player.position?.let { pos ->
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = Amarelo.copy(alpha = 0.15f)
                        ) {
                            Text(
                                text = pos.name,
                                style = MaterialTheme.typography.labelSmall,
                                color = Amarelo,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }
                }
            }
            }
        }
    }


@Composable
fun TeamHeader(team: Team) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Amarelo.copy(alpha = 0.1f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .background(
                        color = Amarelo.copy(alpha = 0.2f),
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "⚽",
                    style = MaterialTheme.typography.displayMedium
                )
            }

            Text(
                text = team.name,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            if (team.description.isNotBlank()) {
                Text(
                    text = team.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )
            }
        }
    }
}

@Composable
fun TeamInfoCard(team: Team) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "INFORMAÇÕES",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )

            TeamInfoRow(
                icon = Icons.Default.CalendarToday,
                label = "Dia do Jogo",
                value = team.gameDay
            )

            TeamInfoRow(
                icon = Icons.Default.Schedule,
                label = "Horário",
                value = team.gameTime
            )

            TeamInfoRow(
                icon = Icons.Default.LocationOn,
                label = "Local",
                value = team.location
            )

            TeamInfoRow(
                icon = Icons.Default.People,
                label = "Jogadores",
                value = "${team.playerIds.size}/${team.maxPlayers}"
            )

           /* if (team.monthlyFee > 0) {
                TeamInfoRow(
                    icon = Icons.Default.AttachMoney,
                    label = "Mensalidade",
                    value = "R$ ${String.format("%.2f", team.monthlyFee)}"
                )
            }*/
        }
    }
}

@Composable
fun TeamInfoRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    value: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(24.dp)
        )
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
fun GoogleCalendarButton(
    signInState: SignInState,
    isUserInTeam: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = when (signInState) {
                is SignInState.SignedIn -> Verde.copy(alpha = 0.1f)
                else -> MaterialTheme.colorScheme.surface
            }
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "📅",
                    style = MaterialTheme.typography.titleLarge
                )
                Text(
                    text = "Google Calendar",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }

            when (signInState) {
                is SignInState.SignedIn -> {
                    Text(
                        text = "Conectado: ${signInState.email}",
                        style = MaterialTheme.typography.bodySmall,
                        color = Verde
                    )
                }
                is SignInState.SignedOut -> {
                    Text(
                        text = "Adicione os jogos ao seu calendário",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                    )
                }
                is SignInState.Error -> {
                    Text(
                        text = signInState.message,
                        style = MaterialTheme.typography.bodySmall,
                        color = Vermelho
                    )
                }
                else -> {}
            }

            Button(
                onClick = onClick,
                modifier = Modifier.fillMaxWidth(),
                enabled = signInState !is SignInState.Idle,
                colors = ButtonDefaults.buttonColors(
                    containerColor = when (signInState) {
                        is SignInState.SignedIn -> Verde
                        else -> MaterialTheme.colorScheme.primary
                    }
                )
            ) {
                when (signInState) {
                    is SignInState.Idle -> {
                        CircularProgressIndicator(
                            modifier = Modifier.size(20.dp),
                            strokeWidth = 2.dp,
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                    is SignInState.SignedOut -> {
                        Icon(
                            imageVector = Icons.Default.Login,
                            contentDescription = null
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Conectar com Google")
                    }
                    is SignInState.SignedIn -> {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = null
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Adicionar ao Calendário")
                    }
                    is SignInState.Error -> {
                        Icon(
                            imageVector = Icons.Default.Refresh,
                            contentDescription = null
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Tentar Novamente")
                    }
                }
            }
        }
    }
}

@Composable
fun UserActionsCard(
    isUserInTeam: Boolean,
    hasPendingRequest: Boolean,
    onJoinClick: () -> Unit,
    onLeaveClick: () -> Unit,
    onCancelRequestClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            when {
                isUserInTeam -> {
                    Button(
                        onClick = onLeaveClick,
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Vermelho
                        )
                    ) {
                        Icon(Icons.Default.ExitToApp, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Sair do Time")
                    }
                }
                hasPendingRequest -> {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(8.dp),
                        color = Amarelo.copy(alpha = 0.1f)
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "⏳ Solicitação Pendente",
                                style = MaterialTheme.typography.titleSmall,
                                color = Amarelo
                            )
                            Text(
                                text = "Aguardando aprovação do administrador",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                    OutlinedButton(
                        onClick = onCancelRequestClick,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Cancelar Solicitação")
                    }
                }
                else -> {
                    Button(
                        onClick = onJoinClick,
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Verde
                        )
                    ) {
                        Icon(Icons.Default.PersonAdd, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Solicitar Entrada")
                    }
                }
            }
        }
    }
}

@Composable
fun PlayerListItem(
    playerId: String,
    isCurrentUser: Boolean
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        color = if (isCurrentUser)
            MaterialTheme.colorScheme.primaryContainer
        else
            MaterialTheme.colorScheme.surface,
        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "👤",
                    style = MaterialTheme.typography.titleMedium
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Jogador",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Medium
                )
                if (isCurrentUser) {
                    Text(
                        text = "Você",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
    }
}

@Composable
fun GoogleCalendarEventDialog(
    team: Team,
    signInState: SignInState,
    onDismiss: () -> Unit,
    onSignOut: () -> Unit,
    onConfirm: (recurring: Boolean, weeks: Int, inviteTeam: Boolean) -> Unit,
    isLoading: Boolean
) {
    var createRecurring by remember { mutableStateOf(false) }
    var numberOfWeeks by remember { mutableStateOf(4) }
    var inviteTeamMembers by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text("📅", style = MaterialTheme.typography.titleLarge)
                    Text("Google Calendar")
                }
                if (signInState is SignInState.SignedIn) {
                    IconButton(
                        onClick = onSignOut,
                        modifier = Modifier.size(24.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Logout,
                            contentDescription = "Desconectar",
                            tint = MaterialTheme.colorScheme.error
                        )
                    }
                }
            }
        },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                if (signInState is SignInState.SignedIn) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = Verde.copy(alpha = 0.1f)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = null,
                                tint = Verde,
                                modifier = Modifier.size(20.dp)
                            )
                            Column {
                                Text(
                                    text = "Conectado",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Verde
                                )
                                Text(
                                    text = signInState.email,
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }
                    }
                }

                Text(
                    text = "Adicionar jogos do ${team.name} ao seu Google Calendar",
                    style = MaterialTheme.typography.bodyMedium
                )

                Divider()

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            "Criar eventos recorrentes",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            "Adicionar múltiplas semanas",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        )
                    }
                    Switch(
                        checked = createRecurring,
                        onCheckedChange = { createRecurring = it }
                    )
                }

                AnimatedVisibility(visible = createRecurring) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = "Número de semanas: $numberOfWeeks",
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Medium
                        )
                        Slider(
                            value = numberOfWeeks.toFloat(),
                            onValueChange = { numberOfWeeks = it.toInt() },
                            valueRange = 1f..12f,
                            steps = 11
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("1 semana", style = MaterialTheme.typography.labelSmall)
                            Text("12 semanas", style = MaterialTheme.typography.labelSmall)
                        }
                    }
                }

                Divider()

                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "Preview do Evento:",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )

                        Divider()

                        Text(
                            text = "⚽ ${team.name}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )

                        if (team.description.isNotBlank()) {
                            Text(
                                text = team.description,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                            )
                        }

                        Spacer(modifier = Modifier.height(4.dp))

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.CalendarToday,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp),
                                tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                            )
                            Text(
                                text = team.gameDay,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Schedule,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp),
                                tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                            )
                            Text(
                                text = team.gameTime,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.LocationOn,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp),
                                tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                            )
                            Text(
                                text = team.location,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }

                        if (createRecurring) {
                            Spacer(modifier = Modifier.height(4.dp))
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text("🔄", style = MaterialTheme.typography.bodySmall)
                                    Text(
                                        text = "$numberOfWeeks eventos semanais",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.primary,
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = { onConfirm(createRecurring, numberOfWeeks, inviteTeamMembers) },
                enabled = !isLoading
            ) {
                if (isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        strokeWidth = 2.dp,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                }
                Text(if (isLoading) "Adicionando..." else "Adicionar")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar")
            }
        }
    )
}