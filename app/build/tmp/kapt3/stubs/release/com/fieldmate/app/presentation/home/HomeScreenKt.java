package com.fieldmate.app.presentation.home;

import androidx.compose.foundation.layout.*;
import androidx.compose.material.icons.Icons;
import androidx.compose.material3.*;
import androidx.compose.runtime.*;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import com.fieldmate.app.presentation.auth.AuthViewModel;
import com.fieldmate.app.presentation.team.TeamViewModel;
import com.fieldmate.app.presentation.team.TeamsState;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000D\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\"\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0003\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u0006\u0010\u0007\u001a\u0010\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u0003H\u0003\u001a\u0010\u0010\n\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u0003H\u0003\u001aD\u0010\u000b\u001a\u00020\u00012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u0007\u001a\b\u0010\u0013\u001a\u00020\u0001H\u0003\u001a$\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00032\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\rH\u0003\u001aV\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00010#H\u0007\u001a\b\u0010$\u001a\u00020\u0001H\u0003\u0082\u0002\u0007\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006%"}, d2 = {"Badge", "", "text", "", "color", "Landroidx/compose/ui/graphics/Color;", "Badge-4WTKRHQ", "(Ljava/lang/String;J)V", "EmptyTeamsMessage", "message", "ErrorMessage", "HomeScreen", "onNavigateToTeamDetail", "Lkotlin/Function1;", "onNavigateToTeamAdmin", "authViewModel", "Lcom/fieldmate/app/presentation/auth/AuthViewModel;", "teamViewModel", "Lcom/fieldmate/app/presentation/team/TeamViewModel;", "LoadingIndicator", "SearchBar", "query", "onQueryChange", "TeamListItem", "teamName", "teamDescription", "playerCount", "", "maxPlayers", "schedule", "location", "isUserAdmin", "", "hasPendingRequest", "onClick", "Lkotlin/Function0;", "TeamLogo", "app_release"})
public final class HomeScreenKt {
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable
    public static final void HomeScreen(@org.jetbrains.annotations.NotNull
    kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onNavigateToTeamDetail, @org.jetbrains.annotations.NotNull
    kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onNavigateToTeamAdmin, @org.jetbrains.annotations.NotNull
    com.fieldmate.app.presentation.auth.AuthViewModel authViewModel, @org.jetbrains.annotations.NotNull
    com.fieldmate.app.presentation.team.TeamViewModel teamViewModel) {
    }
    
    @androidx.compose.runtime.Composable
    private static final void SearchBar(java.lang.String query, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onQueryChange) {
    }
    
    @androidx.compose.runtime.Composable
    private static final void EmptyTeamsMessage(java.lang.String message) {
    }
    
    @androidx.compose.runtime.Composable
    private static final void LoadingIndicator() {
    }
    
    @androidx.compose.runtime.Composable
    private static final void ErrorMessage(java.lang.String message) {
    }
    
    @androidx.compose.runtime.Composable
    public static final void TeamListItem(@org.jetbrains.annotations.NotNull
    java.lang.String teamName, @org.jetbrains.annotations.NotNull
    java.lang.String teamDescription, int playerCount, int maxPlayers, @org.jetbrains.annotations.NotNull
    java.lang.String schedule, @org.jetbrains.annotations.NotNull
    java.lang.String location, boolean isUserAdmin, boolean hasPendingRequest, @org.jetbrains.annotations.NotNull
    kotlin.jvm.functions.Function0<kotlin.Unit> onClick) {
    }
    
    @androidx.compose.runtime.Composable
    private static final void TeamLogo() {
    }
}