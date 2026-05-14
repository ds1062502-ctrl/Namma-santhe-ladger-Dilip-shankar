package com.nammasantheledger.viewmodel;

import com.nammasantheledger.data.repository.LedgerRepository;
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
public final class TransactionViewModel_Factory implements Factory<TransactionViewModel> {
  private final Provider<LedgerRepository> repositoryProvider;

  public TransactionViewModel_Factory(Provider<LedgerRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public TransactionViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static TransactionViewModel_Factory create(Provider<LedgerRepository> repositoryProvider) {
    return new TransactionViewModel_Factory(repositoryProvider);
  }

  public static TransactionViewModel newInstance(LedgerRepository repository) {
    return new TransactionViewModel(repository);
  }
}
