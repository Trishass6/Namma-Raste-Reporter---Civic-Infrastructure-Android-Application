package com.nammaraste.reporter.ui.dashboard;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u001a\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2 = {"Lcom/nammaraste/reporter/ui/dashboard/DashboardViewModel;", "Landroidx/lifecycle/ViewModel;", "repo", "Lcom/nammaraste/reporter/data/repository/ComplaintRepository;", "(Lcom/nammaraste/reporter/data/repository/ComplaintRepository;)V", "getComplaints", "Landroidx/lifecycle/LiveData;", "", "Lcom/nammaraste/reporter/data/db/entity/Complaint;", "userId", "", "updateStatus", "Lkotlinx/coroutines/Job;", "id", "status", "", "app_debug"})
public final class DashboardViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.nammaraste.reporter.data.repository.ComplaintRepository repo = null;
    
    public DashboardViewModel(@org.jetbrains.annotations.NotNull()
    com.nammaraste.reporter.data.repository.ComplaintRepository repo) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.nammaraste.reporter.data.db.entity.Complaint>> getComplaints(long userId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job updateStatus(long id, @org.jetbrains.annotations.NotNull()
    java.lang.String status) {
        return null;
    }
}