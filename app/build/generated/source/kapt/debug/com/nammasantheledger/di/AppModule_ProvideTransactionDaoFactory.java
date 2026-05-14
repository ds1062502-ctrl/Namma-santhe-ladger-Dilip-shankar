package com.nammasantheledger.di;

import com.nammasantheledger.data.local.LedgerDatabase;
import com.nammasantheledger.data.local.TransactionDao;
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
public final class AppModule_ProvideTransactionDaoFactory implements Factory<TransactionDao> {
  private final Provider<LedgerDatabase> databaseProvider;

  public AppModule_ProvideTransactionDaoFactory(Provider<LedgerDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public TransactionDao get() {
    return provideTransactionDao(databaseProvider.get());
  }

  public static AppModule_ProvideTransactionDaoFactory create(
      Provider<LedgerDatabase> databaseProvider) {
    return new AppModule_ProvideTransactionDaoFactory(databaseProvider);
  }

  public static TransactionDao provideTransactionDao(LedgerDatabase database) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideTransactionDao(database));
  }
}
