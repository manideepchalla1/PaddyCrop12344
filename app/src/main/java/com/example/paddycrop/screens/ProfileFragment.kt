package com.example.paddycrop.screens
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.paddycrop.R
import com.example.paddycrop.databinding.FragmentProfileBinding
import com.example.paddycrop.databinding.ItemProfileEditProfileBinding
import com.example.paddycrop.databinding.ItemProfileHelpBinding
import com.example.paddycrop.databinding.ItemProfileSavedScansBinding
import com.example.paddycrop.databinding.ItemProfileSettingsBinding

class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.tvProfileName.text = getString(R.string.sample_profile_name)
        binding.tvProfileLocation.text = getString(R.string.sample_profile_location)
        binding.tvProfilePhone.text = getString(R.string.sample_profile_phone)

        setupOptionRows()
        setupLogout()
    }

    private fun setupOptionRows() {
        // Saved Scans
        val saved = ItemProfileSavedScansBinding.bind(binding.rowSavedScans.root)
        saved.cardProfileSavedScans.setOnClickListener {
            startActivity(Intent(requireContext(), SavedScansActivity::class.java))
        }

        // Edit Profile
        val edit = ItemProfileEditProfileBinding.bind(binding.rowEditProfile.root)
        edit.cardProfileEditProfile.setOnClickListener {
            startActivity(Intent(requireContext(), EditProfileActivity::class.java))
        }

        // Settings
        val settings = ItemProfileSettingsBinding.bind(binding.rowSettings.root)
        settings.cardProfileSettings.setOnClickListener {
            startActivity(Intent(requireContext(), SettingsActivity::class.java))
        }

        // Help / FAQ
        val help = ItemProfileHelpBinding.bind(binding.rowHelpFaq.root)
        help.cardProfileHelpFaq.setOnClickListener {
            // TODO: startActivity(Intent(requireContext(), HelpFaqActivity::class.java))
        }
    }

    private fun setupLogout() {
        binding.layoutLogoutRow.setOnClickListener {
            // TODO: clear session and navigate to Login
            // startActivity(Intent(requireContext(), LoginActivity::class.java))
            // requireActivity().finish()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
