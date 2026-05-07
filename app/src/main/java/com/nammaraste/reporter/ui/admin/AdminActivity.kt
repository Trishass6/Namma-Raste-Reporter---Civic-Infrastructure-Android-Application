package com.nammaraste.reporter.ui.admin

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.nammaraste.reporter.NammaRasteApp
import com.nammaraste.reporter.databinding.ActivityAdminBinding
import com.nammaraste.reporter.ui.dashboard.ComplaintAdapter
import com.nammaraste.reporter.util.NotificationHelper

class AdminActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAdminBinding
    private val viewModel: AdminViewModel by viewModels {
        AdminViewModelFactory((application as NammaRasteApp).complaintRepository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAdminBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbar.setNavigationOnClickListener { finish() }

        val adapter = ComplaintAdapter { complaint ->
            showStatusUpdateDialog(complaint.id, complaint.ticketId)
        }

        binding.rvAdminComplaints.layoutManager = LinearLayoutManager(this)
        binding.rvAdminComplaints.adapter = adapter

        viewModel.allComplaints.observe(this) { reports ->
            adapter.submitList(reports)
        }
    }

    private fun showStatusUpdateDialog(reportId: Long, ticketId: String) {
        val statuses = arrayOf("Pending", "In Progress", "Resolved")
        AlertDialog.Builder(this)
            .setTitle("Update Status for $ticketId")
            .setItems(statuses) { _, which ->
                val newStatus = statuses[which]
                viewModel.updateStatus(reportId, newStatus)
                NotificationHelper.showStatusNotification(this, ticketId, newStatus)
            }
            .show()
    }
}
