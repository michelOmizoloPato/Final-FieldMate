package com.fieldmate.app.util

import com.google.firebase.Timestamp
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

object FixTimestampMigration {

    suspend fun fixAllTeams(firestore: FirebaseFirestore) {
        try {
            println("🔧 Iniciando correção de timestamps...")

            val teamsSnapshot = firestore.collection("teams").get().await()

            for (document in teamsSnapshot.documents) {
                val createdAt = document.get("createdAt")

                when (createdAt) {
                    is Timestamp -> {
                        // Converter Timestamp para Long
                        val longValue = createdAt.toDate().time
                        document.reference.update("createdAt", longValue).await()
                        println("✅ Time ${document.id}: Timestamp convertido para Long ($longValue)")
                    }
                    is Long -> {
                        println("✅ Time ${document.id}: Já está como Long")
                    }
                    null -> {
                        // Adicionar timestamp atual
                        val now = System.currentTimeMillis()
                        document.reference.update("createdAt", now).await()
                        println("✅ Time ${document.id}: createdAt adicionado ($now)")
                    }
                    else -> {
                        println("⚠️ Time ${document.id}: Tipo desconhecido: ${createdAt::class.simpleName}")
                    }
                }
            }

            println("🎉 Correção concluída!")
        } catch (e: Exception) {
            println("❌ Erro na correção: ${e.message}")
            e.printStackTrace()
        }
    }
}