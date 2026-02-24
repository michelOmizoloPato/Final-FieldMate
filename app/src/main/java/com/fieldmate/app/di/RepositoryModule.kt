package com.fieldmate.app.di

import com.fieldmate.app.data.repository.AuthRepositoryImpl
import com.fieldmate.app.data.repository.GameRepositoryImpl
import com.fieldmate.app.data.repository.PlayerRepositoryImpl
import com.fieldmate.app.data.repository.TeamRepositoryImpl
import com.fieldmate.app.domain.repository.AuthRepository
import com.fieldmate.app.domain.repository.GameRepository
import com.fieldmate.app.domain.repository.PlayerRepository
import com.fieldmate.app.domain.repository.TeamRepository
import com.google.firebase.firestore.FirebaseFirestore
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindAuthRepository(
        authRepositoryImpl: AuthRepositoryImpl
    ): AuthRepository

    @Binds
    @Singleton
    abstract fun bindTeamRepository(
        teamRepositoryImpl: TeamRepositoryImpl
    ): TeamRepository

    @Binds
    @Singleton
    abstract fun bindGameRepository(
        gameRepositoryImpl: GameRepositoryImpl
    ): GameRepository

    @Binds
    @Singleton
    abstract fun bindPlayerRepository(
        playerRepositoryImpl: PlayerRepositoryImpl
    ): PlayerRepository

}

