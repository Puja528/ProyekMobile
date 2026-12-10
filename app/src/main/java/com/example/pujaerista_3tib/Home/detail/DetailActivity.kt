package com.example.pujaerista_3tib.Home.detail

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.pujaerista_3tib.R
import com.example.pujaerista_3tib.data.AppDatabase
import com.example.pujaerista_3tib.data.dao.KoleksiDao
import com.example.pujaerista_3tib.data.entity.KoleksiEntity
import com.example.pujaerista_3tib.data.remote.KoleksiDto
import com.example.pujaerista_3tib.data.remote.SupabaseClient
import com.example.pujaerista_3tib.databinding.ActivityDetailBinding
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding
    private lateinit var koleksiDao: KoleksiDao

    private var isLiked = false
    private var userId: Int = 1
    private var karyaId: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Inisialisasi database & ambil data intent di dalam onCreate agar tidak crash
        koleksiDao = AppDatabase.getInstance(this).koleksiDao()
        userId = intent.getIntExtra("user_id", 1)
        karyaId = intent.getIntExtra("karya_id", 0)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        bindArtData()
        observeSavedStatus()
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

    // Memantau status dari database apakah gambar ini sudah disimpan user
    private fun observeSavedStatus() {
        if (karyaId == 0) return

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                koleksiDao.isKaryaSaved(userId, karyaId).collectLatest { saved ->
                    isLiked = saved
                    updateLikeIcon(saved)
                }
            }
        }
    }

    private fun updateLikeIcon(saved: Boolean) {
        binding.btnLike.setImageResource(R.drawable.ic_heart_filled)
        // Ubah warna ikon: merah/pink jika tersimpan, putih transparan jika belum
        binding.btnLike.alpha = if (saved) 1.0f else 0.45f
    }

    private fun setupTopActions() {
        binding.btnBack.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        binding.btnLike.setOnClickListener {
            if (karyaId == 0) {
                Toast.makeText(this, "ID Karya tidak ditemukan", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            lifecycleScope.launch {
                val targetState = !isLiked
                if (targetState) {
                    // Simpan ke tabel koleksi
                    koleksiDao.insertKoleksi(
                        KoleksiEntity(
                            userId = userId,
                            karyaId = karyaId,
                            kategoriKoleksi = "Karya"
                        )
                    )
                    Snackbar.make(binding.main, "Ditambahkan ke koleksi favorit", Snackbar.LENGTH_SHORT)
                        .setAnchorView(binding.btnViewArtist)
                        .show()
                } else {
                    // Hapus dari tabel koleksi
                    koleksiDao.deleteByKarya(userId = userId, karyaId = karyaId)
                    Snackbar.make(binding.main, "Dihapus dari koleksi favorit", Snackbar.LENGTH_SHORT)
                        .setAnchorView(binding.btnViewArtist)
                        .show()
                }
            }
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
        }
    }
}