package com.nammasantheledger.viewmodel;

import com.nammasantheledger.utils.SessionManager;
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
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class ProfileViewModel_Factory implements Factory<ProfileViewModel> {
  private final Provider<SessionManager> sessionManagerProvider;

  public ProfileViewModel_Factory(Provider<SessionManager> sessionManagerProvider) {
    this.sessionManagerProvider = sessionManagerProvider;
  }

  @Override
  public ProfileViewModel get() {
    return newInstance(sessionManagerProvider.get());
  }

  public static ProfileViewModel_Factory create(Provider<SessionManager> sessionManagerProvider) {
    return new ProfileViewModel_Factory(sessionManagerProvider);
  }

  public static ProfileViewModel newInstance(SessionManager sessionManager) {
    return new ProfileViewModel(sessionManager);
  }
}
