package com.fieldmate.app.data.repository;

import android.util.Log;
import com.fieldmate.app.data.model.Game;
import com.fieldmate.app.data.model.GameStatus;
import com.fieldmate.app.data.model.PlayerGameStats;
import com.fieldmate.app.domain.repository.GameRepository;
import com.fieldmate.app.util.Resource;
import com.google.firebase.firestore.FieldValue;
import com.google.firebase.firestore.FirebaseFirestore;
import kotlinx.coroutines.flow.Flow;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\"\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0006\u0010\t\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u000bJ\"\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00070\u00062\u0006\u0010\u000e\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\u000fJ\"\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00070\u00062\u0006\u0010\u000e\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\u000fJ(\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00120\u00070\u00062\u0006\u0010\u0013\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\u000fJ\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u00122\u0006\u0010\u0013\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\u000fJ6\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00070\u00062\u0006\u0010\u000e\u001a\u00020\b2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0096@\u00a2\u0006\u0002\u0010\u0019J\"\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00070\u00062\u0006\u0010\t\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u000bJ2\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00070\u00062\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dH\u0096@\u00a2\u0006\u0002\u0010\u001fJ6\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00070\u00062\u0006\u0010\u000e\u001a\u00020\b2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001d0\u0017H\u0096@\u00a2\u0006\u0002\u0010\u0019J6\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00070\u00062\u0006\u0010\u000e\u001a\u00020\b2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001d0\u0017H\u0096@\u00a2\u0006\u0002\u0010\u0019J2\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00070\u00062\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010%\u001a\u00020\b2\u0006\u0010&\u001a\u00020\'H\u0096@\u00a2\u0006\u0002\u0010(R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006)"}, d2 = {"Lcom/fieldmate/app/data/repository/GameRepositoryImpl;", "Lcom/fieldmate/app/domain/repository/GameRepository;", "firestore", "Lcom/google/firebase/firestore/FirebaseFirestore;", "(Lcom/google/firebase/firestore/FirebaseFirestore;)V", "createGame", "Lkotlinx/coroutines/flow/Flow;", "Lcom/fieldmate/app/util/Resource;", "", "game", "Lcom/fieldmate/app/data/model/Game;", "(Lcom/fieldmate/app/data/model/Game;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "finishGame", "", "gameId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGame", "getTeamGames", "", "teamId", "getUpcomingGamesByTeam", "updateAttendance", "attendance", "", "", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateGame", "updateGameScore", "homeScore", "", "awayScore", "(Ljava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updatePlayerGoals", "playerGoals", "updatePlayerRatings", "playerRatings", "updatePlayerStats", "playerId", "stats", "Lcom/fieldmate/app/data/model/PlayerGameStats;", "(Ljava/lang/String;Ljava/lang/String;Lcom/fieldmate/app/data/model/PlayerGameStats;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"})
public final class GameRepositoryImpl implements com.fieldmate.app.domain.repository.GameRepository {
    @org.jetbrains.annotations.NotNull
    private final com.google.firebase.firestore.FirebaseFirestore firestore = null;
    
    @javax.inject.Inject
    public GameRepositoryImpl(@org.jetbrains.annotations.NotNull
    com.google.firebase.firestore.FirebaseFirestore firestore) {
        super();
    }
    
    @java.lang.Override
    @org.jetbrains.annotations.Nullable
    public java.lang.Object createGame(@org.jetbrains.annotations.NotNull
    com.fieldmate.app.data.model.Game game, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlinx.coroutines.flow.Flow<? extends com.fieldmate.app.util.Resource<java.lang.String>>> $completion) {
        return null;
    }
    
    @java.lang.Override
    @org.jetbrains.annotations.Nullable
    public java.lang.Object getGame(@org.jetbrains.annotations.NotNull
    java.lang.String gameId, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlinx.coroutines.flow.Flow<? extends com.fieldmate.app.util.Resource<com.fieldmate.app.data.model.Game>>> $completion) {
        return null;
    }
    
    @java.lang.Override
    @org.jetbrains.annotations.Nullable
    public java.lang.Object getTeamGames(@org.jetbrains.annotations.NotNull
    java.lang.String teamId, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlinx.coroutines.flow.Flow<? extends com.fieldmate.app.util.Resource<java.util.List<com.fieldmate.app.data.model.Game>>>> $completion) {
        return null;
    }
    
    @java.lang.Override
    @org.jetbrains.annotations.Nullable
    public java.lang.Object updateGame(@org.jetbrains.annotations.NotNull
    com.fieldmate.app.data.model.Game game, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlinx.coroutines.flow.Flow<? extends com.fieldmate.app.util.Resource<kotlin.Unit>>> $completion) {
        return null;
    }
    
    @java.lang.Override
    @org.jetbrains.annotations.Nullable
    public java.lang.Object updatePlayerRatings(@org.jetbrains.annotations.NotNull
    java.lang.String gameId, @org.jetbrains.annotations.NotNull
    java.util.Map<java.lang.String, java.lang.Integer> playerRatings, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlinx.coroutines.flow.Flow<? extends com.fieldmate.app.util.Resource<kotlin.Unit>>> $completion) {
        return null;
    }
    
    @java.lang.Override
    @org.jetbrains.annotations.Nullable
    public java.lang.Object updateGameScore(@org.jetbrains.annotations.NotNull
    java.lang.String gameId, int homeScore, int awayScore, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlinx.coroutines.flow.Flow<? extends com.fieldmate.app.util.Resource<kotlin.Unit>>> $completion) {
        return null;
    }
    
    @java.lang.Override
    @org.jetbrains.annotations.Nullable
    public java.lang.Object updatePlayerStats(@org.jetbrains.annotations.NotNull
    java.lang.String gameId, @org.jetbrains.annotations.NotNull
    java.lang.String playerId, @org.jetbrains.annotations.NotNull
    com.fieldmate.app.data.model.PlayerGameStats stats, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlinx.coroutines.flow.Flow<? extends com.fieldmate.app.util.Resource<kotlin.Unit>>> $completion) {
        return null;
    }
    
    @java.lang.Override
    @org.jetbrains.annotations.Nullable
    public java.lang.Object getUpcomingGamesByTeam(@org.jetbrains.annotations.NotNull
    java.lang.String teamId, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.util.List<com.fieldmate.app.data.model.Game>> $completion) {
        return null;
    }
    
    @java.lang.Override
    @org.jetbrains.annotations.Nullable
    public java.lang.Object updateAttendance(@org.jetbrains.annotations.NotNull
    java.lang.String gameId, @org.jetbrains.annotations.NotNull
    java.util.Map<java.lang.String, java.lang.Boolean> attendance, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlinx.coroutines.flow.Flow<? extends com.fieldmate.app.util.Resource<kotlin.Unit>>> $completion) {
        return null;
    }
    
    @java.lang.Override
    @org.jetbrains.annotations.Nullable
    public java.lang.Object updatePlayerGoals(@org.jetbrains.annotations.NotNull
    java.lang.String gameId, @org.jetbrains.annotations.NotNull
    java.util.Map<java.lang.String, java.lang.Integer> playerGoals, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlinx.coroutines.flow.Flow<? extends com.fieldmate.app.util.Resource<kotlin.Unit>>> $completion) {
        return null;
    }
    
    @java.lang.Override
    @org.jetbrains.annotations.Nullable
    public java.lang.Object finishGame(@org.jetbrains.annotations.NotNull
    java.lang.String gameId, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlinx.coroutines.flow.Flow<? extends com.fieldmate.app.util.Resource<kotlin.Unit>>> $completion) {
        return null;
    }
}