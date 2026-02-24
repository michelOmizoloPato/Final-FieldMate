package com.fieldmate.app.presentation.stats;

import com.fieldmate.app.domain.repository.GameRepository;
import com.fieldmate.app.domain.repository.TeamRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava"
})
public final class StatsViewModel_Factory implements Factory<StatsViewModel> {
  private final Provider<GameRepository> gameRepositoryProvider;

  private final Provider<TeamRepository> teamRepositoryProvider;

  public StatsViewModel_Factory(Provider<GameRepository> gameRepositoryProvider,
      Provider<TeamRepository> teamRepositoryProvider) {
    this.gameRepositoryProvider = gameRepositoryProvider;
    this.teamRepositoryProvider = teamRepositoryProvider;
  }

  @Override
  public StatsViewModel get() {
    return newInstance(gameRepositoryProvider.get(), teamRepositoryProvider.get());
  }

  public static StatsViewModel_Factory create(Provider<GameRepository> gameRepositoryProvider,
      Provider<TeamRepository> teamRepositoryProvider) {
    return new StatsViewModel_Factory(gameRepositoryProvider, teamRepositoryProvider);
  }

  public static StatsViewModel newInstance(GameRepository gameRepository,
      TeamRepository teamRepository) {
    return new StatsViewModel(gameRepository, teamRepository);
  }
}
