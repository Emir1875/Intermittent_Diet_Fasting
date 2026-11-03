package com.example.idf

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.idf.databinding.ActivitySplashBinding

class SplashActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySplashBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnGetStarted.setOnClickListener {
            checkSessionAndNavigate()
        }
    }

    private fun checkSessionAndNavigate() {
        val sharedPref = getSharedPreferences("user_pref", MODE_PRIVATE)
        val isLoggedIn = sharedPref.getBoolean("is_logged_in", false)

        val targetActivity = if (isLoggedIn) {
            BaseActivity::class.java
        } else {
            LoginActivity::class.java
        }

        val intent = Intent(this, targetActivity)
        startActivity(intent)
        finish()
    }
}