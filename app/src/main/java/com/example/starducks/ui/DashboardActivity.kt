package com.example.starducks.ui

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.starducks.R

class DashboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_dashboard)

        // Basic toolbar setup if needed
        setSupportActionBar(findViewById(R.id.toolbar))

        // Handle edge-to-edge window insets
        val rootLayout = findViewById<androidx.coordinatorlayout.widget.CoordinatorLayout>(android.R.id.content)
        ViewCompat.setOnApplyWindowInsetsListener(rootLayout ?: return) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
