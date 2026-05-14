package com.nammasantheledger.di;

import com.nammasantheledger.data.local.LedgerDatabase;
import com.nammasantheledger.data.local.SummaryDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class AppModule_ProvideSummaryDaoFactory implements Factory<SummaryDao> {
  private final Provider<LedgerDatabase> databaseProvider;

  public AppModule_ProvideSummaryDaoFactory(Provider<LedgerDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public SummaryDao get() {
    return provideSummaryDao(databaseProvider.get());
  }

  public static AppModule_ProvideSummaryDaoFactory create(
      Provider<LedgerDatabase> databaseProvider) {
    return new AppModule_ProvideSummaryDaoFactory(databaseProvider);
  }

  public static SummaryDao provideSummaryDao(LedgerDatabase database) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideSummaryDao(database));
  }
}
