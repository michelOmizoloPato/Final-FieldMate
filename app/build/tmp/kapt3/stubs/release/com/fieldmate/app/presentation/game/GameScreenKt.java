package com.fieldmate.app.presentation.game;

import androidx.compose.foundation.layout.*;
import androidx.compose.material.icons.Icons;
import androidx.compose.material3.*;
import androidx.compose.runtime.*;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\u001a8\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007\u001aD\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007\u001a\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u000bH\u0002\u00a8\u0006\u0013"}, d2 = {"GameScreen", "", "gameId", "", "onNavigateBack", "Lkotlin/Function0;", "onNavigateToRating", "gameViewModel", "Lcom/fieldmate/app/presentation/game/GameViewModel;", "PlayerGoalCard", "playerNumber", "", "playerName", "playerPosition", "goals", "onAddGoal", "onRemoveGoal", "formatTime", "seconds", "app_release"})
public final class GameScreenKt {
    
    @androidx.compose.runtime.Composable
    public static final void GameScreen(@org.jetbrains.annotations.NotNull
    java.lang.String gameId, @org.jetbrains.annotations.NotNull
    kotlin.jvm.functions.Function0<kotlin.Unit> onNavigateBack, @org.jetbrains.annotations.NotNull
    kotlin.jvm.functions.Function0<kotlin.Unit> onNavigateToRating, @org.jetbrains.annotations.NotNull
    com.fieldmate.app.presentation.game.GameViewModel gameViewModel) {
    }
    
    @androidx.compose.runtime.Composable
    public static final void PlayerGoalCard(int playerNumber, @org.jetbrains.annotations.NotNull
    java.lang.String playerName, @org.jetbrains.annotations.NotNull
    java.lang.String playerPosition, int goals, @org.jetbrains.annotations.NotNull
    kotlin.jvm.functions.Function0<kotlin.Unit> onAddGoal, @org.jetbrains.annotations.NotNull
    kotlin.jvm.functions.Function0<kotlin.Unit> onRemoveGoal) {
    }
    
    private static final java.lang.String formatTime(int seconds) {
        return null;
    }
}