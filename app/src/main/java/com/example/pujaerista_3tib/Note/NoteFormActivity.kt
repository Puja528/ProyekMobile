package com.example.pujaerista_3tib.Note

import android.net.Uri
import android.os.Bundle
import android.view.MenuItem
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.pujaerista_3tib.R
import com.example.pujaerista_3tib.data.entity.NoteEntity
import com.example.pujaerista_3tib.databinding.ActivityNoteFormBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream

class NoteFormActivity : AppCompatActivity() { //form untuk membuat dan menyimpan data baru
    private lateinit var binding: ActivityNoteFormBinding
    private lateinit var db: AppDatabase
    private var selectedImageUri: Uri? = null

    private val pickImageLauncher = registerForActivityResult(
        ActivityResultContracts.PickVisualMedia() //buka pemilih galeri khusus gambar
    ) { uri: Uri? ->
        if (uri != null) {
            selectedImageUri = uri
            binding.ivNoteImage.setImageURI(uri)
            binding.ivNoteImage.visibility = View.VISIBLE
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityNoteFormBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        setSupportActionBar(binding.toolbar) //memasang toolbar dengan judul note form
        supportActionBar?.apply {
            title = "Note Form"
            setDisplayHomeAsUpEnabled(true)
            setDisplayShowHomeEnabled(true)
            setHomeAsUpIndicator(R.drawable.ic_arrow_back)
        }
        db = AppDatabase.getInstance(this)

        binding.btnPickImage.setOnClickListener {
            pickImageLauncher.launch(
                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
            )
        }

        binding.btnSaveNote.setOnClickListener {
            val title = binding.etTitle.text.toString().trim() //mengambil judul
            val content = binding.etContent.text.toString().trim() //mengambil konten
            if (title.isBlank() || content.isBlank()) { //memeriksa apakah ada yg kosong
                Toast.makeText(  //muncul toast
                    this, "Isi semua kolom!", Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }
            binding.btnSaveNote.isEnabled = false //menonaktifkan tombol simpan agar tidak bisa dipencet berkali"
            lifecycleScope.launch {
                try {
                    val savedImagePath = selectedImageUri?.let { uri -> //gambar disalin ke penyimpanan
                        saveImageToInternalStorage(uri)
                    }
                    db.noteDao().insert( //lalu pathnya dimasukkan ke
                        NoteEntity(
                            title = title,
                            content = content,
                            imagePath = savedImagePath
                        )
                    )
                    finish() //berhasil meyimpan
                } catch (e: Exception) {
                    binding.btnSaveNote.isEnabled = true
                    Toast.makeText( //jika gagal
                        this@NoteFormActivity,
                        "Gagal menyimpan catatan",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }

    private suspend fun saveImageToInternalStorage(uri: Uri): String? = withContext(Dispatchers.IO) {
        val inputStream = contentResolver.openInputStream(uri) ?: return@withContext null
        val imagesDir = File(filesDir, "note_images").apply {
            if (!exists()) mkdirs()
        }
        val fileName = "note_${System.currentTimeMillis()}.jpg"
        val outFile = File(imagesDir, fileName)

        inputStream.use { input ->
            FileOutputStream(outFile).use { output ->
                input.copyTo(output)
            }
        }
        outFile.absolutePath
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                onBackPressedDispatcher.onBackPressed()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}