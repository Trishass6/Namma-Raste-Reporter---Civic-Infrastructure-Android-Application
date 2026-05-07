package com.nammaraste.reporter.ui.dashboard

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.nammaraste.reporter.NammaRasteApp
import com.nammaraste.reporter.R
import com.nammaraste.reporter.databinding.ActivityDashboardBinding
import com.nammaraste.reporter.ui.detail.ComplaintDetailActivity
import com.nammaraste.reporter.ui.feed.FeedFragment
import com.nammaraste.reporter.ui.profile.ProfileFragment
import com.nammaraste.reporter.ui.report.ReportIssueActivity
import com.nammaraste.reporter.util.SessionManager
import kotlinx.coroutines.launch

class DashboardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDashboardBinding
    private lateinit var sessionManager: SessionManager
    private lateinit var adapter: ComplaintAdapter

    private val viewModel: DashboardViewModel by viewModels {
        DashboardViewModelFactory((application as NammaRasteApp).complaintRepository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        sessionManager = SessionManager(this)
        setupRecyclerView()
        setupBottomNav()
        setupFab()
        loadComplaints()
        loadStats()
        showHomeFragment()
    }

    private fun loadStats() {
        val userId = sessionManager.getUserId()
        val repo = (application as NammaRasteApp).complaintRepository
        lifecycleScope.launch {
            binding.tvStatTotal.text = repo.getComplaintCount(userId).toString()
            binding.tvStatPending.text = repo.getComplaintCountByStatus(userId, "Pending").toString()
            binding.tvStatResolved.text = repo.getComplaintCountByStatus(userId, "Resolved").toString()
        }
    }

    private fun setupRecyclerView() {
        adapter = ComplaintAdapter { complaint ->
            val intent = Intent(this, ComplaintDetailActivity::class.java)
            intent.putExtra("complaint_id", complaint.id)
            startActivity(intent)
        }
        binding.rvComplaints.layoutManager = LinearLayoutManager(this)
        binding.rvComplaints.adapter = adapter
    }

    private fun loadComplaints() {
        val userId = sessionManager.getUserId()
        viewModel.getComplaints(userId).observe(this) { complaints ->
            adapter.submitList(complaints)
            binding.layoutEmpty.visibility = if (complaints.isEmpty()) View.VISIBLE else View.GONE
            binding.rvComplaints.visibility = if (complaints.isEmpty()) View.GONE else View.VISIBLE
        }
    }

    private fun setupBottomNav() {
        binding.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> { showHomeFragment(); true }
                R.id.nav_feed -> { showFragment(FeedFragment()); true }
                R.id.nav_profile -> { showFragment(ProfileFragment()); true }
                else -> false
            }
        }
    }

    private fun showHomeFragment() {
        binding.homeContainer.visibility = View.VISIBLE
        binding.fragmentContainer.visibility = View.GONE
        binding.fab.show()
    }

    private fun showFragment(fragment: androidx.fragment.app.Fragment) {
        binding.homeContainer.visibility = View.GONE
        binding.fragmentContainer.visibility = View.VISIBLE
        binding.fab.hide()
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }

    override fun onResume() {
        super.onResume()
        loadStats()
    }

    private fun setupFab() {
        binding.fab.setOnClickListener {
            startActivity(Intent(this, ReportIssueActivity::class.java))
        }
    }
}
