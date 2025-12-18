package com.example.portfolioapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.WindowCompat
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // This line enables edge-to-edge display
        WindowCompat.setDecorFitsSystemWindows(window, false)

        // Set the content view to your home layout
        setContentView(R.layout.home)

        // Set up the toolbar
        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        // --- Start of Navigation Code ---

        // 1. Find the BottomNavigationView
        val bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottom_navigation)

        // 2. Set the current screen's item as selected
        bottomNavigationView.selectedItemId = R.id.home_icon

        // 3. Set up the listener
        bottomNavigationView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.home_icon -> {
                    // Already on this screen, do nothing but return true
                    true
                }
                R.id.skills_icon -> {
                    // Navigate to the Skills screen
                    val intent = Intent(this, FirstActivity::class.java)
                    startActivity(intent)
                    // Optional: Use a fade transition
                    overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
                    true
                }
                // Add other cases for more navigation items if needed
                else -> false
            }
        }
        // --- End of Navigation Code ---
    }
}
