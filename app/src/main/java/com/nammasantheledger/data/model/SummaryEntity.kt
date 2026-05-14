package com.nammasantheledger.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "summaries")
data class SummaryEntity(
    @PrimaryKey val dateKey: String,
    val dailySales: Double,
    val collections: Double,
    val outstandingDues: Double,
    val profitOverview: Double,
    val updatedAt: Long = System.currentTimeMillis()
)
