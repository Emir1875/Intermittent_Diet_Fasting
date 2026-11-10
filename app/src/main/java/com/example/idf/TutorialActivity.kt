package com.example.idf

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.tbuonomo.viewpagerdotsindicator.DotsIndicator

class TutorialActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tutorial)

        val viewPager = findViewById<ViewPager2>(R.id.viewPagerTutorial)
        val dotIndicator = findViewById<DotsIndicator>(R.id.dotIndicator)
        val btnFinish = findViewById<Button>(R.id.btnFinishTutorial)

        val fragmentList = listOf(
            Tutorial1Fragment(),
            Tutorial2Fragment(),
            Tutorial3Fragment()
        )

        val adapter = TutorialFragmentAdapter(this, fragmentList)
        viewPager.adapter = adapter
        dotIndicator.attachTo(viewPager)

        btnFinish.setOnClickListener {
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

        startActivity(Intent(this, targetActivity))
        finish()
    }
}