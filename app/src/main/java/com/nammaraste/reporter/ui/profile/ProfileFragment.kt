package com.nammaraste.reporter.ui.profile

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.textfield.TextInputEditText
import com.nammaraste.reporter.NammaRasteApp
import com.nammaraste.reporter.R
import com.nammaraste.reporter.databinding.FragmentProfileBinding
import com.nammaraste.reporter.ui.admin.AdminActivity
import com.nammaraste.reporter.ui.auth.LoginActivity
import com.nammaraste.reporter.util.SessionManager

class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!
    private lateinit var sessionManager: SessionManager

    private val viewModel: ProfileViewModel by viewModels {
        val app = requireActivity().application as NammaRasteApp
        ProfileViewModelFactory(app.userRepository, app.complaintRepository)
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        sessionManager = SessionManager(requireContext())

        viewModel.loadUser(sessionManager.getUserId())

        viewModel.user.observe(viewLifecycleOwner) { user ->
            user?.let {
                binding.tvName.text = it.name
                binding.tvEmail.text = it.email
                val initials = it.name.split(" ").mapNotNull { w -> w.firstOrNull()?.uppercaseChar() }.take(2).joinToString("")
                binding.tvAvatar.text = initials
            }
        }

        viewModel.reportCount.observe(viewLifecycleOwner) { count ->
            binding.tvReportCount.text = "$count Reports Submitted"
        }

        binding.btnEditName.setOnClickListener { showEditNameDialog() }

        binding.btnAdmin.setOnClickListener {
            startActivity(Intent(requireContext(), AdminActivity::class.java))
        }

        binding.btnLogout.setOnClickListener {
            sessionManager.logout()
            startActivity(Intent(requireContext(), LoginActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            })
        }
    }

    private fun showEditNameDialog() {
        val input = TextInputEditText(requireContext()).apply {
            hint = "Enter new name"
            setText(binding.tvName.text)
        }
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Edit Name")
            .setView(input)
            .setPositiveButton("Save") { _, _ ->
                val newName = input.text.toString().trim()
                if (newName.isNotEmpty()) {
                    viewModel.updateName(sessionManager.getUserId(), newName)
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
