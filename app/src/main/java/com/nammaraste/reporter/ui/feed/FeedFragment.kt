package com.nammaraste.reporter.ui.feed

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.nammaraste.reporter.NammaRasteApp
import com.nammaraste.reporter.databinding.FragmentFeedBinding
import kotlinx.coroutines.launch

class FeedFragment : Fragment() {

    private var _binding: FragmentFeedBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentFeedBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        loadStats()
    }

    private fun loadStats() {
        val app = requireActivity().application as NammaRasteApp
        
        lifecycleScope.launch {
            val total = app.complaintRepository.getTotalComplaintCount()
            val resolved = app.complaintRepository.getTotalComplaintCountByStatus("Resolved")
            val pending = app.complaintRepository.getTotalComplaintCountByStatus("Pending")
            val inProgress = app.complaintRepository.getTotalComplaintCountByStatus("In Progress")

            binding.tvTotalReports.text = total.toString()
            binding.tvResolved.text = resolved.toString()
            binding.tvPending.text = pending.toString()
            binding.tvInProgress.text = inProgress.toString()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
