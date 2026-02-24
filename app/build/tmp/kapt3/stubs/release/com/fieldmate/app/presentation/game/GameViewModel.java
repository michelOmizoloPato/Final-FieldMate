package com.fieldmate.app.presentation.game;

import android.util.Log;
import androidx.lifecycle.ViewModel;
import com.fieldmate.app.data.model.Game;
import com.fieldmate.app.data.model.GameStatus;
import com.fieldmate.app.data.model.Player;
import com.fieldmate.app.domain.repository.GameRepository;
import com.fieldmate.app.domain.repository.PlayerRepository;
import com.fieldmate.app.domain.repository.TeamRepository;
import com.fieldmate.app.util.Resource;
import com.google.firebase.firestore.FirebaseFirestore;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.StateFlow;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u001a\b\u0007\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0006\u00102\u001a\u000203J\u0006\u00104\u001a\u000203J\u000e\u00105\u001a\u0002032\u0006\u00106\u001a\u00020\u000fJ\u0006\u00107\u001a\u000203J\u000e\u0010)\u001a\u00020\r2\u0006\u00108\u001a\u00020\u0017J\u000e\u00109\u001a\u00020\r2\u0006\u00108\u001a\u00020\u0017J\u000e\u0010:\u001a\u0002032\u0006\u0010;\u001a\u00020\u0017J\u0010\u0010<\u001a\u0002032\u0006\u0010=\u001a\u00020\u0017H\u0002J\b\u0010>\u001a\u000203H\u0002J\u0006\u0010?\u001a\u000203J\u0006\u0010@\u001a\u000203J\u0006\u0010A\u001a\u000203J\b\u0010B\u001a\u000203H\u0002J\u0006\u0010C\u001a\u000203J\u001a\u0010D\u001a\u0002032\u0012\u0010E\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00140\u0016J\u0016\u0010F\u001a\u0002032\u0006\u00108\u001a\u00020\u00172\u0006\u0010G\u001a\u00020\rJ\u000e\u0010H\u001a\u000203H\u0082@\u00a2\u0006\u0002\u0010IJ\u0016\u0010J\u001a\u0002032\u0006\u00108\u001a\u00020\u00172\u0006\u0010K\u001a\u00020\rJ\b\u0010L\u001a\u000203H\u0002R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\r0\u00160\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\r0\u00160\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\u001e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0019\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u001e\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010 R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00110\u001e\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010 R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020\r0\u001e\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010 R\u0017\u0010\'\u001a\b\u0012\u0004\u0012\u00020\u00140\u001e\u00a2\u0006\b\n\u0000\u001a\u0004\b\'\u0010 R#\u0010(\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\r0\u00160\u001e\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010 R#\u0010*\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\r0\u00160\u001e\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010 R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u001e\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010 R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010/X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020\r0\u001e\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u0010 \u00a8\u0006M"}, d2 = {"Lcom/fieldmate/app/presentation/game/GameViewModel;", "Landroidx/lifecycle/ViewModel;", "gameRepository", "Lcom/fieldmate/app/domain/repository/GameRepository;", "playerRepository", "Lcom/fieldmate/app/domain/repository/PlayerRepository;", "teamRepository", "Lcom/fieldmate/app/domain/repository/TeamRepository;", "firestore", "Lcom/google/firebase/firestore/FirebaseFirestore;", "(Lcom/fieldmate/app/domain/repository/GameRepository;Lcom/fieldmate/app/domain/repository/PlayerRepository;Lcom/fieldmate/app/domain/repository/TeamRepository;Lcom/google/firebase/firestore/FirebaseFirestore;)V", "_awayScore", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "_currentGame", "Lcom/fieldmate/app/data/model/Game;", "_gameState", "Lcom/fieldmate/app/presentation/game/GameState;", "_homeScore", "_isTimerRunning", "", "_playerGoals", "", "", "_playerRatings", "_teamPlayers", "", "Lcom/fieldmate/app/data/model/Player;", "_timerSeconds", "awayScore", "Lkotlinx/coroutines/flow/StateFlow;", "getAwayScore", "()Lkotlinx/coroutines/flow/StateFlow;", "currentGame", "getCurrentGame", "gameState", "getGameState", "homeScore", "getHomeScore", "isTimerRunning", "playerGoals", "getPlayerGoals", "playerRatings", "getPlayerRatings", "teamPlayers", "getTeamPlayers", "timerJob", "Lkotlinx/coroutines/Job;", "timerSeconds", "getTimerSeconds", "addAwayGoal", "", "addHomeGoal", "createGame", "game", "finishGame", "playerId", "getPlayerRating", "loadGame", "gameId", "loadTeamPlayers", "teamId", "pauseTimer", "removeAwayGoal", "removeHomeGoal", "resetTimer", "startTimer", "toggleTimer", "updateAttendance", "attendance", "updatePlayerGoals", "goals", "updatePlayerProfileGoals", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updatePlayerRating", "rating", "updateScore", "app_release"})
@dagger.hilt.android.lifecycle.HiltViewModel
public final class GameViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull
    private final com.fieldmate.app.domain.repository.GameRepository gameRepository = null;
    @org.jetbrains.annotations.NotNull
    private final com.fieldmate.app.domain.repository.PlayerRepository playerRepository = null;
    @org.jetbrains.annotations.NotNull
    private final com.fieldmate.app.domain.repository.TeamRepository teamRepository = null;
    @org.jetbrains.annotations.NotNull
    private final com.google.firebase.firestore.FirebaseFirestore firestore = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<com.fieldmate.app.presentation.game.GameState> _gameState = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<com.fieldmate.app.presentation.game.GameState> gameState = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<java.util.List<com.fieldmate.app.data.model.Player>> _teamPlayers = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.fieldmate.app.data.model.Player>> teamPlayers = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<com.fieldmate.app.data.model.Game> _currentGame = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<com.fieldmate.app.data.model.Game> currentGame = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Integer> _timerSeconds = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Integer> timerSeconds = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> _isTimerRunning = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> isTimerRunning = null;
    @org.jetbrains.annotations.Nullable
    private kotlinx.coroutines.Job timerJob;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Integer> _homeScore = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Integer> homeScore = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Integer> _awayScore = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Integer> awayScore = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<java.util.Map<java.lang.String, java.lang.Integer>> _playerGoals = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.util.Map<java.lang.String, java.lang.Integer>> playerGoals = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<java.util.Map<java.lang.String, java.lang.Integer>> _playerRatings = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.util.Map<java.lang.String, java.lang.Integer>> playerRatings = null;
    
    @javax.inject.Inject
    public GameViewModel(@org.jetbrains.annotations.NotNull
    com.fieldmate.app.domain.repository.GameRepository gameRepository, @org.jetbrains.annotations.NotNull
    com.fieldmate.app.domain.repository.PlayerRepository playerRepository, @org.jetbrains.annotations.NotNull
    com.fieldmate.app.domain.repository.TeamRepository teamRepository, @org.jetbrains.annotations.NotNull
    com.google.firebase.firestore.FirebaseFirestore firestore) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<com.fieldmate.app.presentation.game.GameState> getGameState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.fieldmate.app.data.model.Player>> getTeamPlayers() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<com.fieldmate.app.data.model.Game> getCurrentGame() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Integer> getTimerSeconds() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> isTimerRunning() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Integer> getHomeScore() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Integer> getAwayScore() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.util.Map<java.lang.String, java.lang.Integer>> getPlayerGoals() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.util.Map<java.lang.String, java.lang.Integer>> getPlayerRatings() {
        return null;
    }
    
    public final void createGame(@org.jetbrains.annotations.NotNull
    com.fieldmate.app.data.model.Game game) {
    }
    
    public final void loadGame(@org.jetbrains.annotations.NotNull
    java.lang.String gameId) {
    }
    
    private final void loadTeamPlayers(java.lang.String teamId) {
    }
    
    public final void toggleTimer() {
    }
    
    private final void startTimer() {
    }
    
    private final void pauseTimer() {
    }
    
    public final void resetTimer() {
    }
    
    public final void addHomeGoal() {
    }
    
    public final void removeHomeGoal() {
    }
    
    public final void addAwayGoal() {
    }
    
    public final void removeAwayGoal() {
    }
    
    private final void updateScore() {
    }
    
    public final void updatePlayerGoals(@org.jetbrains.annotations.NotNull
    java.lang.String playerId, int goals) {
    }
    
    public final int getPlayerGoals(@org.jetbrains.annotations.NotNull
    java.lang.String playerId) {
        return 0;
    }
    
    public final void updatePlayerRating(@org.jetbrains.annotations.NotNull
    java.lang.String playerId, int rating) {
    }
    
    public final int getPlayerRating(@org.jetbrains.annotations.NotNull
    java.lang.String playerId) {
        return 0;
    }
    
    public final void updateAttendance(@org.jetbrains.annotations.NotNull
    java.util.Map<java.lang.String, java.lang.Boolean> attendance) {
    }
    
    public final void finishGame() {
    }
    
    private final java.lang.Object updatePlayerProfileGoals(kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}