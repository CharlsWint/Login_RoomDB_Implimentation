package com.example.starducks

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.content.Intent
class homepage : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_homepage)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // --- RECYCLERVIEW LOGIC STARTS HERE ---
        val recyclerView = findViewById<RecyclerView>(R.id.rvCoffeeList)

        // 1. Create your data
        val coffeeItems = listOf(
            Coffee("Espresso", 3.50, R.drawable.espresso),
            Coffee("Cappuccino", 4.50, R.drawable.cappuccino),
            Coffee("Iced Latte", 5.00, R.drawable.iced_latte),
            Coffee("Mocha", 5.50, R.drawable.mocha),
            Coffee("Caramel Macchiato", 5.75, R.drawable.caramel_macchiato)
        )

        // 2. Set the layout manager and adapter
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = CoffeeAdapter(coffeeItems)
        // --------------------------------------

        val navBar = findViewById<com.google.android.material.bottomnavigation.BottomNavigationView>(R.id.bottom_navigation)

        navBar.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> true // We are already here!

                R.id.nav_orders -> {
                    // This line opens the OrderPage
                    val intent = Intent(this, OrderPage::class.java)
                    startActivity(intent)
                    true
                }

                R.id.nav_profile -> {
                    // Handle profile here later
                    true
                }
                else -> false
            }
        }
    }
}