package com.nammasantheledger.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.nammasantheledger.data.model.CustomerEntity
import com.nammasantheledger.data.model.SummaryEntity
import com.nammasantheledger.data.model.TransactionEntity

@Database(
    entities = [CustomerEntity::class, TransactionEntity::class, SummaryEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class LedgerDatabase : RoomDatabase() {
    abstract fun customerDao(): CustomerDao
    abstract fun transactionDao(): TransactionDao
    abstract fun summaryDao(): SummaryDao
}
