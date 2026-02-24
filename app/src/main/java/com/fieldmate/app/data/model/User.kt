package com.fieldmate.app.data.model

import com.google.firebase.firestore.DocumentId

data class User(
    @DocumentId
    val id: String = "",
    val email: String = "",
    val displayName: String = "",
    val photoUrl: String? = null,
    val age: Int? = null,
    val nickname: String? = null,
    val position: PlayerPosition? = null,
    val teamIds: List<String> = emptyList(),
    val createdAt: Long = System.currentTimeMillis()
)

enum class PlayerPosition(val displayName: String) {
    GOL("Goleiro"),
    ZAG("Zagueiro"),
    LAT("Lateral"),
    VOL("Volante"),
    MEI("Meia"),
    ATA("Atacante")
}