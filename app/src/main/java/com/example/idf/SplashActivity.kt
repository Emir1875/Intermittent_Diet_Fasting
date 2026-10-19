package com.example.idf

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.idf.databinding.ActivitySplashBinding
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SplashActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySplashBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val sharedPref = getSharedPreferences("user_pref", MODE_PRIVATE)
        val isLogin = sharedPref.getBoolean("isLogin", false)

        binding.btnGetStarted.setOnClickListener {
            navigateToNext(isLogin)
        }

        lifecycleScope.launch {
            delay(2000)
            navigateToNext(isLogin)
        }
    }

    private fun navigateToNext(isLogin: Boolean) {
        if (!isFinishing) {
            val target = if (isLogin) BaseActivity::class.java else LoginActivity::class.java //[cite: 66]
            startActivity(Intent(this, target))
            finish() //[cite: 66]
        }
    }
}