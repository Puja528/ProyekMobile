package com.example.pujaerista_3tib

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.example.pujaerista_3tib.Home.HomeFragment
import com.example.pujaerista_3tib.Home.explore.ExploreActivity
import com.example.pujaerista_3tib.Home.saved.SavedActivity
import com.example.pujaerista_3tib.Note.NotesFragment
import com.example.pujaerista_3tib.Profile.ProfileFragment
import com.example.pujaerista_3tib.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        if (savedInstanceState == null) {
            if (intent.getStringExtra("OPEN_FRAGMENT") == "NOTES") {
                loadFragment(NotesFragment())
                binding.bottomNavView.selectedItemId = R.id.note
            } else {
                loadFragment(HomeFragment())
                binding.bottomNavView.selectedItemId = R.id.home
            }
        }

        setupBottomNav()
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        if (intent.getStringExtra("OPEN_FRAGMENT") == "NOTES") {
            loadFragment(NotesFragment())
            binding.bottomNavView.selectedItemId = R.id.note
        }
    }

    private fun setupBottomNav() {
        binding.bottomNavView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.home -> {
                    loadFragment(HomeFragment())
                    true
                }
                R.id.explore -> {
                    startActivity(Intent(this, ExploreActivity::class.java))
                    true
                }
                R.id.saved -> {
                    val intent = Intent(this, SavedActivity::class.java).apply {
                        putExtra("user_id", 1)
                    }
                    startActivity(intent)
                    true
                }
                R.id.note -> {
                    loadFragment(NotesFragment()) // Menampilkan halaman NotesFragment
                    true
                }
                R.id.profile -> {
                    loadFragment(ProfileFragment())
                    true
                }
                else -> false
            }
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(binding.fragmentContainer.id, fragment)
            .commit()
    }
}