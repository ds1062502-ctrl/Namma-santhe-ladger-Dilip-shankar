package com.nammasantheledger.data.repository;

import com.nammasantheledger.data.local.CustomerDao;
import com.nammasantheledger.data.local.SummaryDao;
import com.nammasantheledger.data.local.TransactionDao;
import com.nammasantheledger.data.model.CustomerEntity;
import com.nammasantheledger.data.model.DashboardStats;
import com.nammasantheledger.data.model.SalesPoint;
import com.nammasantheledger.data.model.SummaryEntity;
import com.nammasantheledger.data.model.TransactionEntity;
import com.nammasantheledger.data.model.TransactionType;
import com.nammasantheledger.data.model.TransactionWithCustomer;
import com.nammasantheledger.utils.DateUtils;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import javax.inject.Inject;
import javax.inject.Singleton;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\rJ.\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0086@\u00a2\u0006\u0002\u0010\u0017J\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0086@\u00a2\u0006\u0002\u0010\u001bJ\u0016\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u001d2\u0006\u0010\u0010\u001a\u00020\nJ\u001a\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u00190\u001d2\u0006\u0010\u0010\u001a\u00020\nJ\u001c\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00190\u001d2\b\b\u0002\u0010!\u001a\u00020\u0016J\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u001dJ\u0012\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u00190\u001dJ\u000e\u0010&\u001a\u00020\u000fH\u0086@\u00a2\u0006\u0002\u0010\u001bJ\u000e\u0010\'\u001a\u00020\u000fH\u0086@\u00a2\u0006\u0002\u0010\u001bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006("}, d2 = {"Lcom/nammasantheledger/data/repository/LedgerRepository;", "", "customerDao", "Lcom/nammasantheledger/data/local/CustomerDao;", "transactionDao", "Lcom/nammasantheledger/data/local/TransactionDao;", "summaryDao", "Lcom/nammasantheledger/data/local/SummaryDao;", "(Lcom/nammasantheledger/data/local/CustomerDao;Lcom/nammasantheledger/data/local/TransactionDao;Lcom/nammasantheledger/data/local/SummaryDao;)V", "addCustomer", "", "customer", "Lcom/nammasantheledger/data/model/CustomerEntity;", "(Lcom/nammasantheledger/data/model/CustomerEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addTransaction", "", "customerId", "amount", "", "type", "Lcom/nammasantheledger/data/model/TransactionType;", "note", "", "(JDLcom/nammasantheledger/data/model/TransactionType;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDailySalesPoints", "", "Lcom/nammasantheledger/data/model/SalesPoint;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeCustomer", "Lkotlinx/coroutines/flow/Flow;", "observeCustomerLedger", "Lcom/nammasantheledger/data/model/TransactionEntity;", "observeCustomers", "query", "observeDashboardStats", "Lcom/nammasantheledger/data/model/DashboardStats;", "observeSummaries", "Lcom/nammasantheledger/data/model/SummaryEntity;", "refreshTodaySummary", "seedIfEmpty", "app_debug"})
public final class LedgerRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.nammasantheledger.data.local.CustomerDao customerDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.nammasantheledger.data.local.TransactionDao transactionDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.nammasantheledger.data.local.SummaryDao summaryDao = null;
    
    @javax.inject.Inject()
    public LedgerRepository(@org.jetbrains.annotations.NotNull()
    com.nammasantheledger.data.local.CustomerDao customerDao, @org.jetbrains.annotations.NotNull()
    com.nammasantheledger.data.local.TransactionDao transactionDao, @org.jetbrains.annotations.NotNull()
    com.nammasantheledger.data.local.SummaryDao summaryDao) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.nammasantheledger.data.model.CustomerEntity>> observeCustomers(@org.jetbrains.annotations.NotNull()
    java.lang.String query) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<com.nammasantheledger.data.model.CustomerEntity> observeCustomer(long customerId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.nammasantheledger.data.model.TransactionEntity>> observeCustomerLedger(long customerId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.nammasantheledger.data.model.SummaryEntity>> observeSummaries() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<com.nammasantheledger.data.model.DashboardStats> observeDashboardStats() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object addCustomer(@org.jetbrains.annotations.NotNull()
    com.nammasantheledger.data.model.CustomerEntity customer, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object addTransaction(long customerId, double amount, @org.jetbrains.annotations.NotNull()
    com.nammasantheledger.data.model.TransactionType type, @org.jetbrains.annotations.NotNull()
    java.lang.String note, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object seedIfEmpty(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getDailySalesPoints(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.nammasantheledger.data.model.SalesPoint>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object refreshTodaySummary(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}