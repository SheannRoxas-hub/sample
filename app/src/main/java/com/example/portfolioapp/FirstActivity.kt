package com.example.portfolioapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.google.android.material.bottomnavigation.BottomNavigationView

class FirstActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Set the content view to your skills layout
        setContentView(R.layout.skills)

        // Set up the toolbar
        val toolbar: Toolbar = findViewById(R.id.toolbar_skills)
        setSupportActionBar(toolbar)

        // Set up the Bottom Navigation listener
        val bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottom_navigation_skills)

        // Highlight the correct icon in the navigation bar
        bottomNavigationView.selectedItemId = R.id.skills_icon

        bottomNavigationView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.home_icon -> {
                    // Navigate back to the main screen
                    val intent = Intent(this, MainActivity::class.java)
                    startActivity(intent)
                    overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
                    finish() // Finish this activity so the user can't go back to it
                    true
                }
                R.id.skills_icon -> {
                    // Already on this screen, do nothing but return true
                    true
                }
                // Add other cases for more navigation items if needed
                else -> false
            }
        }
    }
}
