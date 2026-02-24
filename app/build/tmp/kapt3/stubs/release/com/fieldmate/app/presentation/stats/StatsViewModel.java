package com.fieldmate.app.presentation.stats;

import androidx.lifecycle.ViewModel;
import com.fieldmate.app.domain.repository.GameRepository;
import com.fieldmate.app.domain.repository.TeamRepository;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.StateFlow;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2 = {"Lcom/fieldmate/app/presentation/stats/StatsViewModel;", "Landroidx/lifecycle/ViewModel;", "gameRepository", "Lcom/fieldmate/app/domain/repository/GameRepository;", "teamRepository", "Lcom/fieldmate/app/domain/repository/TeamRepository;", "(Lcom/fieldmate/app/domain/repository/GameRepository;Lcom/fieldmate/app/domain/repository/TeamRepository;)V", "_statsState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/fieldmate/app/presentation/stats/StatsState;", "statsState", "Lkotlinx/coroutines/flow/StateFlow;", "getStatsState", "()Lkotlinx/coroutines/flow/StateFlow;", "loadTeamStats", "", "teamId", "", "app_release"})
@dagger.hilt.android.lifecycle.HiltViewModel
public final class StatsViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull
    private final com.fieldmate.app.domain.repository.GameRepository gameRepository = null;
    @org.jetbrains.annotations.NotNull
    private final com.fieldmate.app.domain.repository.TeamRepository teamRepository = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<com.fieldmate.app.presentation.stats.StatsState> _statsState = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<com.fieldmate.app.presentation.stats.StatsState> statsState = null;
    
    @javax.inject.Inject
    public StatsViewModel(@org.jetbrains.annotations.NotNull
    com.fieldmate.app.domain.repository.GameRepository gameRepository, @org.jetbrains.annotations.NotNull
    com.fieldmate.app.domain.repository.TeamRepository teamRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<com.fieldmate.app.presentation.stats.StatsState> getStatsState() {
        return null;
    }
    
    public final void loadTeamStats(@org.jetbrains.annotations.NotNull
    java.lang.String teamId) {
    }
}