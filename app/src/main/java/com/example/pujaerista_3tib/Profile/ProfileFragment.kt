package com.example.pujaerista_3tib.Profile

import android.content.Context.MODE_PRIVATE
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.pujaerista_3tib.databinding.FragmentProfileBinding

class ProfileFragment : Fragment() {
    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        loadUserProfile()
        setupListeners()
    }

    private fun loadUserProfile() {
        val sharedPref = requireContext().getSharedPreferences("user_pref", MODE_PRIVATE)
        val savedName = sharedPref.getString("name", null)
            ?: requireActivity().intent.getStringExtra("email")?.substringBefore("@")
            ?: "Puja Erista"
        val cleanName = savedName.trim().ifEmpty { "Puja Erista" }
        val role = sharedPref.getString("role", "Pecinta seni") ?: "Pecinta seni"

        binding.tvProfileName.text = cleanName
        binding.tvProfileRole.text = role
        binding.tvProfileInitial.text = cleanName.first().uppercaseChar().toString()

        binding.switchDarkTheme.isChecked = sharedPref.getBoolean("dark_theme", true)
        binding.switchNewArtNotif.isChecked = sharedPref.getBoolean("new_art_notif", true)
        binding.tvLanguageValue.text = sharedPref.getString("language", "Indonesia") ?: "Indonesia"
    }

    private fun setupListeners() {
        val sharedPref = requireContext().getSharedPreferences("user_pref", MODE_PRIVATE)

        binding.btnBackProfile.setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        binding.btnEditProfile.setOnClickListener {
            Toast.makeText(requireContext(), "Ubah profil diklik", Toast.LENGTH_SHORT).show()
        }

        binding.itemPersonalData.setOnClickListener {
            Toast.makeText(requireContext(), "Profil dan data diri", Toast.LENGTH_SHORT).show()
        }

        binding.itemSecurity.setOnClickListener {
            Toast.makeText(requireContext(), "Keamanan dan kata sandi", Toast.LENGTH_SHORT).show()
        }

        binding.switchDarkTheme.setOnCheckedChangeListener { _, isChecked ->
            sharedPref.edit().putBoolean("dark_theme", isChecked).apply()
            Toast.makeText(
                requireContext(),
                if (isChecked) "Tema gelap aktif" else "Tema gelap nonaktif",
                Toast.LENGTH_SHORT
            ).show()
        }

        binding.itemLanguage.setOnClickListener {
            val currentLang = binding.tvLanguageValue.text.toString()
            val nextLang = if (currentLang == "Indonesia") "English" else "Indonesia"
            binding.tvLanguageValue.text = nextLang
            sharedPref.edit().putString("language", nextLang).apply()
            Toast.makeText(requireContext(), "Bahasa: $nextLang", Toast.LENGTH_SHORT).show()
        }

        binding.switchNewArtNotif.setOnCheckedChangeListener { _, isChecked ->
            sharedPref.edit().putBoolean("new_art_notif", isChecked).apply()
            Toast.makeText(
                requireContext(),
                if (isChecked) "Notifikasi karya baru aktif" else "Notifikasi karya baru nonaktif",
                Toast.LENGTH_SHORT
            ).show()
        }

        binding.itemPrivacyData.setOnClickListener {
            Toast.makeText(requireContext(), "Privasi dan data", Toast.LENGTH_SHORT).show()
        }

        binding.itemAboutAeris.setOnClickListener {
            Toast.makeText(requireContext(), "AERIS ${binding.tvAppVersion.text}", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}