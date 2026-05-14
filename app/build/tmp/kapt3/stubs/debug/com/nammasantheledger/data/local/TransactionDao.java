package com.nammasantheledger.data.local;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import com.nammasantheledger.data.model.TransactionEntity;
import com.nammasantheledger.data.model.TransactionType;
import kotlinx.coroutines.flow.Flow;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\tJ\u000e\u0010\n\u001a\u00020\u000bH\u00a7@\u00a2\u0006\u0002\u0010\fJ\u0016\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000fH\u00a7@\u00a2\u0006\u0002\u0010\u0010J\u001e\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00130\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u000bH\'J\u001c\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00130\u00122\u0006\u0010\u0016\u001a\u00020\u0007H\'\u00a8\u0006\u0017"}, d2 = {"Lcom/nammasantheledger/data/local/TransactionDao;", "", "getAmountForRangeByType", "", "type", "Lcom/nammasantheledger/data/model/TransactionType;", "start", "", "end", "(Lcom/nammasantheledger/data/model/TransactionType;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTransactionCount", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertTransaction", "transaction", "Lcom/nammasantheledger/data/model/TransactionEntity;", "(Lcom/nammasantheledger/data/model/TransactionEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeRecentTransactions", "Lkotlinx/coroutines/flow/Flow;", "", "limit", "observeTransactionsForCustomer", "customerId", "app_debug"})
@androidx.room.Dao()
public abstract interface TransactionDao {
    
    @androidx.room.Query(value = "SELECT * FROM transactions ORDER BY createdAt DESC LIMIT :limit")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.nammasantheledger.data.model.TransactionEntity>> observeRecentTransactions(int limit);
    
    @androidx.room.Query(value = "SELECT * FROM transactions WHERE customerId = :customerId ORDER BY createdAt DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.nammasantheledger.data.model.TransactionEntity>> observeTransactionsForCustomer(long customerId);
    
    @androidx.room.Query(value = "\n        SELECT COALESCE(SUM(amount), 0) FROM transactions\n        WHERE type = :type AND createdAt BETWEEN :start AND :end\n        ")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getAmountForRangeByType(@org.jetbrains.annotations.NotNull()
    com.nammasantheledger.data.model.TransactionType type, long start, long end, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Double> $completion);
    
    @androidx.room.Query(value = "SELECT COUNT(*) FROM transactions")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getTransactionCount(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertTransaction(@org.jetbrains.annotations.NotNull()
    com.nammasantheledger.data.model.TransactionEntity transaction, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 3, xi = 48)
    public static final class DefaultImpls {
    }
}