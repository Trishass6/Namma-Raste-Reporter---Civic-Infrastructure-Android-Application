package com.nammaraste.reporter.ui.auth;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\b\u0010\u0011\u001a\u00020\u0010H\u0002J\u0012\u0010\u0012\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0014J\b\u0010\u0015\u001a\u00020\u0010H\u0002J\b\u0010\u0016\u001a\u00020\u0010H\u0002J\b\u0010\u0017\u001a\u00020\u0010H\u0002J\b\u0010\u0018\u001a\u00020\u0010H\u0002J\b\u0010\u0019\u001a\u00020\u0010H\u0002J\u0018\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002J(\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001cH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.\u00a2\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f\u00a8\u0006!"}, d2 = {"Lcom/nammaraste/reporter/ui/auth/LoginActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lcom/nammaraste/reporter/databinding/ActivityLoginBinding;", "isLoginMode", "", "sessionManager", "Lcom/nammaraste/reporter/util/SessionManager;", "viewModel", "Lcom/nammaraste/reporter/ui/auth/AuthViewModel;", "getViewModel", "()Lcom/nammaraste/reporter/ui/auth/AuthViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "clearErrors", "", "observeAuthState", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "performLogin", "performSignUp", "setupButtons", "setupToggle", "updateUI", "validateLoginFields", "email", "", "password", "validateSignUpFields", "name", "confirm", "app_debug"})
public final class LoginActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.nammaraste.reporter.databinding.ActivityLoginBinding binding;
    private com.nammaraste.reporter.util.SessionManager sessionManager;
    private boolean isLoginMode = true;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy viewModel$delegate = null;
    
    public LoginActivity() {
        super();
    }
    
    private final com.nammaraste.reporter.ui.auth.AuthViewModel getViewModel() {
        return null;
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void setupToggle() {
    }
    
    private final void updateUI() {
    }
    
    private final void setupButtons() {
    }
    
    private final void performLogin() {
    }
    
    private final void performSignUp() {
    }
    
    private final boolean validateLoginFields(java.lang.String email, java.lang.String password) {
        return false;
    }
    
    private final boolean validateSignUpFields(java.lang.String name, java.lang.String email, java.lang.String password, java.lang.String confirm) {
        return false;
    }
    
    private final void clearErrors() {
    }
    
    private final void observeAuthState() {
    }
}