package com.nammaraste.reporter.ui.dashboard

import androidx.lifecycle.*
import com.nammaraste.reporter.data.db.entity.Complaint
import com.nammaraste.reporter.data.repository.ComplaintRepository
import kotlinx.coroutines.launch

class DashboardViewModel(private val repo: ComplaintRepository) : ViewModel() {

    fun getComplaints(userId: Long): LiveData<List<Complaint>> =
        repo.getAllComplaints(userId).asLiveData()

    fun updateStatus(id: Long, status: String) = viewModelScope.launch {
        repo.updateStatus(id, status)
    }
}

class DashboardViewModelFactory(private val repo: ComplaintRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        @Suppress("UNCHECKED_CAST")
        return DashboardViewModel(repo) as T
    }
}
