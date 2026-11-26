package com.example.pujaerista_3tib.Home.detail

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.pujaerista_3tib.R
import com.example.pujaerista_3tib.databinding.ActivityDetailBinding
import com.google.android.material.snackbar.Snackbar

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding
    private var isLiked = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        bindArtData()
        setupTopActions()
        setupBottomAction()
    }

    private fun bindArtData() {
        val title = intent.getStringExtra("art_title")?.takeIf { it.isNotBlank() }
            ?: "Between Two Worlds"
        val artist = intent.getStringExtra("art_artist")?.takeIf { it.isNotBlank() }
            ?: "Dina Salsabila"
        val category = intent.getStringExtra("art_category")?.takeIf { it.isNotBlank() }
            ?: "Digital Art"

        binding.tvDetailTitle.text = title
        binding.tvArtistName.text = artist
        binding.tvArtistInitial.text = artist.first().uppercaseChar().toString()
        binding.tvArtCategoryYear.text = "$category  |  2024"
    }

    private fun setupTopActions() {
        binding.btnBack.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        binding.btnLike.setOnClickListener {
            isLiked = !isLiked
            binding.btnLike.setImageResource(
                if (isLiked) R.drawable.ic_heart_filled else R.drawable.ic_heart_filled
            )
            Snackbar.make(
                binding.main,
                if (isLiked) "Ditambahkan ke koleksi favorit" else "Dihapus dari favorit",
                Snackbar.LENGTH_SHORT
            )
                .setAnchorView(binding.btnViewArtist)
                .show()
        }

        binding.btnShare.setOnClickListener {
            val title = binding.tvDetailTitle.text.toString()
            val artist = binding.tvArtistName.text.toString()
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_SUBJECT, title)
                putExtra(Intent.EXTRA_TEXT, "Lihat karya \"$title\" oleh $artist di AERIS.")
            }
            startActivity(Intent.createChooser(shareIntent, "Bagikan karya"))
        }
    }

    private fun setupBottomAction() {
        binding.btnViewArtist.setOnClickListener {
            val artistName = binding.tvArtistName.text.toString()
            Toast.makeText(this, "Profil seniman: $artistName", Toast.LENGTH_SHORT).show()
            // Jika ingin membuka halaman web/detail tambahan, arahkan ke Intent yang sesuai di sini
        }
    }
}