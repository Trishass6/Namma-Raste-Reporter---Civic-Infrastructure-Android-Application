package com.nammaraste.reporter.ui.profile;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u0016\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0018R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2 = {"Lcom/nammaraste/reporter/ui/profile/ProfileViewModel;", "Landroidx/lifecycle/ViewModel;", "userRepo", "Lcom/nammaraste/reporter/data/repository/UserRepository;", "complaintRepo", "Lcom/nammaraste/reporter/data/repository/ComplaintRepository;", "(Lcom/nammaraste/reporter/data/repository/UserRepository;Lcom/nammaraste/reporter/data/repository/ComplaintRepository;)V", "_reportCount", "Landroidx/lifecycle/MutableLiveData;", "", "_user", "Lcom/nammaraste/reporter/data/db/entity/User;", "reportCount", "Landroidx/lifecycle/LiveData;", "getReportCount", "()Landroidx/lifecycle/LiveData;", "user", "getUser", "loadUser", "Lkotlinx/coroutines/Job;", "userId", "", "updateName", "name", "", "app_debug"})
public final class ProfileViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.nammaraste.reporter.data.repository.UserRepository userRepo = null;
    @org.jetbrains.annotations.NotNull()
    private final com.nammaraste.reporter.data.repository.ComplaintRepository complaintRepo = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.nammaraste.reporter.data.db.entity.User> _user = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.nammaraste.reporter.data.db.entity.User> user = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.lang.Integer> _reportCount = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.lang.Integer> reportCount = null;
    
    public ProfileViewModel(@org.jetbrains.annotations.NotNull()
    com.nammaraste.reporter.data.repository.UserRepository userRepo, @org.jetbrains.annotations.NotNull()
    com.nammaraste.reporter.data.repository.ComplaintRepository complaintRepo) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.nammaraste.reporter.data.db.entity.User> getUser() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.lang.Integer> getReportCount() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job loadUser(long userId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job updateName(long userId, @org.jetbrains.annotations.NotNull()
    java.lang.String name) {
        return null;
    }
}