package com.nammaraste.reporter.ui.admin

import androidx.lifecycle.*
import com.nammaraste.reporter.data.db.entity.Complaint
import com.nammaraste.reporter.data.repository.ComplaintRepository
import kotlinx.coroutines.launch

class AdminViewModel(private val repo: ComplaintRepository) : ViewModel() {

    val allComplaints: LiveData<List<Complaint>> = repo.getAllComplaintsAdmin().asLiveData()

    fun updateStatus(id: Long, status: String) = viewModelScope.launch {
        repo.updateStatus(id, status)
    }
}

class AdminViewModelFactory(private val repo: ComplaintRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        @Suppress("UNCHECKED_CAST")
        return AdminViewModel(repo) as T
    }
}
