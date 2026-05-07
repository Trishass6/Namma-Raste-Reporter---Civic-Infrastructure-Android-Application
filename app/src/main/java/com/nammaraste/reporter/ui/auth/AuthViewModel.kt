package com.nammaraste.reporter.ui.auth

import androidx.lifecycle.*
import com.nammaraste.reporter.data.db.entity.User
import com.nammaraste.reporter.data.repository.UserRepository
import com.nammaraste.reporter.util.HashUtils
import kotlinx.coroutines.launch

class AuthViewModel(private val repo: UserRepository) : ViewModel() {

    private val _authState = MutableLiveData<AuthState>()
    val authState: LiveData<AuthState> = _authState

    fun login(email: String, password: String) = viewModelScope.launch {
        _authState.value = AuthState.Loading
        val user = repo.getUserByEmail(email.trim().lowercase())
        if (user != null && user.passwordHash == HashUtils.sha256(password)) {
            _authState.value = AuthState.Success(user.id)
        } else {
            _authState.value = AuthState.Error("Invalid email or password")
        }
    }

    fun signUp(name: String, email: String, password: String) = viewModelScope.launch {
        _authState.value = AuthState.Loading
        val existing = repo.getUserByEmail(email.trim().lowercase())
        if (existing != null) {
            _authState.value = AuthState.Error("Email already registered")
            return@launch
        }
        val user = User(
            name = name.trim(),
            email = email.trim().lowercase(),
            passwordHash = HashUtils.sha256(password)
        )
        val id = repo.insertUser(user)
        _authState.value = AuthState.Success(id)
    }

    sealed class AuthState {
        object Loading : AuthState()
        data class Success(val userId: Long) : AuthState()
        data class Error(val message: String) : AuthState()
    }
}

class AuthViewModelFactory(private val repo: UserRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        @Suppress("UNCHECKED_CAST")
        return AuthViewModel(repo) as T
    }
}
