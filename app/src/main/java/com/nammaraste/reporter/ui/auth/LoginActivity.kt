package com.nammaraste.reporter.ui.auth

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.doAfterTextChanged
import com.google.android.material.snackbar.Snackbar
import com.nammaraste.reporter.NammaRasteApp
import com.nammaraste.reporter.databinding.ActivityLoginBinding
import com.nammaraste.reporter.ui.dashboard.DashboardActivity
import com.nammaraste.reporter.util.SessionManager

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private lateinit var sessionManager: SessionManager
    private var isLoginMode = true

    private val viewModel: AuthViewModel by viewModels {
        AuthViewModelFactory((application as NammaRasteApp).userRepository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        sessionManager = SessionManager(this)

        setupToggle()
        setupButtons()
        observeAuthState()
    }

    private fun setupToggle() {
        binding.tvToggleMode.setOnClickListener {
            isLoginMode = !isLoginMode
            updateUI()
        }
    }

    private fun updateUI() {
        if (isLoginMode) {
            binding.layoutSignupExtra.visibility = View.GONE
            binding.layoutConfirmPassword.visibility = View.GONE
            binding.btnAction.text = "Login"
            binding.tvToggleMode.text = "Don't have an account? Sign Up"
            binding.tvTitle.text = "Welcome Back 👋"
            binding.tvSubtitle.text = "Login to continue reporting"
        } else {
            binding.layoutSignupExtra.visibility = View.VISIBLE
            binding.layoutConfirmPassword.visibility = View.VISIBLE
            binding.btnAction.text = "Create Account"
            binding.tvToggleMode.text = "Already have an account? Login"
            binding.tvTitle.text = "Join Namma Raste 🚦"
            binding.tvSubtitle.text = "Create your account to get started"
        }
        clearErrors()
    }

    private fun setupButtons() {
        binding.btnAction.setOnClickListener {
            if (isLoginMode) performLogin() else performSignUp()
        }
    }

    private fun performLogin() {
        val email = binding.etEmail.text.toString()
        val password = binding.etPassword.text.toString()

        if (!validateLoginFields(email, password)) return
        viewModel.login(email, password)
    }

    private fun performSignUp() {
        val name = binding.etName.text.toString()
        val email = binding.etEmail.text.toString()
        val password = binding.etPassword.text.toString()
        val confirm = binding.etConfirmPassword.text.toString()

        if (!validateSignUpFields(name, email, password, confirm)) return
        viewModel.signUp(name, email, password)
    }

    private fun validateLoginFields(email: String, password: String): Boolean {
        var valid = true
        if (email.isBlank()) { binding.tilEmail.error = "Email required"; valid = false }
        else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.tilEmail.error = "Invalid email"; valid = false
        } else binding.tilEmail.error = null

        if (password.isBlank()) { binding.tilPassword.error = "Password required"; valid = false }
        else binding.tilPassword.error = null
        return valid
    }

    private fun validateSignUpFields(name: String, email: String, password: String, confirm: String): Boolean {
        var valid = true
        if (name.isBlank()) { binding.tilName.error = "Name required"; valid = false }
        else binding.tilName.error = null

        if (email.isBlank()) { binding.tilEmail.error = "Email required"; valid = false }
        else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.tilEmail.error = "Invalid email"; valid = false
        } else binding.tilEmail.error = null

        if (password.length < 6) { binding.tilPassword.error = "Min 6 characters"; valid = false }
        else binding.tilPassword.error = null

        if (confirm != password) { binding.tilConfirmPassword.error = "Passwords don't match"; valid = false }
        else binding.tilConfirmPassword.error = null
        return valid
    }

    private fun clearErrors() {
        binding.tilEmail.error = null
        binding.tilPassword.error = null
        binding.tilName.error = null
        binding.tilConfirmPassword.error = null
    }

    private fun observeAuthState() {
        viewModel.authState.observe(this) { state ->
            when (state) {
                is AuthViewModel.AuthState.Loading -> binding.progressBar.visibility = View.VISIBLE
                is AuthViewModel.AuthState.Success -> {
                    binding.progressBar.visibility = View.GONE
                    sessionManager.saveLoginSession(state.userId)
                    startActivity(Intent(this, DashboardActivity::class.java))
                    finish()
                }
                is AuthViewModel.AuthState.Error -> {
                    binding.progressBar.visibility = View.GONE
                    Snackbar.make(binding.root, state.message, Snackbar.LENGTH_LONG).show()
                }
            }
        }
    }
}
