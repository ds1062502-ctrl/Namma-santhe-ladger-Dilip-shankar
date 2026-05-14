package com.nammasantheledger.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nammasantheledger.data.model.CustomerEntity
import com.nammasantheledger.data.model.TransactionEntity
import com.nammasantheledger.data.repository.LedgerRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class CustomerFormState(
    val name: String = "",
    val mobileNumber: String = "",
    val shopName: String = "",
    val villageName: String = "",
    val notes: String = ""
)

data class CustomerUiState(
    val message: String? = null,
    val isError: Boolean = false
)

@HiltViewModel
class CustomersViewModel @Inject constructor(
    private val repository: LedgerRepository
) : ViewModel() {
    private val searchQuery = MutableStateFlow("")
    private val _form = MutableStateFlow(CustomerFormState())
    val form: StateFlow<CustomerFormState> = _form.asStateFlow()
    val query: StateFlow<String> = searchQuery.asStateFlow()
    private val _uiState = MutableStateFlow(CustomerUiState())
    val uiState: StateFlow<CustomerUiState> = _uiState.asStateFlow()

    val customers = searchQuery.flatMapLatest { repository.observeCustomers(it) }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = emptyList()
    )

    fun updateSearch(query: String) {
        searchQuery.value = query
    }

    fun updateForm(transform: (CustomerFormState) -> CustomerFormState) {
        _form.value = transform(_form.value)
    }

    fun addCustomer(onDone: () -> Unit) {
        viewModelScope.launch {
            val data = _form.value
            if (data.name.isBlank() || data.mobileNumber.isBlank()) {
                _uiState.value = CustomerUiState("Customer name and mobile number are required.", true)
                return@launch
            }
            repository.addCustomer(
                CustomerEntity(
                    name = data.name,
                    mobileNumber = data.mobileNumber,
                    shopName = data.shopName,
                    villageName = data.villageName,
                    notes = data.notes
                )
            )
            _form.value = CustomerFormState()
            _uiState.value = CustomerUiState("Customer added successfully.", false)
            onDone()
        }
    }

    fun showMessage(message: String) {
        _uiState.value = CustomerUiState(message, false)
    }

    fun clearMessage() {
        _uiState.value = CustomerUiState()
    }

    fun customer(customerId: Long): StateFlow<CustomerEntity?> {
        return repository.observeCustomer(customerId).stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = null
        )
    }

    fun ledger(customerId: Long): StateFlow<List<TransactionEntity>> {
        return repository.observeCustomerLedger(customerId).stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )
    }
}
