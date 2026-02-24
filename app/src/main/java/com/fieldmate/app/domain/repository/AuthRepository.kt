package com.fieldmate.app.domain.repository

import com.fieldmate.app.data.model.User
import com.fieldmate.app.util.Resource
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    suspend fun signInWithEmail(email: String, password: String): Flow<Resource<User>>
    suspend fun signUpWithEmail(email: String, password: String, name: String): Flow<Resource<User>>
    suspend fun signOut(): Flow<Resource<Unit>>
    fun getCurrentUser(): Flow<User?>
    suspend fun updateUserProfile(user: User): Flow<Resource<Unit>>
    suspend fun resetPassword(email: String): Flow<Resource<Unit>>
}