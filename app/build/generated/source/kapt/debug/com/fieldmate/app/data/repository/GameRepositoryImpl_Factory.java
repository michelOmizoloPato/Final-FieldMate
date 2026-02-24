package com.fieldmate.app.data.repository;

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
public final class GameRepositoryImpl_Factory implements Factory<GameRepositoryImpl> {
  private final Provider<FirebaseFirestore> firestoreProvider;

  public GameRepositoryImpl_Factory(Provider<FirebaseFirestore> firestoreProvider) {
    this.firestoreProvider = firestoreProvider;
  }

  @Override
  public GameRepositoryImpl get() {
    return newInstance(firestoreProvider.get());
  }

  public static GameRepositoryImpl_Factory create(Provider<FirebaseFirestore> firestoreProvider) {
    return new GameRepositoryImpl_Factory(firestoreProvider);
  }

  public static GameRepositoryImpl newInstance(FirebaseFirestore firestore) {
    return new GameRepositoryImpl(firestore);
  }
}
