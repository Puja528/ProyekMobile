package com.example.pujaerista_3tib.Home.saved

import android.os.Bundle
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.example.pujaerista_3tib.Onboarding.Onboarding1Fragment
import com.example.pujaerista_3tib.Onboarding.Onboarding2Fragment
import com.example.pujaerista_3tib.Onboarding.Onboarding3Fragment
import com.example.pujaerista_3tib.R
import com.example.pujaerista_3tib.databinding.ActivitySavedBinding

class SavedActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySavedBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySavedBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setSupportActionBar(binding.toolbar)
        supportActionBar?.apply {
            title = "Sketsa Art"
            subtitle = "Kategori sketsa"
            setDisplayHomeAsUpEnabled(true)
            setDisplayShowHomeEnabled(true)
            setHomeAsUpIndicator(R.drawable.ic_arrow_back)
        }
//      Menampilkan fragment pertama secara default
        replaceFragment(SavedAllFragment(), addToBackStack = false)
//      Setup event click untuk mengganti fragment
        binding.chipFragment1.setOnClickListener { replaceFragment(SavedAllFragment()) }
        binding.chipFragment2.setOnClickListener { replaceFragment(SavedWorkFragment()) }
        binding.chipFragment3.setOnClickListener { replaceFragment(SavedArtistFragment()) }
    }

    private fun replaceFragment(fragment: Fragment, addToBackStack: Boolean = true) {
        val transaction = supportFragmentManager.beginTransaction()
            .replace(binding.fragmentContainer.id, fragment)
        if (addToBackStack) transaction.addToBackStack(null)
        transaction.commit()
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