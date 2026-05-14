package com.nammasantheledger.viewmodel;

import androidx.lifecycle.ViewModel;
import com.nammasantheledger.data.model.SalesPoint;
import com.nammasantheledger.data.model.SummaryEntity;
import com.nammasantheledger.data.repository.LedgerRepository;
import dagger.hilt.android.lifecycle.HiltViewModel;
import javax.inject.Inject;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\u0010\u001a\u00020\u0011R\u001a\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00070\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\f\u00a8\u0006\u0012"}, d2 = {"Lcom/nammasantheledger/viewmodel/SummaryViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/nammasantheledger/data/repository/LedgerRepository;", "(Lcom/nammasantheledger/data/repository/LedgerRepository;)V", "_salesPoints", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/nammasantheledger/data/model/SalesPoint;", "salesPoints", "Lkotlinx/coroutines/flow/StateFlow;", "getSalesPoints", "()Lkotlinx/coroutines/flow/StateFlow;", "summaries", "Lcom/nammasantheledger/data/model/SummaryEntity;", "getSummaries", "refreshCharts", "", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class SummaryViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.nammasantheledger.data.repository.LedgerRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.nammasantheledger.data.model.SummaryEntity>> summaries = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.util.List<com.nammasantheledger.data.model.SalesPoint>> _salesPoints = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.nammasantheledger.data.model.SalesPoint>> salesPoints = null;
    
    @javax.inject.Inject()
    public SummaryViewModel(@org.jetbrains.annotations.NotNull()
    com.nammasantheledger.data.repository.LedgerRepository repository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.nammasantheledger.data.model.SummaryEntity>> getSummaries() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.nammasantheledger.data.model.SalesPoint>> getSalesPoints() {
        return null;
    }
    
    public final void refreshCharts() {
    }
}