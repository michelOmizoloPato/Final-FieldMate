package com.fieldmate.app.presentation.calendar;

import com.fieldmate.app.data.repository.GoogleCalendarRepository;
import com.fieldmate.app.domain.usecase.GoogleCalendarUseCase;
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
public final class GoogleCalendarViewModel_Factory implements Factory<GoogleCalendarViewModel> {
  private final Provider<GoogleCalendarUseCase> googleCalendarUseCaseProvider;

  private final Provider<GoogleCalendarRepository> googleCalendarRepositoryProvider;

  private final Provider<GoogleSignInHandler> googleSignInHandlerProvider;

  public GoogleCalendarViewModel_Factory(
      Provider<GoogleCalendarUseCase> googleCalendarUseCaseProvider,
      Provider<GoogleCalendarRepository> googleCalendarRepositoryProvider,
      Provider<GoogleSignInHandler> googleSignInHandlerProvider) {
    this.googleCalendarUseCaseProvider = googleCalendarUseCaseProvider;
    this.googleCalendarRepositoryProvider = googleCalendarRepositoryProvider;
    this.googleSignInHandlerProvider = googleSignInHandlerProvider;
  }

  @Override
  public GoogleCalendarViewModel get() {
    return newInstance(googleCalendarUseCaseProvider.get(), googleCalendarRepositoryProvider.get(), googleSignInHandlerProvider.get());
  }

  public static GoogleCalendarViewModel_Factory create(
      Provider<GoogleCalendarUseCase> googleCalendarUseCaseProvider,
      Provider<GoogleCalendarRepository> googleCalendarRepositoryProvider,
      Provider<GoogleSignInHandler> googleSignInHandlerProvider) {
    return new GoogleCalendarViewModel_Factory(googleCalendarUseCaseProvider, googleCalendarRepositoryProvider, googleSignInHandlerProvider);
  }

  public static GoogleCalendarViewModel newInstance(GoogleCalendarUseCase googleCalendarUseCase,
      GoogleCalendarRepository googleCalendarRepository, GoogleSignInHandler googleSignInHandler) {
    return new GoogleCalendarViewModel(googleCalendarUseCase, googleCalendarRepository, googleSignInHandler);
  }
}
