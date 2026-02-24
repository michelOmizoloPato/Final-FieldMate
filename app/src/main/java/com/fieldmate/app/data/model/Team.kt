package com.fieldmate.app.data.model

import com.google.firebase.firestore.DocumentId

data class Team(
    @DocumentId
    val id: String = "",
    val name: String = "",
    val logo: String? = null,
    val description: String = "",
    val adminId: String = "",
    val adminIds: List<String> = emptyList(),
    val playerIds: List<String> = emptyList(),
    val pendingRequests: List<String> = emptyList(),
    val gameDay: String = "",
    val gameTime: String = "",
    val location: String = "",
    val createdAt: Long? = null,
    val foundedYear: Int? = null,
    val city: String? = null,
    val visible: Boolean = true,  // ← RENOMEADO (era isPublic)
    val maxPlayers: Int = 20,
    val upcomingGames: List<String> = emptyList()
)