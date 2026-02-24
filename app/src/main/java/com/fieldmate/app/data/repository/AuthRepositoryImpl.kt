package com.fieldmate.app.data.repository

import com.fieldmate.app.data.model.User
import com.fieldmate.app.domain.repository.AuthRepository
import com.fieldmate.app.util.Resource
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.UserProfileChangeRequest
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val auth: FirebaseAuth,
    private val firestore: FirebaseFirestore
) : AuthRepository {

    override suspend fun signInWithEmail(email: String, password: String): Flow<Resource<User>> = flow {
        try {
            emit(Resource.Loading())

            val authResult = auth.signInWithEmailAndPassword(email, password).await()
            val firebaseUser = authResult.user ?: throw Exception("Usuário não encontrado")

            // Buscar dados do usuário no Firestore
            val userDoc = firestore.collection("users").document(firebaseUser.uid).get().await()

            val user = if (userDoc.exists()) {
                userDoc.toObject(User::class.java) ?: throw Exception("Erro ao carregar dados do usuário")
            } else {
                throw Exception("Dados do usuário não encontrados")
            }

            emit(Resource.Success(user))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Erro ao fazer login"))
        }
    }

    override suspend fun signUpWithEmail(
        email: String,
        password: String,
        name: String
    ): Flow<Resource<User>> = flow {
        try {
            emit(Resource.Loading())

            // Criar usuário no Firebase Auth
            val authResult = auth.createUserWithEmailAndPassword(email, password).await()
            val firebaseUser = authResult.user ?: throw Exception("Erro ao criar usuário")

            // Atualizar nome do usuário
            val profileUpdates = UserProfileChangeRequest.Builder()
                .setDisplayName(name)
                .build()
            firebaseUser.updateProfile(profileUpdates).await()

            // Criar documento do usuário no Firestore
            val newUser = User(
                id = firebaseUser.uid,
                email = email,
                displayName = name,
                photoUrl = null,
                position = null  // ← Importante: null para ir para tela de perfil
            )

            firestore.collection("users").document(firebaseUser.uid).set(newUser).await()

            emit(Resource.Success(newUser))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Erro ao criar conta"))
        }
    }
    override suspend fun signOut(): Flow<Resource<Unit>> = flow {
        try {
            emit(Resource.Loading())
            auth.signOut()
            emit(Resource.Success(Unit))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Erro ao fazer logout"))
        }
    }

    override fun getCurrentUser(): Flow<User?> = callbackFlow {
        val listener = FirebaseAuth.AuthStateListener { auth ->
            val firebaseUser = auth.currentUser
            if (firebaseUser != null) {
                firestore.collection("users")
                    .document(firebaseUser.uid)
                    .addSnapshotListener { snapshot, error ->
                        if (error != null) {
                            trySend(null)
                            return@addSnapshotListener
                        }
                        val user = snapshot?.toObject(User::class.java)
                        trySend(user)
                    }
            } else {
                trySend(null)
            }
        }

        auth.addAuthStateListener(listener)

        awaitClose {
            auth.removeAuthStateListener(listener)
        }
    }

    override suspend fun updateUserProfile(user: User): Flow<Resource<Unit>> = flow {
        try {
            emit(Resource.Loading())
            firestore.collection("users").document(user.id).set(user).await()
            emit(Resource.Success(Unit))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Erro ao atualizar perfil"))
        }
    }

    override suspend fun resetPassword(email: String): Flow<Resource<Unit>> = flow {
        try {
            emit(Resource.Loading())
            auth.sendPasswordResetEmail(email).await()
            emit(Resource.Success(Unit))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Erro ao enviar email de recuperação"))
        }
    }
}