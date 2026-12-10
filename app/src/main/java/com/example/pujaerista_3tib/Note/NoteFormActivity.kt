package com.example.pujaerista_3tib.Note

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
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
import com.example.pujaerista_3tib.MainActivity
import com.example.pujaerista_3tib.R
import com.example.pujaerista_3tib.data.AppDatabase
import com.example.pujaerista_3tib.data.entity.NoteEntity
import com.example.pujaerista_3tib.data.remote.NoteDto
import com.example.pujaerista_3tib.data.remote.SupabaseClient
import com.example.pujaerista_3tib.databinding.ActivityNoteFormBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody.Companion.asRequestBody
import java.io.File
import java.io.FileOutputStream

class NoteFormActivity : AppCompatActivity() {
    private lateinit var binding: ActivityNoteFormBinding
    private lateinit var db: AppDatabase
    private var selectedImageUri: Uri? = null

    private val pickImageLauncher = registerForActivityResult(
        ActivityResultContracts.PickVisualMedia()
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

        setSupportActionBar(binding.toolbar)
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
            val title = binding.etTitle.text.toString().trim()
            val content = binding.etContent.text.toString().trim()
            if (title.isBlank() || content.isBlank()) {
                Toast.makeText(this, "Isi semua kolom!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            binding.btnSaveNote.isEnabled = false
            lifecycleScope.launch {
                try {
                    var publicImageUrl: String? = null
                    val savedImagePath = selectedImageUri?.let { uri ->
                        saveImageToInternalStorage(uri)
                    }

                    // 1. Simpan ke Room lokal
                    db.noteDao().insert(
                        NoteEntity(
                            title = title,
                            content = content,
                            imagePath = savedImagePath
                        )
                    )

                    // 2. Upload gambar (jika ada) & simpan data ke Supabase (schema: mobile)
                    try {
                        if (savedImagePath != null) {
                            val file = File(savedImagePath)
                            val fileName = "note_${System.currentTimeMillis()}.jpg"
                            val requestBody = file.asRequestBody("image/jpeg".toMediaTypeOrNull())
                            val uploadResponse = SupabaseClient.api.uploadImage(fileName, "image/jpeg", requestBody)
                            if (uploadResponse.isSuccessful) {
                                publicImageUrl = SupabaseClient.getPublicImageUrl(fileName)
                            } else {
                                Log.e("SUPABASE_UPLOAD", "Gagal upload gambar: ${uploadResponse.code()} - ${uploadResponse.errorBody()?.string()}")
                            }
                        }

                        val response = SupabaseClient.api.insertNote(
                            NoteDto(
                                title = title,
                                content = content,
                                imageUrl = publicImageUrl
                            )
                        )
                        if (response.isSuccessful) {
                            Toast.makeText(this@NoteFormActivity, "Berhasil masuk ke Supabase!", Toast.LENGTH_SHORT).show()
                        } else {
                            val errBody = response.errorBody()?.string()
                            Log.e("SUPABASE_INSERT", "Gagal insert: ${response.code()} - $errBody")
                            Toast.makeText(this@NoteFormActivity, "Supabase Error ${response.code()}", Toast.LENGTH_LONG).show()
                        }
                    } catch (e: Exception) {
                        Log.e("SUPABASE_EXCEPTION", "Exception: ${e.message}", e)
                        Toast.makeText(this@NoteFormActivity, "Koneksi Supabase gagal: ${e.message}", Toast.LENGTH_LONG).show()
                    }

                    val intent = Intent(this@NoteFormActivity, MainActivity::class.java).apply {
                        putExtra("OPEN_FRAGMENT", "NOTES")
                        flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
                    }
                    startActivity(intent)
                    finish()
                } catch (e: Exception) {
                    binding.btnSaveNote.isEnabled = true
                    Toast.makeText(this@NoteFormActivity, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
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