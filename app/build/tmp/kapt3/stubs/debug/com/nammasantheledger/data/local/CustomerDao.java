package com.nammasantheledger.data.local;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;
import com.nammasantheledger.data.model.CustomerEntity;
import kotlinx.coroutines.flow.Flow;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u00a7@\u00a2\u0006\u0002\u0010\tJ\u0018\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u000b2\u0006\u0010\f\u001a\u00020\u0006H\'J\u0014\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u000e0\u000bH\'J\u0014\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u000e0\u000bH\'J\u001c\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u000e0\u000b2\u0006\u0010\u0011\u001a\u00020\u0012H\'J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\bH\u00a7@\u00a2\u0006\u0002\u0010\t\u00a8\u0006\u0015"}, d2 = {"Lcom/nammasantheledger/data/local/CustomerDao;", "", "getCustomerCount", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertCustomer", "", "customer", "Lcom/nammasantheledger/data/model/CustomerEntity;", "(Lcom/nammasantheledger/data/model/CustomerEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeCustomer", "Lkotlinx/coroutines/flow/Flow;", "customerId", "observeCustomers", "", "observePendingCustomers", "searchCustomers", "query", "", "updateCustomer", "", "app_debug"})
@androidx.room.Dao()
public abstract interface CustomerDao {
    
    @androidx.room.Query(value = "SELECT * FROM customers ORDER BY lastTransactionAt DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.nammasantheledger.data.model.CustomerEntity>> observeCustomers();
    
    @androidx.room.Query(value = "SELECT * FROM customers WHERE id = :customerId LIMIT 1")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<com.nammasantheledger.data.model.CustomerEntity> observeCustomer(long customerId);
    
    @androidx.room.Query(value = "\n        SELECT * FROM customers\n        WHERE name LIKE \'%\' || :query || \'%\' OR mobileNumber LIKE \'%\' || :query || \'%\'\n        ORDER BY lastTransactionAt DESC\n        ")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.nammasantheledger.data.model.CustomerEntity>> searchCustomers(@org.jetbrains.annotations.NotNull()
    java.lang.String query);
    
    @androidx.room.Query(value = "SELECT * FROM customers WHERE pendingBalance > 0 ORDER BY pendingBalance DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.nammasantheledger.data.model.CustomerEntity>> observePendingCustomers();
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertCustomer(@org.jetbrains.annotations.NotNull()
    com.nammasantheledger.data.model.CustomerEntity customer, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
    
    @androidx.room.Update()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateCustomer(@org.jetbrains.annotations.NotNull()
    com.nammasantheledger.data.model.CustomerEntity customer, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT COUNT(*) FROM customers")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getCustomerCount(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
}