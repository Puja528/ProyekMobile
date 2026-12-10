package com.example.pujaerista_3tib.Home

import android.content.Context.MODE_PRIVATE
import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.pujaerista_3tib.Home.detail.DetailActivity
import com.example.pujaerista_3tib.Home.explore.ExploreActivity
import com.example.pujaerista_3tib.Home.saved.SavedActivity
import com.example.pujaerista_3tib.Onboarding.NotificationActivity
import com.example.pujaerista_3tib.R
import com.example.pujaerista_3tib.databinding.FragmentHomeBinding


class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val sharedPref = requireContext().getSharedPreferences("user_pref", MODE_PRIVATE)
        val savedName = sharedPref.getString("name", null)
        val user = requireActivity().intent.getStringExtra("email")
        val pass = requireActivity().intent.getStringExtra("password")
        val umur = requireActivity().intent.getIntExtra("umur", 0)
        Log.e("Hasil", "umur $umur")

        val displayName = savedName?.takeIf { it.isNotBlank() }
            ?: user?.substringBefore("@")?.takeIf { it.isNotBlank() }
            ?: "Puja"
        binding.tvGreeting.text = "Halo, $displayName ✨"

        setupCategorySelection()
        setupSearch()
        setupActions()
    }

    private fun setupCategorySelection() {
        val categories = listOf(
            binding.catSemua to "Semua",
            binding.catDigitalArt to "Digital Art",
            binding.catIlustrasi to "Ilustrasi",
            binding.catFotografi to "Fotografi"
        )

        fun updateActiveCategory(selectedView: View) {
            categories.forEach { (container, _) ->
                val isSelected = container.id == selectedView.id
                val iconBox = container.getChildAt(0)
                iconBox.setBackgroundResource(
                    if (isSelected) R.drawable.bg_cat_icon_active
                    else R.drawable.bg_cat_icon_inactive
                )
            }
        }

        categories.forEach { (container, categoryName) ->
            container.setOnClickListener {
                updateActiveCategory(it)
                Toast.makeText(requireContext(), "Kategori: $categoryName", Toast.LENGTH_SHORT).show()
                // Tambahkan logika filter karya berdasarkan `categoryName` di sini
            }
        }
    }

    private fun setupSearch() {
        binding.etSearch.setOnEditorActionListener { v, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                val query = v.text.toString().trim()
                Toast.makeText(requireContext(), "Cari: $query", Toast.LENGTH_SHORT).show()
                true
            } else {
                false
            }
        }

        binding.etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                // Filter daftar karya secara langsung berdasarkan s.toString()
            }
            override fun afterTextChanged(s: Editable?) = Unit
        })
    }

    private fun setupActions() {
        val currentUserId = 1

        binding.btnNotification.setOnClickListener {
            startActivity(Intent(requireContext(), NotificationActivity::class.java))
        }

        binding.btnJelajahi.setOnClickListener {
            startActivity(Intent(requireContext(), ExploreActivity::class.java))
        }

        binding.tvSeeAll.setOnClickListener {
            val intent = Intent(requireContext(), SavedActivity::class.java).apply {
                putExtra("user_id", currentUserId)
            }
            startActivity(intent)
        }

        binding.cardArt1.setOnClickListener {
            openDetail(
                karyaId = 1,
                title = "Between Two Worlds",
                artist = "Dina Salsabila",
                category = "Digital Art"
            )
        }
        binding.cardArt2.setOnClickListener {
            openDetail(
                karyaId = 2,
                title = "Neon Geometry",
                artist = "Rafi Pratama",
                category = "3D CGI"
            )
        }
        binding.cardArt3.setOnClickListener {
            openDetail(
                karyaId = 3,
                title = "The Gate",
                artist = "Nadia Putri",
                category = "Ilustrasi"
            )
        }
    }

    private fun openDetail(karyaId: Int, title: String, artist: String, category: String) {
        val intent = Intent(requireContext(), DetailActivity::class.java).apply {
            putExtra("user_id", 1)
            putExtra("karya_id", karyaId)
            putExtra("art_title", title)
            putExtra("art_artist", artist)
            putExtra("art_category", category)
        }
        startActivity(intent)
    }

    private fun openDetail(title: String, artist: String) {
        val intent = Intent(requireContext(), DetailActivity::class.java).apply {
            putExtra("art_title", title)
            putExtra("art_artist", artist)
        }
        startActivity(intent)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}