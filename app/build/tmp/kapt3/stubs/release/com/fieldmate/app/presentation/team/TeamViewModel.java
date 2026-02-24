package com.fieldmate.app.presentation.team;

import android.util.Log;
import androidx.lifecycle.ViewModel;
import com.fieldmate.app.data.model.Game;
import com.fieldmate.app.data.model.Team;
import com.fieldmate.app.data.model.User;
import com.fieldmate.app.domain.repository.TeamRepository;
import com.fieldmate.app.util.Resource;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.StateFlow;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u00102\u001a\u0002032\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u000205J\u0016\u00107\u001a\u0002032\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u000205J\u000e\u00108\u001a\u0002032\u0006\u00109\u001a\u00020\bJ\u0016\u0010:\u001a\u0002032\u0006\u00104\u001a\u0002052\u0006\u0010;\u001a\u000205J\u0016\u0010<\u001a\u0002032\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u000205J\u0006\u0010=\u001a\u000203J\u0006\u0010>\u001a\u000203J\u000e\u0010?\u001a\u0002032\u0006\u00104\u001a\u000205J\u000e\u0010@\u001a\u0002032\u0006\u00104\u001a\u000205J\u000e\u0010A\u001a\u0002032\u0006\u00104\u001a\u000205J\u000e\u0010B\u001a\u0002032\u0006\u00104\u001a\u000205J\u000e\u0010C\u001a\u0002032\u0006\u00104\u001a\u000205J\u000e\u0010D\u001a\u0002032\u0006\u00106\u001a\u000205J\u0016\u0010E\u001a\u0002032\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u000205J\u0016\u0010F\u001a\u0002032\u0006\u00104\u001a\u0002052\u0006\u0010;\u001a\u000205J\u0016\u0010G\u001a\u0002032\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u000205J\u0006\u0010H\u001a\u000203J\u0006\u0010I\u001a\u000203J\u0006\u0010J\u001a\u000203J\u000e\u0010K\u001a\u0002032\u0006\u0010L\u001a\u000205R\u001a\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u001b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00070\u001b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\f0\u001b\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001b\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001dR\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00100\u001b\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001dR\u001d\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00070\u001b\u00a2\u0006\b\n\u0000\u001a\u0004\b\'\u0010\u001dR\u0019\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u001b\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001dR\u001d\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00070\u001b\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001dR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00150\u001b\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001dR\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00170\u001b\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001dR\u001d\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00070\u001b\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001d\u00a8\u0006M"}, d2 = {"Lcom/fieldmate/app/presentation/team/TeamViewModel;", "Landroidx/lifecycle/ViewModel;", "teamRepository", "Lcom/fieldmate/app/domain/repository/TeamRepository;", "(Lcom/fieldmate/app/domain/repository/TeamRepository;)V", "_allTeams", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/fieldmate/app/data/model/Team;", "_availablePlayers", "Lcom/fieldmate/app/data/model/User;", "_createTeamState", "Lcom/fieldmate/app/presentation/team/CreateTeamState;", "_invitePlayerState", "Lcom/fieldmate/app/presentation/team/InvitePlayerState;", "_joinRequestState", "Lcom/fieldmate/app/presentation/team/JoinRequestState;", "_pendingRequests", "_selectedTeam", "_teamPlayers", "_teamState", "Lcom/fieldmate/app/presentation/team/TeamState;", "_teamsState", "Lcom/fieldmate/app/presentation/team/TeamsState;", "_upcomingGames", "Lcom/fieldmate/app/data/model/Game;", "allTeams", "Lkotlinx/coroutines/flow/StateFlow;", "getAllTeams", "()Lkotlinx/coroutines/flow/StateFlow;", "availablePlayers", "getAvailablePlayers", "createTeamState", "getCreateTeamState", "invitePlayerState", "getInvitePlayerState", "joinRequestState", "getJoinRequestState", "pendingRequests", "getPendingRequests", "selectedTeam", "getSelectedTeam", "teamPlayers", "getTeamPlayers", "teamState", "getTeamState", "teamsState", "getTeamsState", "upcomingGames", "getUpcomingGames", "approveJoinRequest", "", "teamId", "", "userId", "cancelJoinRequest", "createTeam", "team", "invitePlayer", "playerId", "leaveTeam", "loadAllPublicTeams", "loadAllTeams", "loadAvailablePlayers", "loadPendingRequests", "loadTeam", "loadTeamPlayers", "loadUpcomingGames", "loadUserTeams", "rejectJoinRequest", "removePlayerFromTeam", "requestToJoinTeam", "resetCreateState", "resetInviteState", "resetJoinRequestState", "searchTeams", "query", "app_release"})
@dagger.hilt.android.lifecycle.HiltViewModel
public final class TeamViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull
    private final com.fieldmate.app.domain.repository.TeamRepository teamRepository = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<com.fieldmate.app.presentation.team.TeamState> _teamState = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<com.fieldmate.app.presentation.team.TeamState> teamState = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<com.fieldmate.app.presentation.team.TeamsState> _teamsState = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<com.fieldmate.app.presentation.team.TeamsState> teamsState = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<com.fieldmate.app.data.model.Team> _selectedTeam = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<com.fieldmate.app.data.model.Team> selectedTeam = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<java.util.List<com.fieldmate.app.data.model.Team>> _allTeams = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.fieldmate.app.data.model.Team>> allTeams = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<com.fieldmate.app.presentation.team.CreateTeamState> _createTeamState = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<com.fieldmate.app.presentation.team.CreateTeamState> createTeamState = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<java.util.List<com.fieldmate.app.data.model.User>> _teamPlayers = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.fieldmate.app.data.model.User>> teamPlayers = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<java.util.List<com.fieldmate.app.data.model.User>> _pendingRequests = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.fieldmate.app.data.model.User>> pendingRequests = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<com.fieldmate.app.presentation.team.JoinRequestState> _joinRequestState = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<com.fieldmate.app.presentation.team.JoinRequestState> joinRequestState = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<java.util.List<com.fieldmate.app.data.model.Game>> _upcomingGames = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.fieldmate.app.data.model.Game>> upcomingGames = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<java.util.List<com.fieldmate.app.data.model.User>> _availablePlayers = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.fieldmate.app.data.model.User>> availablePlayers = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<com.fieldmate.app.presentation.team.InvitePlayerState> _invitePlayerState = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<com.fieldmate.app.presentation.team.InvitePlayerState> invitePlayerState = null;
    
    @javax.inject.Inject
    public TeamViewModel(@org.jetbrains.annotations.NotNull
    com.fieldmate.app.domain.repository.TeamRepository teamRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<com.fieldmate.app.presentation.team.TeamState> getTeamState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<com.fieldmate.app.presentation.team.TeamsState> getTeamsState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<com.fieldmate.app.data.model.Team> getSelectedTeam() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.fieldmate.app.data.model.Team>> getAllTeams() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<com.fieldmate.app.presentation.team.CreateTeamState> getCreateTeamState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.fieldmate.app.data.model.User>> getTeamPlayers() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.fieldmate.app.data.model.User>> getPendingRequests() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<com.fieldmate.app.presentation.team.JoinRequestState> getJoinRequestState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.fieldmate.app.data.model.Game>> getUpcomingGames() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.fieldmate.app.data.model.User>> getAvailablePlayers() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<com.fieldmate.app.presentation.team.InvitePlayerState> getInvitePlayerState() {
        return null;
    }
    
    public final void loadAllTeams() {
    }
    
    public final void loadUpcomingGames(@org.jetbrains.annotations.NotNull
    java.lang.String teamId) {
    }
    
    public final void loadUserTeams(@org.jetbrains.annotations.NotNull
    java.lang.String userId) {
    }
    
    public final void loadAllPublicTeams() {
    }
    
    public final void loadTeam(@org.jetbrains.annotations.NotNull
    java.lang.String teamId) {
    }
    
    public final void createTeam(@org.jetbrains.annotations.NotNull
    com.fieldmate.app.data.model.Team team) {
    }
    
    public final void searchTeams(@org.jetbrains.annotations.NotNull
    java.lang.String query) {
    }
    
    public final void requestToJoinTeam(@org.jetbrains.annotations.NotNull
    java.lang.String teamId, @org.jetbrains.annotations.NotNull
    java.lang.String userId) {
    }
    
    public final void cancelJoinRequest(@org.jetbrains.annotations.NotNull
    java.lang.String teamId, @org.jetbrains.annotations.NotNull
    java.lang.String userId) {
    }
    
    public final void leaveTeam(@org.jetbrains.annotations.NotNull
    java.lang.String teamId, @org.jetbrains.annotations.NotNull
    java.lang.String userId) {
    }
    
    public final void loadTeamPlayers(@org.jetbrains.annotations.NotNull
    java.lang.String teamId) {
    }
    
    public final void loadPendingRequests(@org.jetbrains.annotations.NotNull
    java.lang.String teamId) {
    }
    
    public final void approveJoinRequest(@org.jetbrains.annotations.NotNull
    java.lang.String teamId, @org.jetbrains.annotations.NotNull
    java.lang.String userId) {
    }
    
    public final void rejectJoinRequest(@org.jetbrains.annotations.NotNull
    java.lang.String teamId, @org.jetbrains.annotations.NotNull
    java.lang.String userId) {
    }
    
    public final void removePlayerFromTeam(@org.jetbrains.annotations.NotNull
    java.lang.String teamId, @org.jetbrains.annotations.NotNull
    java.lang.String playerId) {
    }
    
    public final void loadAvailablePlayers(@org.jetbrains.annotations.NotNull
    java.lang.String teamId) {
    }
    
    public final void invitePlayer(@org.jetbrains.annotations.NotNull
    java.lang.String teamId, @org.jetbrains.annotations.NotNull
    java.lang.String playerId) {
    }
    
    public final void resetCreateState() {
    }
    
    public final void resetInviteState() {
    }
    
    public final void resetJoinRequestState() {
    }
}