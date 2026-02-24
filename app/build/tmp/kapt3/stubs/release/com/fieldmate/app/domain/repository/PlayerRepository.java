package com.fieldmate.app.domain.repository;

import com.fieldmate.app.data.model.Player;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u00a6@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u0004H\u00a6@\u00a2\u0006\u0002\u0010\u000bJ\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\r2\u0006\u0010\u000e\u001a\u00020\u0004H\u00a6@\u00a2\u0006\u0002\u0010\u000bJ$\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u00a6@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0011\u0010\b\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\u0012"}, d2 = {"Lcom/fieldmate/app/domain/repository/PlayerRepository;", "", "addPlayer", "Lkotlin/Result;", "", "player", "Lcom/fieldmate/app/data/model/Player;", "addPlayer-gIAlu-s", "(Lcom/fieldmate/app/data/model/Player;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPlayerById", "playerId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPlayersByTeam", "", "teamId", "updatePlayer", "", "updatePlayer-gIAlu-s", "app_release"})
public abstract interface PlayerRepository {
    
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object getPlayersByTeam(@org.jetbrains.annotations.NotNull
    java.lang.String teamId, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.util.List<com.fieldmate.app.data.model.Player>> $completion);
    
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object getPlayerById(@org.jetbrains.annotations.NotNull
    java.lang.String playerId, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super com.fieldmate.app.data.model.Player> $completion);
}