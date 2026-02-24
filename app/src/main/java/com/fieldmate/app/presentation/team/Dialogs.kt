package com.fieldmate.app.presentation.team

import android.Manifest
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.hilt.navigation.compose.hiltViewModel
import com.fieldmate.app.data.model.Game
import com.fieldmate.app.data.model.GameStatus
import com.fieldmate.app.data.model.Team
import com.fieldmate.app.presentation.components.FieldMateTextField
import com.fieldmate.app.presentation.components.PrimaryButton
import com.fieldmate.app.util.CalendarHelper
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScheduleGameDialog(
    teamId: String,
    onDismiss: () -> Unit,
    onConfirm: (Game) -> Unit,
    teamViewModel: TeamViewModel = hiltViewModel()
) {
    var selectedDateMillis by remember { mutableLongStateOf(System.currentTimeMillis()) }
    var selectedTime by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var selectedOpponent by remember { mutableStateOf<Team?>(null) }
    var expandedTeams by remember { mutableStateOf(false) }
    var showDatePicker by remember { mutableStateOf(false) }
    var showTimePicker by remember { mutableStateOf(false) }
    var addToCalendar by remember { mutableStateOf(true) }

    val context = LocalContext.current
    val calendar = Calendar.getInstance()

    val allTeams by teamViewModel.allTeams.collectAsState()

    val calendarPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val readGranted = permissions[Manifest.permission.READ_CALENDAR] ?: false
        val writeGranted = permissions[Manifest.permission.WRITE_CALENDAR] ?: false

        if (readGranted && writeGranted) {
            Toast.makeText(context, "Permissões concedidas!", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(
                context,
                "Permissões negadas. Evento não será adicionado ao calendário.",
                Toast.LENGTH_LONG
            ).show()
            addToCalendar = false
        }
    }

    LaunchedEffect(Unit) {
        teamViewModel.loadAllTeams()
    }

    val formattedDate = remember(selectedDateMillis) {
        val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        sdf.format(Date(selectedDateMillis))
    }

    val datePickerState = rememberDatePickerState(
        initialSelectedDateMillis = selectedDateMillis
    )

    val timePickerState = rememberTimePickerState(
        initialHour = calendar.get(Calendar.HOUR_OF_DAY),
        initialMinute = calendar.get(Calendar.MINUTE),
        is24Hour = true
    )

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
                // Cabecalho
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "AGENDAR JOGO",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                    IconButton(onClick = onDismiss) {
                        Text(text = "✕", style = MaterialTheme.typography.titleMedium)
                    }
                }

                // Campo de data
                OutlinedTextField(
                    value = formattedDate,
                    onValueChange = { },
                    label = { Text("Data") },
                    placeholder = { Text("Selecione a data") },
                    readOnly = true,
                    trailingIcon = {
                        IconButton(onClick = { showDatePicker = true }) {
                            Icon(
                                imageVector = Icons.Default.CalendarToday,
                                contentDescription = "Selecionar data",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outline
                    )
                )

                // Campo de horario
                OutlinedTextField(
                    value = selectedTime,
                    onValueChange = { },
                    label = { Text("Horário") },
                    placeholder = { Text("Selecione o horário") },
                    readOnly = true,
                    trailingIcon = {
                        IconButton(onClick = { showTimePicker = true }) {
                            Icon(
                                imageVector = Icons.Default.Schedule,
                                contentDescription = "Selecionar horário",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outline
                    )
                )

                // Campo de local
                FieldMateTextField(
                    value = location,
                    onValueChange = { location = it },
                    placeholder = "Local do jogo"
                )

                // Dropdown de adversário
                ExposedDropdownMenuBox(
                    expanded = expandedTeams,
                    onExpandedChange = { expandedTeams = !expandedTeams }
                ) {
                    OutlinedTextField(
                        value = selectedOpponent?.name ?: "",
                        onValueChange = { },
                        label = { Text("Adversário") },
                        placeholder = { Text("Selecione o time adversário") },
                        readOnly = true,
                        trailingIcon = {
                            Icon(
                                imageVector = Icons.Default.ArrowDropDown,
                                contentDescription = "Expandir",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = MaterialTheme.colorScheme.primary,
                            unfocusedBorderColor = MaterialTheme.colorScheme.outline
                        )
                    )

                    ExposedDropdownMenu(
                        expanded = expandedTeams,
                        onDismissRequest = { expandedTeams = false },
                        modifier = Modifier
                            .background(MaterialTheme.colorScheme.surface)
                            .heightIn(max = 300.dp)
                    ) {
                        if (allTeams.isEmpty()) {
                            DropdownMenuItem(
                                text = {
                                    Text(
                                        text = "Nenhum time disponível",
                                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                    )
                                },
                                onClick = { }
                            )
                        } else {
                            allTeams
                                .filter { it.id != teamId }
                                .forEach { team ->
                                    DropdownMenuItem(
                                        text = {
                                            Row(
                                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                Text(text = "⚽")
                                                Column {
                                                    Text(
                                                        text = team.name,
                                                        style = MaterialTheme.typography.bodyLarge
                                                    )
                                                    Text(
                                                        text = "${team.playerIds.size} jogadores",
                                                        style = MaterialTheme.typography.bodySmall,
                                                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                                    )
                                                }
                                            }
                                        },
                                        onClick = {
                                            selectedOpponent = team
                                            expandedTeams = false
                                        }
                                    )
                                }
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Checkbox(
                        checked = addToCalendar,
                        onCheckedChange = { checked ->
                            if (checked && !CalendarHelper.hasCalendarPermission(context)) {
                                calendarPermissionLauncher.launch(
                                    arrayOf(
                                        Manifest.permission.READ_CALENDAR,
                                        Manifest.permission.WRITE_CALENDAR
                                    )
                                )
                            }
                            addToCalendar = checked
                        }
                    )
                    Text(
                        text = "📅 Adicionar ao calendário",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                val isFormValid = selectedTime.isNotBlank() &&
                        location.isNotBlank() &&
                        selectedOpponent != null

                PrimaryButton(
                    text = "AGENDAR JOGO ✓",
                    onClick = {
                        selectedOpponent?.let { opponent ->
                            if (opponent.name.isNotBlank() && opponent.id.isNotBlank()) {
                                val dateTime = combineDateAndTime(selectedDateMillis, selectedTime)

                                val game = Game(
                                    teamId = teamId,
                                    opponentTeamId = opponent.id,
                                    opponentName = opponent.name,
                                    date = dateTime,
                                    location = location,
                                    status = GameStatus.SCHEDULED
                                )

                                if (addToCalendar && CalendarHelper.hasCalendarPermission(context)) {
                                    try {
                                        val eventId = CalendarHelper.addEventToCalendar(
                                            context = context,
                                            title = "⚽ ${opponent.name}",
                                            location = location,
                                            startMillis = dateTime,
                                            description = "Jogo agendado pelo FieldMate",
                                            durationMinutes = 120
                                        )

                                        if (eventId != null) {
                                            Toast.makeText(
                                                context,
                                                "✓ Jogo agendado e adicionado ao calendário!",
                                                Toast.LENGTH_LONG
                                            ).show()
                                        } else {
                                            Toast.makeText(
                                                context,
                                                "✓ Jogo agendado!",
                                                Toast.LENGTH_SHORT
                                            ).show()
                                        }
                                    } catch (e: Exception) {
                                        android.util.Log.e("ScheduleGame", "Erro ao adicionar ao calendário", e)
                                        Toast.makeText(
                                            context,
                                            "✓ Jogo agendado! (Erro ao adicionar ao calendário)",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    }
                                } else {
                                    Toast.makeText(
                                        context,
                                        "✓ Jogo agendado!",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }

                                onConfirm(game)
                            }
                        }
                    },
                    enabled = isFormValid
                )
            }
        }
    }

    if (showDatePicker) {
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        datePickerState.selectedDateMillis?.let { millis ->
                            selectedDateMillis = millis
                        }
                        showDatePicker = false
                    }
                ) {
                    Text("OK")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text("Cancelar")
                }
            }
        ) {
            DatePicker(
                state = datePickerState,
                title = {
                    Text(
                        text = "Selecione a data do jogo",
                        modifier = Modifier.padding(16.dp)
                    )
                }
            )
        }
    }

    if (showTimePicker) {
        TimePickerDialog(
            onDismissRequest = { showTimePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        selectedTime = String.format(
                            "%02d:%02d",
                            timePickerState.hour,
                            timePickerState.minute
                        )
                        showTimePicker = false
                    }
                ) {
                    Text("OK")
                }
            },
            dismissButton = {
                TextButton(onClick = { showTimePicker = false }) {
                    Text("Cancelar")
                }
            }
        ) {
            TimePicker(
                state = timePickerState,
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}

private fun combineDateAndTime(dateMillis: Long, time: String): Long {
    return try {
        val calendar = Calendar.getInstance()
        calendar.timeInMillis = dateMillis

        val timeParts = time.split(":")
        if (timeParts.size == 2) {
            calendar.set(Calendar.HOUR_OF_DAY, timeParts[0].toInt())
            calendar.set(Calendar.MINUTE, timeParts[1].toInt())
            calendar.set(Calendar.SECOND, 0)
            calendar.set(Calendar.MILLISECOND, 0)
        }

        calendar.timeInMillis
    } catch (e: Exception) {
        android.util.Log.e("ScheduleGame", "Erro ao combinar data e hora", e)
        dateMillis
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimePickerDialog(
    onDismissRequest: () -> Unit,
    confirmButton: @Composable () -> Unit,
    dismissButton: @Composable () -> Unit,
    content: @Composable () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismissRequest,
        confirmButton = confirmButton,
        dismissButton = dismissButton,
        text = content
    )
}