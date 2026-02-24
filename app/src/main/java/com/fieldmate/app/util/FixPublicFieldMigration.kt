package com.fieldmate.app.util

import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

object FixPublicFieldMigration {

    suspend fun fixAllTeams(firestore: FirebaseFirestore) {
        try {
            println("🔧 Corrigindo campos public/isPublic → visible...")

            val teamsSnapshot = firestore.collection("teams").get().await()

            for (document in teamsSnapshot.documents) {
                val updates = mutableMapOf<String, Any>()

                // Converter public ou isPublic para visible
                when {
                    document.contains("public") -> {
                        val value = document.getBoolean("public") ?: true
                        updates["visible"] = value
                        document.reference.update("public", FieldValue.delete()).await()
                    }
                    document.contains("isPublic") -> {
                        val value = document.getBoolean("isPublic") ?: true
                        updates["visible"] = value
                        document.reference.update("isPublic", FieldValue.delete()).await()
                    }
                    !document.contains("visible") -> {
                        updates["visible"] = true
                    }
                }

                // Outros campos
                if (!document.contains("adminIds")) {
                    document.getString("adminId")?.let {
                        updates["adminIds"] = listOf(it)
                    }
                }

                if (!document.contains("pendingRequests")) {
                    updates["pendingRequests"] = emptyList<String>()
                }

                if (updates.isNotEmpty()) {
                    document.reference.update(updates).await()
                    println("✅ Time ${document.id} atualizado")
                }
            }

            println("🎉 Migração concluída!")
        } catch (e: Exception) {
            println("❌ Erro: ${e.message}")
        }
    }
}