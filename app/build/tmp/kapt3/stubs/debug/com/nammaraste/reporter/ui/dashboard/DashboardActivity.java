package com.nammaraste.reporter.ui.dashboard;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\b\u0010\u0011\u001a\u00020\u0010H\u0002J\u0012\u0010\u0012\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0014J\b\u0010\u0015\u001a\u00020\u0010H\u0014J\b\u0010\u0016\u001a\u00020\u0010H\u0002J\b\u0010\u0017\u001a\u00020\u0010H\u0002J\b\u0010\u0018\u001a\u00020\u0010H\u0002J\u0010\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u0010H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.\u00a2\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u001d"}, d2 = {"Lcom/nammaraste/reporter/ui/dashboard/DashboardActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "adapter", "Lcom/nammaraste/reporter/ui/dashboard/ComplaintAdapter;", "binding", "Lcom/nammaraste/reporter/databinding/ActivityDashboardBinding;", "sessionManager", "Lcom/nammaraste/reporter/util/SessionManager;", "viewModel", "Lcom/nammaraste/reporter/ui/dashboard/DashboardViewModel;", "getViewModel", "()Lcom/nammaraste/reporter/ui/dashboard/DashboardViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "loadComplaints", "", "loadStats", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "setupBottomNav", "setupFab", "setupRecyclerView", "showFragment", "fragment", "Landroidx/fragment/app/Fragment;", "showHomeFragment", "app_debug"})
public final class DashboardActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.nammaraste.reporter.databinding.ActivityDashboardBinding binding;
    private com.nammaraste.reporter.util.SessionManager sessionManager;
    private com.nammaraste.reporter.ui.dashboard.ComplaintAdapter adapter;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy viewModel$delegate = null;
    
    public DashboardActivity() {
        super();
    }
    
    private final com.nammaraste.reporter.ui.dashboard.DashboardViewModel getViewModel() {
        return null;
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void loadStats() {
    }
    
    private final void setupRecyclerView() {
    }
    
    private final void loadComplaints() {
    }
    
    private final void setupBottomNav() {
    }
    
    private final void showHomeFragment() {
    }
    
    private final void showFragment(androidx.fragment.app.Fragment fragment) {
    }
    
    @java.lang.Override()
    protected void onResume() {
    }
    
    private final void setupFab() {
    }
}