package com.nammaraste.reporter.ui.dashboard

import android.net.Uri
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.nammaraste.reporter.R
import com.nammaraste.reporter.data.db.entity.Complaint
import com.nammaraste.reporter.databinding.ItemComplaintCardBinding
import com.nammaraste.reporter.util.DateUtils

class ComplaintAdapter(
    private val onClick: (Complaint) -> Unit
) : ListAdapter<Complaint, ComplaintAdapter.ViewHolder>(DiffCallback) {

    inner class ViewHolder(private val binding: ItemComplaintCardBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(complaint: Complaint) {
            binding.tvIssueType.text = complaint.issueType
            binding.tvLocation.text = "📍 Place: ${String.format("%.4f", complaint.latitude)}, ${String.format("%.4f", complaint.longitude)}"
            binding.tvTimestamp.text = DateUtils.formatTimestamp(complaint.timestamp)
            binding.tvTicketId.text = "ID: ${complaint.ticketId}"
            binding.tvStatus.text = complaint.status.uppercase()

            val (bgColor, textColor) = when (complaint.status) {
                "Pending" -> Pair(R.color.status_pending_bg, R.color.status_pending)
                "In Progress" -> Pair(R.color.status_in_progress_bg, R.color.status_in_progress)
                "Resolved" -> Pair(R.color.status_resolved_bg, R.color.status_resolved)
                else -> Pair(R.color.status_pending_bg, R.color.status_pending)
            }
            binding.tvStatus.backgroundTintList =
                ContextCompat.getColorStateList(binding.root.context, bgColor)
            binding.tvStatus.setTextColor(ContextCompat.getColor(binding.root.context, textColor))

            val issueEmoji = when (complaint.issueType) {
                "Pothole" -> "🕳️"
                "Streetlight" -> "💡"
                "Garbage" -> "🗑️"
                else -> "⚠️"
            }
            binding.tvIssueEmoji.text = issueEmoji

            if (complaint.imageUri.isNotEmpty()) {
                Glide.with(binding.ivThumbnail)
                    .load(Uri.parse(complaint.imageUri))
                    .centerCrop()
                    .placeholder(R.drawable.ic_image_placeholder)
                    .into(binding.ivThumbnail)
            } else {
                binding.ivThumbnail.setImageResource(R.drawable.ic_image_placeholder)
            }

            binding.root.setOnClickListener { onClick(complaint) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemComplaintCardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) = holder.bind(getItem(position))

    companion object DiffCallback : DiffUtil.ItemCallback<Complaint>() {
        override fun areItemsTheSame(a: Complaint, b: Complaint) = a.id == b.id
        override fun areContentsTheSame(a: Complaint, b: Complaint) = a == b
    }
}
