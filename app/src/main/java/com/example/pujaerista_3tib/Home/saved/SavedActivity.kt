package com.example.pujaerista_3tib.Home.saved

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.example.pujaerista_3tib.Home.detail.DetailActivity
import com.example.pujaerista_3tib.R
import com.example.pujaerista_3tib.databinding.ActivitySavedBinding

class SavedActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySavedBinding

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

        binding.btnBackSaved.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        setupFilterChips()
        setupSavedCards()
    }

    private fun setupFilterChips() {
        val chips = listOf(
            binding.chipSemua to "Semua",
            binding.chipKarya to "Karya",
            binding.chipSeniman to "Seniman"
        )

        fun updateChipState(activeChip: TextView, filterName: String) {
            chips.forEach { (chip, _) ->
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

            when (filterName) {
                "Semua" -> {
                    binding.gridSavedStaggered.visibility = View.VISIBLE
                    binding.fragmentContainer.visibility = View.GONE
                    Toast.makeText(this, "Menampilkan semua koleksi", Toast.LENGTH_SHORT).show()
                }
                "Karya" -> {
                    binding.gridSavedStaggered.visibility = View.VISIBLE
                    binding.fragmentContainer.visibility = View.GONE
                    Toast.makeText(this, "Filter: Karya", Toast.LENGTH_SHORT).show()
                }
                "Seniman" -> {
                    binding.gridSavedStaggered.visibility = View.VISIBLE
                    binding.fragmentContainer.visibility = View.GONE
                    Toast.makeText(this, "Filter: Seniman", Toast.LENGTH_SHORT).show()
                }
            }
        }

        chips.forEach { (chip, filterName) ->
            chip.setOnClickListener {
                updateChipState(chip, filterName)
            }
        }
    }

    private fun setupSavedCards() {
        val savedItems = listOf(
            binding.cardSavedLeft1 to Pair("Between Two Worlds", "Dina Salsabila"),
            binding.cardSavedRight1 to Pair("Harmoni Gelombang", "Rafi Pratama"),
            binding.cardSavedLeft2 to Pair("Neon Geometry", "Nadia Putri"),
            binding.cardSavedRight2 to Pair("The Gate", "Bayu Saputra"),
            binding.cardSavedLeft3 to Pair("Pixel Dreams", "Ayu Lestari"),
            binding.cardSavedRight3 to Pair("Lunar Horizon", "Dimas Aditya")
        )

        savedItems.forEach { (card, artInfo) ->
            card.setOnClickListener {
                val intent = Intent(this, DetailActivity::class.java).apply {
                    putExtra("art_title", artInfo.first)
                    putExtra("art_artist", artInfo.second)
                }
                startActivity(intent)
            }
        }
    }

    // Aktifkan pemanggilan fungsi ini di dalam blok `when (filterName)` jika ingin
    // menampilkan fragment khusus per chip alih-alih grid langsung.
    @Suppress("unused")
    private fun replaceFragment(fragment: Fragment, addToBackStack: Boolean = false) {
        binding.gridSavedStaggered.visibility = View.GONE
        binding.fragmentContainer.visibility = View.VISIBLE
        val transaction = supportFragmentManager.beginTransaction()
            .replace(binding.fragmentContainer.id, fragment)
        if (addToBackStack) transaction.addToBackStack(null)
        transaction.commit()
    }
}