package com.nammasantheledger.di

import android.content.Context
import androidx.room.Room
import com.nammasantheledger.data.local.CustomerDao
import com.nammasantheledger.data.local.LedgerDatabase
import com.nammasantheledger.data.local.SummaryDao
import com.nammasantheledger.data.local.TransactionDao
import com.nammasantheledger.utils.SessionManager
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): LedgerDatabase {
        return Room.databaseBuilder(
            context,
            LedgerDatabase::class.java,
            "namma_santhe_ledger.db"
        ).fallbackToDestructiveMigration().build()
    }

    @Provides
    fun provideCustomerDao(database: LedgerDatabase): CustomerDao = database.customerDao()

    @Provides
    fun provideTransactionDao(database: LedgerDatabase): TransactionDao = database.transactionDao()

    @Provides
    fun provideSummaryDao(database: LedgerDatabase): SummaryDao = database.summaryDao()

    @Provides
    @Singleton
    fun provideSessionManager(@ApplicationContext context: Context): SessionManager = SessionManager(context)
}
