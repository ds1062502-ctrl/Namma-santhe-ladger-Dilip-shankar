package com.nammasantheledger.di;

import android.content.Context;
import androidx.room.Room;
import com.nammasantheledger.data.local.CustomerDao;
import com.nammasantheledger.data.local.LedgerDatabase;
import com.nammasantheledger.data.local.SummaryDao;
import com.nammasantheledger.data.local.TransactionDao;
import com.nammasantheledger.utils.SessionManager;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.qualifiers.ApplicationContext;
import dagger.hilt.components.SingletonComponent;
import javax.inject.Singleton;

@dagger.Module()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0012\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\b\u001a\u00020\tH\u0007J\u0012\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\b\u001a\u00020\tH\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007\u00a8\u0006\u0010"}, d2 = {"Lcom/nammasantheledger/di/AppModule;", "", "()V", "provideCustomerDao", "Lcom/nammasantheledger/data/local/CustomerDao;", "database", "Lcom/nammasantheledger/data/local/LedgerDatabase;", "provideDatabase", "context", "Landroid/content/Context;", "provideSessionManager", "Lcom/nammasantheledger/utils/SessionManager;", "provideSummaryDao", "Lcom/nammasantheledger/data/local/SummaryDao;", "provideTransactionDao", "Lcom/nammasantheledger/data/local/TransactionDao;", "app_debug"})
@dagger.hilt.InstallIn(value = {dagger.hilt.components.SingletonComponent.class})
public final class AppModule {
    @org.jetbrains.annotations.NotNull()
    public static final com.nammasantheledger.di.AppModule INSTANCE = null;
    
    private AppModule() {
        super();
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.nammasantheledger.data.local.LedgerDatabase provideDatabase(@dagger.hilt.android.qualifiers.ApplicationContext()
    @org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final com.nammasantheledger.data.local.CustomerDao provideCustomerDao(@org.jetbrains.annotations.NotNull()
    com.nammasantheledger.data.local.LedgerDatabase database) {
        return null;
    }
    
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final com.nammasantheledger.data.local.TransactionDao provideTransactionDao(@org.jetbrains.annotations.NotNull()
    com.nammasantheledger.data.local.LedgerDatabase database) {
        return null;
    }
    
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final com.nammasantheledger.data.local.SummaryDao provideSummaryDao(@org.jetbrains.annotations.NotNull()
    com.nammasantheledger.data.local.LedgerDatabase database) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.nammasantheledger.utils.SessionManager provideSessionManager(@dagger.hilt.android.qualifiers.ApplicationContext()
    @org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
}