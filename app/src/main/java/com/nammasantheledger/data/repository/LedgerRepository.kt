package com.nammasantheledger.data.repository

import com.nammasantheledger.data.local.CustomerDao
import com.nammasantheledger.data.local.SummaryDao
import com.nammasantheledger.data.local.TransactionDao
import com.nammasantheledger.data.model.CustomerEntity
import com.nammasantheledger.data.model.DashboardStats
import com.nammasantheledger.data.model.SalesPoint
import com.nammasantheledger.data.model.SummaryEntity
import com.nammasantheledger.data.model.TransactionEntity
import com.nammasantheledger.data.model.TransactionType
import com.nammasantheledger.data.model.TransactionWithCustomer
import com.nammasantheledger.utils.DateUtils
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LedgerRepository @Inject constructor(
    private val customerDao: CustomerDao,
    private val transactionDao: TransactionDao,
    private val summaryDao: SummaryDao
) {
    fun observeCustomers(query: String = ""): Flow<List<CustomerEntity>> {
        return if (query.isBlank()) customerDao.observeCustomers() else customerDao.searchCustomers(query)
    }

    fun observeCustomer(customerId: Long): Flow<CustomerEntity?> = customerDao.observeCustomer(customerId)

    fun observeCustomerLedger(customerId: Long): Flow<List<TransactionEntity>> =
        transactionDao.observeTransactionsForCustomer(customerId)

    fun observeSummaries(): Flow<List<SummaryEntity>> = summaryDao.observeSummaries()

    fun observeDashboardStats(): Flow<DashboardStats> {
        return combine(
            customerDao.observeCustomers(),
            customerDao.observePendingCustomers(),
            transactionDao.observeRecentTransactions()
        ) { customers, pending, transactions ->
            val todaysSales = transactions
                .filter { DateUtils.isToday(it.createdAt) && it.type == TransactionType.CREDIT }
                .sumOf { it.amount }
            val weeklyCollections = transactions
                .filter { DateUtils.isThisWeek(it.createdAt) && it.type == TransactionType.PAYMENT }
                .sumOf { it.amount }
            val outstanding = customers.sumOf { it.pendingBalance }
            val recent = transactions.mapNotNull { txn ->
                customers.firstOrNull { it.id == txn.customerId }?.let { customer ->
                    TransactionWithCustomer(
                        transactionId = txn.id,
                        customerId = customer.id,
                        customerName = customer.name,
                        type = txn.type,
                        amount = txn.amount,
                        note = txn.note,
                        createdAt = txn.createdAt
                    )
                }
            }
            DashboardStats(
                todaysSales = todaysSales,
                outstandingDues = outstanding,
                totalCustomers = customers.size,
                weeklyCollections = weeklyCollections,
                recentTransactions = recent,
                pendingCustomers = pending.take(5)
            )
        }
    }

    suspend fun addCustomer(customer: CustomerEntity): Long = customerDao.insertCustomer(customer)

    suspend fun addTransaction(customerId: Long, amount: Double, type: TransactionType, note: String) {
        withContext(Dispatchers.IO) {
            val customer = customerDao.observeCustomer(customerId).first() ?: return@withContext
            val newBalance = when (type) {
                TransactionType.CREDIT -> customer.pendingBalance + amount
                TransactionType.PAYMENT -> (customer.pendingBalance - amount).coerceAtLeast(0.0)
            }
            customerDao.updateCustomer(
                customer.copy(
                    pendingBalance = newBalance,
                    lastTransactionAt = System.currentTimeMillis()
                )
            )
            transactionDao.insertTransaction(
                TransactionEntity(
                    customerId = customerId,
                    type = type,
                    amount = amount,
                    note = note
                )
            )
            refreshTodaySummary()
        }
    }

    suspend fun seedIfEmpty() {
        withContext(Dispatchers.IO) {
            if (customerDao.getCustomerCount() > 0 || transactionDao.getTransactionCount() > 0) return@withContext

            val customers = listOf(
                CustomerEntity(
                    name = "Lakshmi Traders",
                    mobileNumber = "9876543210",
                    shopName = "Lakshmi Vegetable Stall",
                    villageName = "Mandya",
                    pendingBalance = 1250.0,
                    notes = "Pays every Friday"
                ),
                CustomerEntity(
                    name = "Ramesh Gowda",
                    mobileNumber = "9988776655",
                    shopName = "Coconut Corner",
                    villageName = "Maddur",
                    pendingBalance = 450.0,
                    notes = "Prefers UPI collections"
                ),
                CustomerEntity(
                    name = "Savithri Stores",
                    mobileNumber = "9123456780",
                    shopName = "Savithri General Shop",
                    villageName = "Malavalli",
                    pendingBalance = 0.0,
                    notes = "Bulk weekly orders"
                )
            )
            val ids = customers.map { customerDao.insertCustomer(it) }
            transactionDao.insertTransaction(
                TransactionEntity(
                    customerId = ids[0],
                    type = TransactionType.CREDIT,
                    amount = 800.0,
                    note = "Tomato and onion supply"
                )
            )
            transactionDao.insertTransaction(
                TransactionEntity(
                    customerId = ids[1],
                    type = TransactionType.CREDIT,
                    amount = 450.0,
                    note = "Coconut bundle supply"
                )
            )
            transactionDao.insertTransaction(
                TransactionEntity(
                    customerId = ids[2],
                    type = TransactionType.PAYMENT,
                    amount = 1200.0,
                    note = "Weekly settlement"
                )
            )
            refreshTodaySummary()
        }
    }

    suspend fun getDailySalesPoints(): List<SalesPoint> {
        return withContext(Dispatchers.IO) {
            DateUtils.lastSevenDays().map { day ->
                val amount = transactionDao.getAmountForRangeByType(
                    type = TransactionType.CREDIT,
                    start = day.start,
                    end = day.end
                )
                SalesPoint(day.label, amount.toFloat())
            }
        }
    }

    suspend fun refreshTodaySummary() {
        withContext(Dispatchers.IO) {
            val today = DateUtils.todayRange()
            val sales = transactionDao.getAmountForRangeByType(TransactionType.CREDIT, today.start, today.end)
            val collections = transactionDao.getAmountForRangeByType(TransactionType.PAYMENT, today.start, today.end)
            val outstanding = customerDao.observeCustomers().first().sumOf { it.pendingBalance }
            summaryDao.upsertSummary(
                SummaryEntity(
                    dateKey = DateUtils.todayKey(),
                    dailySales = sales,
                    collections = collections,
                    outstandingDues = outstanding,
                    profitOverview = sales * 0.18
                )
            )
        }
    }
}
