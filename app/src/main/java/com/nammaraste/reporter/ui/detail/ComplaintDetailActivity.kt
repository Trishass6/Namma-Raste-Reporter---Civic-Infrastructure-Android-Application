package com.nammaraste.reporter.ui.detail

import android.net.Uri
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.nammaraste.reporter.NammaRasteApp
import com.nammaraste.reporter.R
import com.nammaraste.reporter.databinding.ActivityComplaintDetailBinding
import com.nammaraste.reporter.util.DateUtils
import kotlinx.coroutines.launch

class ComplaintDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityComplaintDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityComplaintDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Ticket Detail"

        val complaintId = intent.getLongExtra("complaint_id", -1L)
        if (complaintId != -1L) loadComplaint(complaintId)
    }

    private fun loadComplaint(id: Long) {
        val repo = (application as NammaRasteApp).complaintRepository
        lifecycleScope.launch {
            val complaint = repo.getComplaintById(id) ?: return@launch
            with(binding) {
                tvTicketId.text = complaint.ticketId
                tvIssueType.text = complaint.issueType
                tvLocation.text = "${String.format("%.4f", complaint.latitude)}, ${String.format("%.4f", complaint.longitude)}"
                tvTimestamp.text = DateUtils.formatTimestamp(complaint.timestamp)
                tvDescription.text = complaint.description ?: "No description provided"
                tvStatus.text = complaint.status

                val issueEmoji = when (complaint.issueType) {
                    "Pothole" -> "🕳️"
                    "Streetlight" -> "💡"
                    "Garbage" -> "🗑️"
                    else -> "⚠️"
                }
                tvIssueEmoji.text = issueEmoji

                if (complaint.imageUri.isNotEmpty()) {
                    Glide.with(ivComplaintImage)
                        .load(Uri.parse(complaint.imageUri))
                        .centerCrop()
                        .placeholder(R.drawable.ic_image_placeholder)
                        .into(ivComplaintImage)
                }

                updateStatusStepper(complaint.status)
            }
        }
    }

    private fun updateStatusStepper(status: String) {
        val activeColor = ContextCompat.getColor(this, R.color.primary)
        val inactiveColor = ContextCompat.getColor(this, R.color.text_secondary)
        val pendingColor = ContextCompat.getColor(this, R.color.status_pending)
        val progressColor = ContextCompat.getColor(this, R.color.status_in_progress)
        val resolvedColor = ContextCompat.getColor(this, R.color.status_resolved)

        when (status) {
            "Pending" -> {
                binding.stepPending.setCardBackgroundColor(pendingColor)
                binding.stepInProgress.setCardBackgroundColor(inactiveColor)
                binding.stepResolved.setCardBackgroundColor(inactiveColor)
                binding.line1.setBackgroundColor(inactiveColor)
                binding.line2.setBackgroundColor(inactiveColor)
            }
            "In Progress" -> {
                binding.stepPending.setCardBackgroundColor(pendingColor)
                binding.stepInProgress.setCardBackgroundColor(progressColor)
                binding.stepResolved.setCardBackgroundColor(inactiveColor)
                binding.line1.setBackgroundColor(progressColor)
                binding.line2.setBackgroundColor(inactiveColor)
            }
            "Resolved" -> {
                binding.stepPending.setCardBackgroundColor(resolvedColor)
                binding.stepInProgress.setCardBackgroundColor(resolvedColor)
                binding.stepResolved.setCardBackgroundColor(resolvedColor)
                binding.line1.setBackgroundColor(resolvedColor)
                binding.line2.setBackgroundColor(resolvedColor)
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean { finish(); return true }
}
