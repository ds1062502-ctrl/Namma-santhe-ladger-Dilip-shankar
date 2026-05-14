package com.nammasantheledger.di;

import com.nammasantheledger.data.local.CustomerDao;
import com.nammasantheledger.data.local.LedgerDatabase;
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
public final class AppModule_ProvideCustomerDaoFactory implements Factory<CustomerDao> {
  private final Provider<LedgerDatabase> databaseProvider;

  public AppModule_ProvideCustomerDaoFactory(Provider<LedgerDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public CustomerDao get() {
    return provideCustomerDao(databaseProvider.get());
  }

  public static AppModule_ProvideCustomerDaoFactory create(
      Provider<LedgerDatabase> databaseProvider) {
    return new AppModule_ProvideCustomerDaoFactory(databaseProvider);
  }

  public static CustomerDao provideCustomerDao(LedgerDatabase database) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideCustomerDao(database));
  }
}
