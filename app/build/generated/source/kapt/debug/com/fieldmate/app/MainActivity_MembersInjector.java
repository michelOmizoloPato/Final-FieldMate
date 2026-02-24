package com.fieldmate.app;

import com.google.firebase.firestore.FirebaseFirestore;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class MainActivity_MembersInjector implements MembersInjector<MainActivity> {
  private final Provider<FirebaseFirestore> firestoreProvider;

  public MainActivity_MembersInjector(Provider<FirebaseFirestore> firestoreProvider) {
    this.firestoreProvider = firestoreProvider;
  }

  public static MembersInjector<MainActivity> create(
      Provider<FirebaseFirestore> firestoreProvider) {
    return new MainActivity_MembersInjector(firestoreProvider);
  }

  @Override
  public void injectMembers(MainActivity instance) {
    injectFirestore(instance, firestoreProvider.get());
  }

  @InjectedFieldSignature("com.fieldmate.app.MainActivity.firestore")
  public static void injectFirestore(MainActivity instance, FirebaseFirestore firestore) {
    instance.firestore = firestore;
  }
}
