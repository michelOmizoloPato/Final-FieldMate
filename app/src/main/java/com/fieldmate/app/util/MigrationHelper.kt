package com.fieldmate.app.util

import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

object MigrationHelper {

    suspend fun migrateTeams(firestore: FirebaseFirestore) {
        try {
            val teamsSnapshot = firestore.collection("teams").get().await()

            for (document in teamsSnapshot.documents) {
                val updates = mutableMapOf<String, Any>()

                // Adicionar campos faltantes se não existirem
                if (!document.contains("description")) {
                    updates["description"] = ""
                }
                if (!document.contains("isPublic")) {
                    updates["isPublic"] = true
                }
                if (!document.contains("maxPlayers")) {
                    updates["maxPlayers"] = 20
                }
                if (!document.contains("pendingRequests")) {
                    updates["pendingRequests"] = emptyList<String>()
                }

                // Atualizar documento se houver campos para adicionar
                if (updates.isNotEmpty()) {
                    document.reference.update(updates).await()
                    println("Time ${document.id} atualizado com sucesso")
                }
            }

            println("Migração concluída!")
        } catch (e: Exception) {
            println("Erro na migração: ${e.message}")
        }
    }
}