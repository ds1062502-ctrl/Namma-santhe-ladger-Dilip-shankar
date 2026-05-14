package com.nammasantheledger.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "customers")
data class CustomerEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val mobileNumber: String,
    val shopName: String,
    val villageName: String,
    val pendingBalance: Double = 0.0,
    val lastTransactionAt: Long = System.currentTimeMillis(),
    val notes: String = ""
)
