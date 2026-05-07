package com.nammaraste.reporter.data.db.dao

import androidx.room.*
import com.nammaraste.reporter.data.db.entity.Complaint
import kotlinx.coroutines.flow.Flow

@Dao
interface ComplaintDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertComplaint(complaint: Complaint): Long

    @Query("SELECT * FROM complaints WHERE userId = :userId ORDER BY timestamp DESC")
    fun getAllComplaints(userId: Long): Flow<List<Complaint>>

    @Query("SELECT * FROM complaints ORDER BY timestamp DESC")
    fun getAllComplaintsAdmin(): Flow<List<Complaint>>

    @Query("SELECT * FROM complaints WHERE id = :id")
    suspend fun getComplaintById(id: Long): Complaint?

    @Query("UPDATE complaints SET status = :status WHERE id = :id")
    suspend fun updateStatus(id: Long, status: String)

    @Query("SELECT COUNT(*) FROM complaints WHERE userId = :userId")
    suspend fun getComplaintCount(userId: Long): Int

    @Query("SELECT COUNT(*) FROM complaints WHERE userId = :userId AND status = :status")
    suspend fun getComplaintCountByStatus(userId: Long, status: String): Int

    @Query("SELECT COUNT(*) FROM complaints")
    suspend fun getTotalComplaintCount(): Int

    @Query("SELECT COUNT(*) FROM complaints WHERE status = :status")
    suspend fun getTotalComplaintCountByStatus(status: String): Int

    @Query("UPDATE complaints SET ticketId = :ticketId WHERE id = :id")
    suspend fun updateTicketId(id: Long, ticketId: String)
}
