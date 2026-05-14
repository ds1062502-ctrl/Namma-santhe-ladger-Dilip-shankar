package com.nammasantheledger.data.model

data class CustomerWithLastTransaction(
    val id: Long,
    val name: String,
    val mobileNumber: String,
    val shopName: String,
    val villageName: String,
    val pendingBalance: Double,
    val lastTransactionAt: Long,
    val lastTransactionNote: String
)

data class DashboardStats(
    val todaysSales: Double = 0.0,
    val outstandingDues: Double = 0.0,
    val totalCustomers: Int = 0,
    val weeklyCollections: Double = 0.0,
    val recentTransactions: List<TransactionWithCustomer> = emptyList(),
    val pendingCustomers: List<CustomerEntity> = emptyList()
)

data class TransactionWithCustomer(
    val transactionId: Long,
    val customerId: Long,
    val customerName: String,
    val type: TransactionType,
    val amount: Double,
    val note: String,
    val createdAt: Long
)

data class SalesPoint(
    val label: String,
    val amount: Float
)
