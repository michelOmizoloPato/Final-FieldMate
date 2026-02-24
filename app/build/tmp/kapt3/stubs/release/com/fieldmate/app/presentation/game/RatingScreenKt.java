package com.fieldmate.app.presentation.game;

import androidx.compose.foundation.layout.*;
import androidx.compose.material.icons.Icons;
import androidx.compose.material3.*;
import androidx.compose.runtime.*;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.font.FontWeight;
import com.fieldmate.app.data.model.Player;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a<\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\tH\u0007\u001a(\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0007\u00a8\u0006\u0011"}, d2 = {"PlayerRatingCard", "", "player", "Lcom/fieldmate/app/data/model/Player;", "playerNumber", "", "currentRating", "goals", "onRatingChange", "Lkotlin/Function1;", "RatingScreen", "gameId", "", "onNavigateBack", "Lkotlin/Function0;", "gameViewModel", "Lcom/fieldmate/app/presentation/game/GameViewModel;", "app_release"})
public final class RatingScreenKt {
    
    @androidx.compose.runtime.Composable
    public static final void RatingScreen(@org.jetbrains.annotations.NotNull
    java.lang.String gameId, @org.jetbrains.annotations.NotNull
    kotlin.jvm.functions.Function0<kotlin.Unit> onNavigateBack, @org.jetbrains.annotations.NotNull
    com.fieldmate.app.presentation.game.GameViewModel gameViewModel) {
    }
    
    @androidx.compose.runtime.Composable
    public static final void PlayerRatingCard(@org.jetbrains.annotations.NotNull
    com.fieldmate.app.data.model.Player player, int playerNumber, int currentRating, int goals, @org.jetbrains.annotations.NotNull
    kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> onRatingChange) {
    }
}