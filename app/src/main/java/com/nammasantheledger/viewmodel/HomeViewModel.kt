package com.nammasantheledger.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nammasantheledger.data.model.DashboardStats
import com.nammasantheledger.data.repository.LedgerRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: LedgerRepository
) : ViewModel() {
    val dashboard: StateFlow<DashboardStats> = repository.observeDashboardStats().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = DashboardStats()
    )

    init {
        viewModelScope.launch {
            repository.seedIfEmpty()
        }
    }
}
