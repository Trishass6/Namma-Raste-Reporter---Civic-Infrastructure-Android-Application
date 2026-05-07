package com.nammaraste.reporter.ui.report

import androidx.lifecycle.*
import com.nammaraste.reporter.data.db.entity.Complaint
import com.nammaraste.reporter.data.repository.ComplaintRepository
import com.nammaraste.reporter.util.TicketIdGenerator
import kotlinx.coroutines.launch

class ReportViewModel(private val repo: ComplaintRepository) : ViewModel() {

    private val _submitState = MutableLiveData<SubmitState>()
    val submitState: LiveData<SubmitState> = _submitState

    fun submitComplaint(
        imageUri: String,
        issueType: String,
        description: String?,
        latitude: Double,
        longitude: Double,
        userId: Long
    ) = viewModelScope.launch {
        _submitState.value = SubmitState.Loading
        val complaint = Complaint(
            imageUri = imageUri,
            issueType = issueType,
            description = description,
            latitude = latitude,
            longitude = longitude,
            status = "Pending",
            userId = userId
        )
        val id = repo.insertComplaint(complaint)
        val ticketId = TicketIdGenerator.generate(id)
        repo.updateTicketId(id, ticketId)
        _submitState.value = SubmitState.Success(ticketId)
    }

    sealed class SubmitState {
        object Loading : SubmitState()
        data class Success(val ticketId: String) : SubmitState()
        data class Error(val message: String) : SubmitState()
    }
}

class ReportViewModelFactory(private val repo: ComplaintRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        @Suppress("UNCHECKED_CAST")
        return ReportViewModel(repo) as T
    }
}
