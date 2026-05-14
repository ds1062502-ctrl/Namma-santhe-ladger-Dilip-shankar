package com.nammasantheledger.data.local;

import androidx.room.Database;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;
import com.nammasantheledger.data.model.CustomerEntity;
import com.nammasantheledger.data.model.SummaryEntity;
import com.nammasantheledger.data.model.TransactionEntity;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\'\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\bH&\u00a8\u0006\t"}, d2 = {"Lcom/nammasantheledger/data/local/LedgerDatabase;", "Landroidx/room/RoomDatabase;", "()V", "customerDao", "Lcom/nammasantheledger/data/local/CustomerDao;", "summaryDao", "Lcom/nammasantheledger/data/local/SummaryDao;", "transactionDao", "Lcom/nammasantheledger/data/local/TransactionDao;", "app_debug"})
@androidx.room.Database(entities = {com.nammasantheledger.data.model.CustomerEntity.class, com.nammasantheledger.data.model.TransactionEntity.class, com.nammasantheledger.data.model.SummaryEntity.class}, version = 1, exportSchema = false)
@androidx.room.TypeConverters(value = {com.nammasantheledger.data.local.Converters.class})
public abstract class LedgerDatabase extends androidx.room.RoomDatabase {
    
    public LedgerDatabase() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.nammasantheledger.data.local.CustomerDao customerDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.nammasantheledger.data.local.TransactionDao transactionDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.nammasantheledger.data.local.SummaryDao summaryDao();
}