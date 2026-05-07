package com.nammaraste.reporter.data.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "complaints")
data class Complaint(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val ticketId: String = "",
    val imageUri: String = "",
    val issueType: String = "",
    val description: String? = null,
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val status: String = "Pending",
    val timestamp: Long = System.currentTimeMillis(),
    val userId: Long = 0
)

enum class ComplaintStatus(val displayName: String) {
    PENDING("Pending"),
    IN_PROGRESS("In Progress"),
    RESOLVED("Resolved")
}

enum class IssueType(val displayName: String, val emoji: String) {
    POTHOLE("Pothole", "🕳️"),
    STREETLIGHT("Streetlight", "💡"),
    GARBAGE("Garbage", "🗑️")
}
