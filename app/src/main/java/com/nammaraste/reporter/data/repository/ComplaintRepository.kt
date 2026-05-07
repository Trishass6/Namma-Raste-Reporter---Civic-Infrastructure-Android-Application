package com.nammaraste.reporter.data.repository

import com.nammaraste.reporter.data.db.dao.ComplaintDao
import com.nammaraste.reporter.data.db.entity.Complaint
import kotlinx.coroutines.flow.Flow

class ComplaintRepository(private val dao: ComplaintDao) {

    fun getAllComplaints(userId: Long): Flow<List<Complaint>> = dao.getAllComplaints(userId)

    fun getAllComplaintsAdmin(): Flow<List<Complaint>> = dao.getAllComplaintsAdmin()

    suspend fun insertComplaint(complaint: Complaint): Long = dao.insertComplaint(complaint)

    suspend fun getComplaintById(id: Long): Complaint? = dao.getComplaintById(id)

    suspend fun updateStatus(id: Long, status: String) = dao.updateStatus(id, status)

    suspend fun getComplaintCount(userId: Long): Int = dao.getComplaintCount(userId)

    suspend fun getComplaintCountByStatus(userId: Long, status: String): Int =
        dao.getComplaintCountByStatus(userId, status)

    suspend fun getTotalComplaintCount(): Int = dao.getTotalComplaintCount()

    suspend fun getTotalComplaintCountByStatus(status: String): Int =
        dao.getTotalComplaintCountByStatus(status)

    suspend fun updateTicketId(id: Long, ticketId: String) = dao.updateTicketId(id, ticketId)
}
