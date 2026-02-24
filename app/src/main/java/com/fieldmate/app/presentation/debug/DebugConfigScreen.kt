// Crie um arquivo de teste: DebugConfigScreen.kt
package com.fieldmate.app.presentation.debug

import android.content.pm.PackageManager
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.common.GoogleApiAvailability
import java.security.MessageDigest

@Composable
fun DebugConfigScreen() {
    val context = LocalContext.current

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item {
            Text(
                "🔧 Configuração do Google Calendar API",
                style = MaterialTheme.typography.headlineSmall
            )
            Divider(modifier = Modifier.padding(vertical = 8.dp))
        }

        // 1. Package Name
        item {
            ConfigItem(
                title = "📦 Package Name",
                value = context.packageName,
                isValid = context.packageName == "com.fieldmate.app"
            )
        }

        // 2. SHA-1
        item {
            val sha1 = try {
                val info = context.packageManager.getPackageInfo(
                    context.packageName,
                    PackageManager.GET_SIGNATURES
                )
                val signature = info.signatures[0]
                val md = MessageDigest.getInstance("SHA1")
                val digest = md.digest(signature.toByteArray())
                digest.joinToString(":") { "%02X".format(it) }
            } catch (e: Exception) {
                "Erro: ${e.message}"
            }

            ConfigItem(
                title = "🔑 SHA-1 Certificate",
                value = sha1,
                isValid = sha1.length > 50
            )
        }

        // 3. Google Play Services
        item {
            val googleApiAvailability = GoogleApiAvailability.getInstance()
            val resultCode = googleApiAvailability.isGooglePlayServicesAvailable(context)
            val isAvailable = resultCode == com.google.android.gms.common.ConnectionResult.SUCCESS

            ConfigItem(
                title = "🎮 Google Play Services",
                value = if (isAvailable) "Disponível" else "Não disponível",
                isValid = isAvailable
            )
        }

        // 4. Google Sign-In Status
        item {
            val account = GoogleSignIn.getLastSignedInAccount(context)

            ConfigItem(
                title = "👤 Google Sign-In",
                value = account?.email ?: "Não conectado",
                isValid = account != null
            )
        }

        // 5. Calendar Permission
        item {
            val account = GoogleSignIn.getLastSignedInAccount(context)
            val hasPermission = account?.let {
                GoogleSignIn.hasPermissions(
                    it,
                    com.google.android.gms.common.api.Scope(
                        com.google.api.services.calendar.CalendarScopes.CALENDAR
                    )
                )
            } ?: false

            ConfigItem(
                title = "📅 Calendar Permission",
                value = if (hasPermission) "Concedida" else "Não concedida",
                isValid = hasPermission
            )
        }

        item {
            Divider(modifier = Modifier.padding(vertical = 8.dp))
            Text(
                "ℹ️ Instruções:",
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                """
                1. Verifique se o Package Name está correto
                2. Copie o SHA-1 acima
                3. Cole no Google Cloud Console:
                   - APIs & Services > Credentials
                   - OAuth 2.0 Client IDs > Android
                4. Aguarde 5-10 minutos para propagar
                5. Teste o login novamente
                """.trimIndent(),
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

@Composable
fun ConfigItem(
    title: String,
    value: String,
    isValid: Boolean
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = if (isValid)
                MaterialTheme.colorScheme.primaryContainer
            else
                MaterialTheme.colorScheme.errorContainer
        )
    ) {
        Column(
            modifier = Modifier.padding(12.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelMedium
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}