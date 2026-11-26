package com.example.pujaerista_3tib.Home.explore

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.view.inputmethod.EditorInfo
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.pujaerista_3tib.Home.detail.DetailActivity
import com.example.pujaerista_3tib.R
import com.example.pujaerista_3tib.databinding.ActivityExploreBinding

class ExploreActivity : AppCompatActivity() {
    private lateinit var binding: ActivityExploreBinding
    private var selectedFilter = "Semua"

    private data class CategoryCardItem(
        val cardView: View,
        val title: String,
        val filterGroup: String
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityExploreBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupFilterChips()
        setupSearch()
        setupCategoryCards()
    }

    private fun setupFilterChips() {
        val chips = listOf(
            binding.chipSemua to "Semua",
            binding.chipDigitalArt to "Digital Art",
            binding.chipIlustrasi to "Ilustrasi",
            binding.chipFoto to "Foto"
        )

        fun updateChipState(activeChip: TextView, filterName: String) {
            selectedFilter = filterName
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
            applyFilters()
        }

        chips.forEach { (chip, filterName) ->
            chip.setOnClickListener {
                updateChipState(chip, filterName)
                Toast.makeText(this, "Filter: $filterName", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun setupSearch() {
        binding.etSearchCategory.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                applyFilters()
            }
            override fun afterTextChanged(s: Editable?) = Unit
        })

        binding.etSearchCategory.setOnEditorActionListener { v, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                val query = v.text.toString().trim()
                Toast.makeText(this, "Cari kategori: $query", Toast.LENGTH_SHORT).show()
                applyFilters()
                true
            } else {
                false
            }
        }
    }

    private fun applyFilters() {
        val query = binding.etSearchCategory.text.toString().trim().lowercase()
        val cards = getCategoryCards()

        cards.forEach { item ->
            val matchesFilter = when (selectedFilter) {
                "Semua" -> true
                "Foto" -> item.filterGroup == "Fotografi"
                else -> item.title.equals(selectedFilter, ignoreCase = true) ||
                        item.filterGroup.equals(selectedFilter, ignoreCase = true)
            }
            val matchesQuery = query.isEmpty() || item.title.lowercase().contains(query)

            item.cardView.visibility = if (matchesFilter && matchesQuery) View.VISIBLE else View.GONE
        }
    }

    private fun setupCategoryCards() {
        getCategoryCards().forEach { item ->
            item.cardView.setOnClickListener {
                val intent = Intent(this, DetailActivity::class.java).apply {
                    putExtra("art_category", item.title)
                }
                startActivity(intent)
            }
        }
    }

    private fun getCategoryCards(): List<CategoryCardItem> = listOf(
        CategoryCardItem(binding.cardDigitalArt, "Digital Art", "Digital Art"),
        CategoryCardItem(binding.cardIlustrasi, "Ilustrasi", "Ilustrasi"),
        CategoryCardItem(binding.cardFotografi, "Fotografi", "Fotografi"),
        CategoryCardItem(binding.card3DCgi, "3D & CGI", "Digital Art"),
        CategoryCardItem(binding.cardPixelArt, "Pixel Art", "Digital Art"),
        CategoryCardItem(binding.cardKarakter, "Karakter", "Ilustrasi")
    )
}