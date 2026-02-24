package com.fieldmate.app.presentation.game;

import com.fieldmate.app.domain.repository.GameRepository;
import com.fieldmate.app.domain.repository.PlayerRepository;
import com.fieldmate.app.domain.repository.TeamRepository;
import com.google.firebase.firestore.FirebaseFirestore;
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
public final class GameViewModel_Factory implements Factory<GameViewModel> {
  private final Provider<GameRepository> gameRepositoryProvider;

  private final Provider<PlayerRepository> playerRepositoryProvider;

  private final Provider<TeamRepository> teamRepositoryProvider;

  private final Provider<FirebaseFirestore> firestoreProvider;

  public GameViewModel_Factory(Provider<GameRepository> gameRepositoryProvider,
      Provider<PlayerRepository> playerRepositoryProvider,
      Provider<TeamRepository> teamRepositoryProvider,
      Provider<FirebaseFirestore> firestoreProvider) {
    this.gameRepositoryProvider = gameRepositoryProvider;
    this.playerRepositoryProvider = playerRepositoryProvider;
    this.teamRepositoryProvider = teamRepositoryProvider;
    this.firestoreProvider = firestoreProvider;
  }

  @Override
  public GameViewModel get() {
    return newInstance(gameRepositoryProvider.get(), playerRepositoryProvider.get(), teamRepositoryProvider.get(), firestoreProvider.get());
  }

  public static GameViewModel_Factory create(Provider<GameRepository> gameRepositoryProvider,
      Provider<PlayerRepository> playerRepositoryProvider,
      Provider<TeamRepository> teamRepositoryProvider,
      Provider<FirebaseFirestore> firestoreProvider) {
    return new GameViewModel_Factory(gameRepositoryProvider, playerRepositoryProvider, teamRepositoryProvider, firestoreProvider);
  }

  public static GameViewModel newInstance(GameRepository gameRepository,
      PlayerRepository playerRepository, TeamRepository teamRepository,
      FirebaseFirestore firestore) {
    return new GameViewModel(gameRepository, playerRepository, teamRepository, firestore);
  }
}
