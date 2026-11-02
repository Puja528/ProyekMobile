package com.example.pujaerista_3tib

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.pujaerista_3tib.Onboarding.OnboardingActivity
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SplashScreen : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_splash_screen)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val sharedPref = getSharedPreferences("user_pref", MODE_PRIVATE)
        val isLogin = sharedPref.getBoolean("isLogin", false)
        val isCompletedOnboarding = sharedPref.getBoolean("isCompletedOnboarding", false)

        lifecycleScope.launch {
            delay(2000) // Delay splash screen

            when {
                // 1. Jika sudah login -> Langsung ke MainActivity
                isLogin -> {
                    startActivity(Intent(this@SplashScreen, MainActivity::class.java))
                }
                !isCompletedOnboarding -> {
                    startActivity(Intent(this@SplashScreen, OnboardingActivity::class.java))
                }
                else -> {
                    startActivity(Intent(this@SplashScreen, MainActivity::class.java))
                }
            }
            finish()
        }
    }
}