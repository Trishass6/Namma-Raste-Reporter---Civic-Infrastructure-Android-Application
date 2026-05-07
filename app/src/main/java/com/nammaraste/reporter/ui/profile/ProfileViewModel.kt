package com.nammaraste.reporter.ui.profile

import androidx.lifecycle.*
import com.nammaraste.reporter.data.db.entity.User
import com.nammaraste.reporter.data.repository.ComplaintRepository
import com.nammaraste.reporter.data.repository.UserRepository
import kotlinx.coroutines.launch

class ProfileViewModel(
    private val userRepo: UserRepository,
    private val complaintRepo: ComplaintRepository
) : ViewModel() {

    private val _user = MutableLiveData<User?>()
    val user: LiveData<User?> = _user

    private val _reportCount = MutableLiveData<Int>()
    val reportCount: LiveData<Int> = _reportCount

    fun loadUser(userId: Long) = viewModelScope.launch {
        _user.value = userRepo.getUserById(userId)
        _reportCount.value = complaintRepo.getComplaintCount(userId)
    }

    fun updateName(userId: Long, name: String) = viewModelScope.launch {
        userRepo.updateName(userId, name)
        _user.value = userRepo.getUserById(userId)
    }
}

class ProfileViewModelFactory(
    private val userRepo: UserRepository,
    private val complaintRepo: ComplaintRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        @Suppress("UNCHECKED_CAST")
        return ProfileViewModel(userRepo, complaintRepo) as T
    }
}
