package com.fieldmate.app.presentation.auth;

import androidx.compose.foundation.layout.*;
import androidx.compose.runtime.*;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.input.KeyboardType;
import com.fieldmate.app.data.model.PlayerPosition;
import com.fieldmate.app.presentation.profile.ProfileViewModel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a0\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0007\u001a*\u0010\n\u001a\u00020\u00012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007\u00a8\u0006\u0010"}, d2 = {"PositionButton", "", "position", "Lcom/fieldmate/app/data/model/PlayerPosition;", "isSelected", "", "onClick", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "ProfileScreen", "onNavigateToHome", "authViewModel", "Lcom/fieldmate/app/presentation/auth/AuthViewModel;", "profileViewModel", "Lcom/fieldmate/app/presentation/profile/ProfileViewModel;", "app_release"})
public final class ProfileScreenKt {
    
    @androidx.compose.runtime.Composable
    public static final void ProfileScreen(@org.jetbrains.annotations.NotNull
    kotlin.jvm.functions.Function0<kotlin.Unit> onNavigateToHome, @org.jetbrains.annotations.NotNull
    com.fieldmate.app.presentation.auth.AuthViewModel authViewModel, @org.jetbrains.annotations.NotNull
    com.fieldmate.app.presentation.profile.ProfileViewModel profileViewModel) {
    }
    
    @androidx.compose.runtime.Composable
    public static final void PositionButton(@org.jetbrains.annotations.NotNull
    com.fieldmate.app.data.model.PlayerPosition position, boolean isSelected, @org.jetbrains.annotations.NotNull
    kotlin.jvm.functions.Function0<kotlin.Unit> onClick, @org.jetbrains.annotations.NotNull
    androidx.compose.ui.Modifier modifier) {
    }
}