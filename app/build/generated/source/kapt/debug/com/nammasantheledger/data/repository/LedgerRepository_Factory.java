package com.nammasantheledger.data.repository;

import com.nammasantheledger.data.local.CustomerDao;
import com.nammasantheledger.data.local.SummaryDao;
import com.nammasantheledger.data.local.TransactionDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class LedgerRepository_Factory implements Factory<LedgerRepository> {
  private final Provider<CustomerDao> customerDaoProvider;

  private final Provider<TransactionDao> transactionDaoProvider;

  private final Provider<SummaryDao> summaryDaoProvider;

  public LedgerRepository_Factory(Provider<CustomerDao> customerDaoProvider,
      Provider<TransactionDao> transactionDaoProvider, Provider<SummaryDao> summaryDaoProvider) {
    this.customerDaoProvider = customerDaoProvider;
    this.transactionDaoProvider = transactionDaoProvider;
    this.summaryDaoProvider = summaryDaoProvider;
  }

  @Override
  public LedgerRepository get() {
    return newInstance(customerDaoProvider.get(), transactionDaoProvider.get(), summaryDaoProvider.get());
  }

  public static LedgerRepository_Factory create(Provider<CustomerDao> customerDaoProvider,
      Provider<TransactionDao> transactionDaoProvider, Provider<SummaryDao> summaryDaoProvider) {
    return new LedgerRepository_Factory(customerDaoProvider, transactionDaoProvider, summaryDaoProvider);
  }

  public static LedgerRepository newInstance(CustomerDao customerDao, TransactionDao transactionDao,
      SummaryDao summaryDao) {
    return new LedgerRepository(customerDao, transactionDao, summaryDao);
  }
}
