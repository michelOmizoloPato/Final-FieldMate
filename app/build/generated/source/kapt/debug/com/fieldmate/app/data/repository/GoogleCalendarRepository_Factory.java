package com.fieldmate.app.data.repository;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class GoogleCalendarRepository_Factory implements Factory<GoogleCalendarRepository> {
  private final Provider<Context> contextProvider;

  public GoogleCalendarRepository_Factory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public GoogleCalendarRepository get() {
    return newInstance(contextProvider.get());
  }

  public static GoogleCalendarRepository_Factory create(Provider<Context> contextProvider) {
    return new GoogleCalendarRepository_Factory(contextProvider);
  }

  public static GoogleCalendarRepository newInstance(Context context) {
    return new GoogleCalendarRepository(context);
  }
}
