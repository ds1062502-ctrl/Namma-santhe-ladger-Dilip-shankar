package com.nammasantheledger.data.model;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t\u00a2\u0006\u0002\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u00c6\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\tH\u00c6\u0003JQ\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\tH\u00c6\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010!\u001a\u00020\u0006H\u00d6\u0001J\t\u0010\"\u001a\u00020#H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000f\u00a8\u0006$"}, d2 = {"Lcom/nammasantheledger/data/model/DashboardStats;", "", "todaysSales", "", "outstandingDues", "totalCustomers", "", "weeklyCollections", "recentTransactions", "", "Lcom/nammasantheledger/data/model/TransactionWithCustomer;", "pendingCustomers", "Lcom/nammasantheledger/data/model/CustomerEntity;", "(DDIDLjava/util/List;Ljava/util/List;)V", "getOutstandingDues", "()D", "getPendingCustomers", "()Ljava/util/List;", "getRecentTransactions", "getTodaysSales", "getTotalCustomers", "()I", "getWeeklyCollections", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "", "app_debug"})
public final class DashboardStats {
    private final double todaysSales = 0.0;
    private final double outstandingDues = 0.0;
    private final int totalCustomers = 0;
    private final double weeklyCollections = 0.0;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.nammasantheledger.data.model.TransactionWithCustomer> recentTransactions = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.nammasantheledger.data.model.CustomerEntity> pendingCustomers = null;
    
    public DashboardStats(double todaysSales, double outstandingDues, int totalCustomers, double weeklyCollections, @org.jetbrains.annotations.NotNull()
    java.util.List<com.nammasantheledger.data.model.TransactionWithCustomer> recentTransactions, @org.jetbrains.annotations.NotNull()
    java.util.List<com.nammasantheledger.data.model.CustomerEntity> pendingCustomers) {
        super();
    }
    
    public final double getTodaysSales() {
        return 0.0;
    }
    
    public final double getOutstandingDues() {
        return 0.0;
    }
    
    public final int getTotalCustomers() {
        return 0;
    }
    
    public final double getWeeklyCollections() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.nammasantheledger.data.model.TransactionWithCustomer> getRecentTransactions() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.nammasantheledger.data.model.CustomerEntity> getPendingCustomers() {
        return null;
    }
    
    public DashboardStats() {
        super();
    }
    
    public final double component1() {
        return 0.0;
    }
    
    public final double component2() {
        return 0.0;
    }
    
    public final int component3() {
        return 0;
    }
    
    public final double component4() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.nammasantheledger.data.model.TransactionWithCustomer> component5() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.nammasantheledger.data.model.CustomerEntity> component6() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.nammasantheledger.data.model.DashboardStats copy(double todaysSales, double outstandingDues, int totalCustomers, double weeklyCollections, @org.jetbrains.annotations.NotNull()
    java.util.List<com.nammasantheledger.data.model.TransactionWithCustomer> recentTransactions, @org.jetbrains.annotations.NotNull()
    java.util.List<com.nammasantheledger.data.model.CustomerEntity> pendingCustomers) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}