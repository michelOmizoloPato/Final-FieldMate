package com.fieldmate.app.domain.usecase;

import com.fieldmate.app.data.repository.GoogleCalendarRepository;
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
public final class GoogleCalendarUseCase_Factory implements Factory<GoogleCalendarUseCase> {
  private final Provider<GoogleCalendarRepository> repositoryProvider;

  public GoogleCalendarUseCase_Factory(Provider<GoogleCalendarRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public GoogleCalendarUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static GoogleCalendarUseCase_Factory create(
      Provider<GoogleCalendarRepository> repositoryProvider) {
    return new GoogleCalendarUseCase_Factory(repositoryProvider);
  }

  public static GoogleCalendarUseCase newInstance(GoogleCalendarRepository repository) {
    return new GoogleCalendarUseCase(repository);
  }
}
