package com.nammasantheledger.viewmodel;

import androidx.lifecycle.ViewModel;
import com.nammasantheledger.data.model.CustomerEntity;
import com.nammasantheledger.data.model.TransactionType;
import com.nammasantheledger.data.repository.LedgerRepository;
import dagger.hilt.android.lifecycle.HiltViewModel;
import javax.inject.Inject;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0011J\u0006\u0010\u0015\u001a\u00020\u0011J\u0006\u0010\u0016\u001a\u00020\u0011J\u000e\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0019J\u001c\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00110\u001eJ\u000e\u0010\u001f\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u0013R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r\u00a8\u0006!"}, d2 = {"Lcom/nammasantheledger/viewmodel/TransactionViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/nammasantheledger/data/repository/LedgerRepository;", "(Lcom/nammasantheledger/data/repository/LedgerRepository;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/nammasantheledger/viewmodel/TransactionUiState;", "customers", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lcom/nammasantheledger/data/model/CustomerEntity;", "getCustomers", "()Lkotlinx/coroutines/flow/StateFlow;", "uiState", "getUiState", "appendDigit", "", "value", "", "backspace", "clearAmount", "clearMessage", "selectCustomer", "customerId", "", "submit", "type", "Lcom/nammasantheledger/data/model/TransactionType;", "onDone", "Lkotlin/Function0;", "updateNote", "note", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class TransactionViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.nammasantheledger.data.repository.LedgerRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.nammasantheledger.data.model.CustomerEntity>> customers = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.nammasantheledger.viewmodel.TransactionUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.nammasantheledger.viewmodel.TransactionUiState> uiState = null;
    
    @javax.inject.Inject()
    public TransactionViewModel(@org.jetbrains.annotations.NotNull()
    com.nammasantheledger.data.repository.LedgerRepository repository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.nammasantheledger.data.model.CustomerEntity>> getCustomers() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.nammasantheledger.viewmodel.TransactionUiState> getUiState() {
        return null;
    }
    
    public final void selectCustomer(long customerId) {
    }
    
    public final void appendDigit(@org.jetbrains.annotations.NotNull()
    java.lang.String value) {
    }
    
    public final void clearAmount() {
    }
    
    public final void backspace() {
    }
    
    public final void updateNote(@org.jetbrains.annotations.NotNull()
    java.lang.String note) {
    }
    
    public final void submit(@org.jetbrains.annotations.NotNull()
    com.nammasantheledger.data.model.TransactionType type, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onDone) {
    }
    
    public final void clearMessage() {
    }
}