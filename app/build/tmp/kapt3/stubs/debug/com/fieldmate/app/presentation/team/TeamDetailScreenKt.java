package com.fieldmate.app.presentation.team;

import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.layout.*;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.*;
import androidx.compose.material3.*;
import androidx.compose.runtime.*;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import com.fieldmate.app.data.model.User;
import androidx.compose.ui.text.font.FontWeight;
import com.fieldmate.app.data.model.Team;
import com.fieldmate.app.presentation.auth.AuthViewModel;
import com.fieldmate.app.presentation.calendar.GoogleCalendarViewModel;
import com.fieldmate.app.presentation.calendar.SignInState;
import com.fieldmate.app.presentation.calendar.CreateEventState;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000d\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a&\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007\u001a\u0089\u0001\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072K\u0010\r\u001aG\u0012\u0013\u0012\u00110\u0005\u00a2\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0012\u00a2\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\u0005\u00a2\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00010\u000e2\u0006\u0010\u0015\u001a\u00020\u0005H\u0007\u001a\u0010\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u0005H\u0007\u001a\u0018\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0005H\u0007\u001a\u0018\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u0005H\u0007\u001a<\u0010\u001f\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\u001a2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020%2\b\b\u0002\u0010&\u001a\u00020\'H\u0007\u001a\u001e\u0010(\u001a\u00020\u00012\u0006\u0010)\u001a\u00020\u001a2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007\u001a\u0010\u0010*\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\nH\u0007\u001a\u0010\u0010+\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\nH\u0007\u001a \u0010,\u001a\u00020\u00012\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u001a2\u0006\u00100\u001a\u00020\u001aH\u0007\u001aB\u00101\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007\u00a8\u00065"}, d2 = {"GoogleCalendarButton", "", "signInState", "Lcom/fieldmate/app/presentation/calendar/SignInState;", "isUserInTeam", "", "onClick", "Lkotlin/Function0;", "GoogleCalendarEventDialog", "team", "Lcom/fieldmate/app/data/model/Team;", "onDismiss", "onSignOut", "onConfirm", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "recurring", "", "weeks", "inviteTeam", "isLoading", "GoogleCalendarLockedCard", "hasPendingRequest", "PlayerListItem", "playerId", "", "isCurrentUser", "PlayerListItemWithData", "player", "Lcom/fieldmate/app/data/model/User;", "TeamDetailScreen", "teamId", "onNavigateBack", "teamViewModel", "Lcom/fieldmate/app/presentation/team/TeamViewModel;", "authViewModel", "Lcom/fieldmate/app/presentation/auth/AuthViewModel;", "googleCalendarViewModel", "Lcom/fieldmate/app/presentation/calendar/GoogleCalendarViewModel;", "TeamDetailTopBar", "teamName", "TeamHeader", "TeamInfoCard", "TeamInfoRow", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "label", "value", "UserActionsCard", "onJoinClick", "onLeaveClick", "onCancelRequestClick", "app_debug"})
public final class TeamDetailScreenKt {
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable
    public static final void TeamDetailScreen(@org.jetbrains.annotations.NotNull
    java.lang.String teamId, @org.jetbrains.annotations.NotNull
    kotlin.jvm.functions.Function0<kotlin.Unit> onNavigateBack, @org.jetbrains.annotations.NotNull
    com.fieldmate.app.presentation.team.TeamViewModel teamViewModel, @org.jetbrains.annotations.NotNull
    com.fieldmate.app.presentation.auth.AuthViewModel authViewModel, @org.jetbrains.annotations.NotNull
    com.fieldmate.app.presentation.calendar.GoogleCalendarViewModel googleCalendarViewModel) {
    }
    
    @androidx.compose.runtime.Composable
    public static final void GoogleCalendarLockedCard(boolean hasPendingRequest) {
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable
    public static final void TeamDetailTopBar(@org.jetbrains.annotations.NotNull
    java.lang.String teamName, @org.jetbrains.annotations.NotNull
    kotlin.jvm.functions.Function0<kotlin.Unit> onNavigateBack) {
    }
    
    @androidx.compose.runtime.Composable
    public static final void PlayerListItemWithData(@org.jetbrains.annotations.NotNull
    com.fieldmate.app.data.model.User player, boolean isCurrentUser) {
    }
    
    @androidx.compose.runtime.Composable
    public static final void TeamHeader(@org.jetbrains.annotations.NotNull
    com.fieldmate.app.data.model.Team team) {
    }
    
    @androidx.compose.runtime.Composable
    public static final void TeamInfoCard(@org.jetbrains.annotations.NotNull
    com.fieldmate.app.data.model.Team team) {
    }
    
    @androidx.compose.runtime.Composable
    public static final void TeamInfoRow(@org.jetbrains.annotations.NotNull
    androidx.compose.ui.graphics.vector.ImageVector icon, @org.jetbrains.annotations.NotNull
    java.lang.String label, @org.jetbrains.annotations.NotNull
    java.lang.String value) {
    }
    
    @androidx.compose.runtime.Composable
    public static final void GoogleCalendarButton(@org.jetbrains.annotations.NotNull
    com.fieldmate.app.presentation.calendar.SignInState signInState, boolean isUserInTeam, @org.jetbrains.annotations.NotNull
    kotlin.jvm.functions.Function0<kotlin.Unit> onClick) {
    }
    
    @androidx.compose.runtime.Composable
    public static final void UserActionsCard(boolean isUserInTeam, boolean hasPendingRequest, @org.jetbrains.annotations.NotNull
    kotlin.jvm.functions.Function0<kotlin.Unit> onJoinClick, @org.jetbrains.annotations.NotNull
    kotlin.jvm.functions.Function0<kotlin.Unit> onLeaveClick, @org.jetbrains.annotations.NotNull
    kotlin.jvm.functions.Function0<kotlin.Unit> onCancelRequestClick) {
    }
    
    @androidx.compose.runtime.Composable
    public static final void PlayerListItem(@org.jetbrains.annotations.NotNull
    java.lang.String playerId, boolean isCurrentUser) {
    }
    
    @androidx.compose.runtime.Composable
    public static final void GoogleCalendarEventDialog(@org.jetbrains.annotations.NotNull
    com.fieldmate.app.data.model.Team team, @org.jetbrains.annotations.NotNull
    com.fieldmate.app.presentation.calendar.SignInState signInState, @org.jetbrains.annotations.NotNull
    kotlin.jvm.functions.Function0<kotlin.Unit> onDismiss, @org.jetbrains.annotations.NotNull
    kotlin.jvm.functions.Function0<kotlin.Unit> onSignOut, @org.jetbrains.annotations.NotNull
    kotlin.jvm.functions.Function3<? super java.lang.Boolean, ? super java.lang.Integer, ? super java.lang.Boolean, kotlin.Unit> onConfirm, boolean isLoading) {
    }
}