
package com.example.pujaerista_3tib.Home.saved

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.pujaerista_3tib.R
import com.example.pujaerista_3tib.databinding.ActivitySavedBinding

class SavedActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySavedBinding

    // Variabel untuk menyimpan ID pengguna yang sedang mengakses halaman
    private var currentUserId: Int = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySavedBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Mengambil ID pengguna
        currentUserId = intent.getIntExtra("user_id", 1)
        binding.btnBackSaved.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
        setupFilterChips()
        if (savedInstanceState == null) {
            showSavedFragment(SavedListFragment.FILTER_SEMUA, binding.chipSemua)
        }
    }

    private fun setupFilterChips() {
        binding.chipSemua.setOnClickListener {
            showSavedFragment(SavedListFragment.FILTER_SEMUA, binding.chipSemua)
        }
        binding.chipKarya.setOnClickListener {
            showSavedFragment(SavedListFragment.FILTER_KARYA, binding.chipKarya)
        }
        binding.chipSeniman.setOnClickListener {
            showSavedFragment(SavedListFragment.FILTER_SENIMAN, binding.chipSeniman)
        }
    }

    private fun showSavedFragment(filterType: String, activeChip: TextView) {
        val allChips = listOf(binding.chipSemua, binding.chipKarya, binding.chipSeniman)
        allChips.forEach { chip ->
            val isSelected = chip.id == activeChip.id
            chip.setBackgroundResource(
                if (isSelected) R.drawable.bg_chip_active
                else R.drawable.bg_chip_inactive
            )

            chip.setTextColor(
                if (isSelected) getColor(android.R.color.black)
                else 0xFFD0D0E4.toInt()
            )
        }

        supportFragmentManager.beginTransaction()
            .replace(
                binding.fragmentContainer.id,
                SavedListFragment.newInstance(currentUserId, filterType)
            )
            .commit()
    }
}
