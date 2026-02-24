package com.fieldmate.app.domain.repository;

import com.fieldmate.app.data.model.Game;
import com.fieldmate.app.data.model.Team;
import com.fieldmate.app.data.model.User;
import com.fieldmate.app.util.Resource;
import kotlinx.coroutines.flow.Flow;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\tJ*\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\tJ\"\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00040\u00032\u0006\u0010\r\u001a\u00020\u000eH\u00a6@\u00a2\u0006\u0002\u0010\u000fJ\"\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\u0011J \u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00130\u00040\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0014J\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0013H\u00a6@\u00a2\u0006\u0002\u0010\u0014J(\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00130\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\u0011J(\u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00130\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\u0011J\"\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\u0011J(\u0010\u001a\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00130\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\u0011J(\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00130\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\u0011J(\u0010\u001d\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00130\u00040\u00032\u0006\u0010\u000b\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\u0011J*\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\tJ*\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\tJ*\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\tJ*\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\tJ(\u0010\"\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00130\u00040\u00032\u0006\u0010#\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\u0011J\"\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\r\u001a\u00020\u000eH\u00a6@\u00a2\u0006\u0002\u0010\u000f\u00a8\u0006%"}, d2 = {"Lcom/fieldmate/app/domain/repository/TeamRepository;", "", "addPlayerToTeam", "Lkotlinx/coroutines/flow/Flow;", "Lcom/fieldmate/app/util/Resource;", "", "teamId", "", "playerId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "approveJoinRequest", "userId", "createTeam", "team", "Lcom/fieldmate/app/data/model/Team;", "(Lcom/fieldmate/app/data/model/Team;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteTeam", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllPublicTeams", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllTeams", "getAvailablePlayers", "Lcom/fieldmate/app/data/model/User;", "getPendingRequests", "getTeam", "getTeamPlayers", "getUpcomingGames", "Lcom/fieldmate/app/data/model/Game;", "getUserTeams", "invitePlayerToTeam", "rejectJoinRequest", "removePlayerFromTeam", "requestToJoinTeam", "searchTeams", "query", "updateTeam", "app_release"})
public abstract interface TeamRepository {
    
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object createTeam(@org.jetbrains.annotations.NotNull
    com.fieldmate.app.data.model.Team team, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlinx.coroutines.flow.Flow<? extends com.fieldmate.app.util.Resource<java.lang.String>>> $completion);
    
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object getTeam(@org.jetbrains.annotations.NotNull
    java.lang.String teamId, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlinx.coroutines.flow.Flow<? extends com.fieldmate.app.util.Resource<com.fieldmate.app.data.model.Team>>> $completion);
    
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object getUserTeams(@org.jetbrains.annotations.NotNull
    java.lang.String userId, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlinx.coroutines.flow.Flow<? extends com.fieldmate.app.util.Resource<java.util.List<com.fieldmate.app.data.model.Team>>>> $completion);
    
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object updateTeam(@org.jetbrains.annotations.NotNull
    com.fieldmate.app.data.model.Team team, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlinx.coroutines.flow.Flow<? extends com.fieldmate.app.util.Resource<kotlin.Unit>>> $completion);
    
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object deleteTeam(@org.jetbrains.annotations.NotNull
    java.lang.String teamId, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlinx.coroutines.flow.Flow<? extends com.fieldmate.app.util.Resource<kotlin.Unit>>> $completion);
    
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object addPlayerToTeam(@org.jetbrains.annotations.NotNull
    java.lang.String teamId, @org.jetbrains.annotations.NotNull
    java.lang.String playerId, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlinx.coroutines.flow.Flow<? extends com.fieldmate.app.util.Resource<kotlin.Unit>>> $completion);
    
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object removePlayerFromTeam(@org.jetbrains.annotations.NotNull
    java.lang.String teamId, @org.jetbrains.annotations.NotNull
    java.lang.String playerId, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlinx.coroutines.flow.Flow<? extends com.fieldmate.app.util.Resource<kotlin.Unit>>> $completion);
    
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object searchTeams(@org.jetbrains.annotations.NotNull
    java.lang.String query, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlinx.coroutines.flow.Flow<? extends com.fieldmate.app.util.Resource<java.util.List<com.fieldmate.app.data.model.Team>>>> $completion);
    
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object getAllPublicTeams(@org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlinx.coroutines.flow.Flow<? extends com.fieldmate.app.util.Resource<java.util.List<com.fieldmate.app.data.model.Team>>>> $completion);
    
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object requestToJoinTeam(@org.jetbrains.annotations.NotNull
    java.lang.String teamId, @org.jetbrains.annotations.NotNull
    java.lang.String userId, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlinx.coroutines.flow.Flow<? extends com.fieldmate.app.util.Resource<kotlin.Unit>>> $completion);
    
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object approveJoinRequest(@org.jetbrains.annotations.NotNull
    java.lang.String teamId, @org.jetbrains.annotations.NotNull
    java.lang.String userId, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlinx.coroutines.flow.Flow<? extends com.fieldmate.app.util.Resource<kotlin.Unit>>> $completion);
    
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object rejectJoinRequest(@org.jetbrains.annotations.NotNull
    java.lang.String teamId, @org.jetbrains.annotations.NotNull
    java.lang.String userId, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlinx.coroutines.flow.Flow<? extends com.fieldmate.app.util.Resource<kotlin.Unit>>> $completion);
    
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object getTeamPlayers(@org.jetbrains.annotations.NotNull
    java.lang.String teamId, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlinx.coroutines.flow.Flow<? extends com.fieldmate.app.util.Resource<java.util.List<com.fieldmate.app.data.model.User>>>> $completion);
    
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object getPendingRequests(@org.jetbrains.annotations.NotNull
    java.lang.String teamId, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlinx.coroutines.flow.Flow<? extends com.fieldmate.app.util.Resource<java.util.List<com.fieldmate.app.data.model.User>>>> $completion);
    
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object getAvailablePlayers(@org.jetbrains.annotations.NotNull
    java.lang.String teamId, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlinx.coroutines.flow.Flow<? extends com.fieldmate.app.util.Resource<java.util.List<com.fieldmate.app.data.model.User>>>> $completion);
    
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object invitePlayerToTeam(@org.jetbrains.annotations.NotNull
    java.lang.String teamId, @org.jetbrains.annotations.NotNull
    java.lang.String playerId, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlinx.coroutines.flow.Flow<? extends com.fieldmate.app.util.Resource<kotlin.Unit>>> $completion);
    
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object getUpcomingGames(@org.jetbrains.annotations.NotNull
    java.lang.String teamId, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlinx.coroutines.flow.Flow<? extends com.fieldmate.app.util.Resource<java.util.List<com.fieldmate.app.data.model.Game>>>> $completion);
    
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object getAllTeams(@org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.util.List<com.fieldmate.app.data.model.Team>> $completion);
}