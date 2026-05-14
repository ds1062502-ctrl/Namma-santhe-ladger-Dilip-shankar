package com.nammasantheledger.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nammasantheledger.data.model.SalesPoint
import com.nammasantheledger.data.model.SummaryEntity
import com.nammasantheledger.data.repository.LedgerRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@HiltViewModel
class SummaryViewModel @Inject constructor(
    private val repository: LedgerRepository
) : ViewModel() {
    val summaries: StateFlow<List<SummaryEntity>> = repository.observeSummaries().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = emptyList()
    )

    private val _salesPoints = MutableStateFlow<List<SalesPoint>>(emptyList())
    val salesPoints: StateFlow<List<SalesPoint>> = _salesPoints.asStateFlow()

    init {
        refreshCharts()
    }

    fun refreshCharts() {
        viewModelScope.launch {
            _salesPoints.value = repository.getDailySalesPoints()
        }
    }
}
