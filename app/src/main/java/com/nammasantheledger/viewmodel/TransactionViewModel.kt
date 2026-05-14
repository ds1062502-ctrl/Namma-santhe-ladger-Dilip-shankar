package com.nammasantheledger.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nammasantheledger.data.model.CustomerEntity
import com.nammasantheledger.data.model.TransactionType
import com.nammasantheledger.data.repository.LedgerRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class TransactionUiState(
    val selectedCustomerId: Long? = null,
    val amountInput: String = "",
    val note: String = "",
    val message: String? = null,
    val isError: Boolean = false
)

@HiltViewModel
class TransactionViewModel @Inject constructor(
    private val repository: LedgerRepository
) : ViewModel() {
    val customers: StateFlow<List<CustomerEntity>> = repository.observeCustomers().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = emptyList()
    )

    private val _uiState = kotlinx.coroutines.flow.MutableStateFlow(TransactionUiState())
    val uiState: StateFlow<TransactionUiState> = _uiState

    fun selectCustomer(customerId: Long) {
        _uiState.value = _uiState.value.copy(selectedCustomerId = customerId)
    }

    fun appendDigit(value: String) {
        val current = _uiState.value.amountInput
        if (value == "." && current.contains(".")) return
        _uiState.value = _uiState.value.copy(amountInput = current + value)
    }

    fun clearAmount() {
        _uiState.value = _uiState.value.copy(amountInput = "")
    }

    fun backspace() {
        val current = _uiState.value.amountInput
        _uiState.value = _uiState.value.copy(amountInput = current.dropLast(1))
    }

    fun updateNote(note: String) {
        _uiState.value = _uiState.value.copy(note = note)
    }

    fun submit(type: TransactionType, onDone: () -> Unit) {
        viewModelScope.launch {
            val customerId = _uiState.value.selectedCustomerId
            if (customerId == null) {
                _uiState.value = _uiState.value.copy(message = "Please choose a customer first.", isError = true)
                return@launch
            }
            val amount = _uiState.value.amountInput.toDoubleOrNull()
            if (amount == null || amount <= 0) {
                _uiState.value = _uiState.value.copy(message = "Enter a valid amount.", isError = true)
                return@launch
            }
            repository.addTransaction(customerId, amount, type, _uiState.value.note)
            _uiState.value = TransactionUiState(
                selectedCustomerId = customerId,
                message = if (type == TransactionType.CREDIT) "Udari added successfully." else "Payment recorded successfully.",
                isError = false
            )
            onDone()
        }
    }

    fun clearMessage() {
        _uiState.value = _uiState.value.copy(message = null, isError = false)
    }
}
