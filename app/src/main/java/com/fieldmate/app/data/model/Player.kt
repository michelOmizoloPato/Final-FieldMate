package com.fieldmate.app.data.model

data class Player(
    val userId: String = "",
    val displayName: String = "",
    val name: String = "",
    val nickname: String = "",
    val position: PlayerPosition = PlayerPosition.ATA,
    val photoUrl: String? = null,
    val teamIds: List<String> = emptyList(),
    val number: Int? = null,
    val totalGoals: Int = 0
)

sealed class InvitePlayerState {
    object Initial : InvitePlayerState()
    object Loading : InvitePlayerState()
    object Success : InvitePlayerState()
    data class Error(val message: String) : InvitePlayerState()
}
