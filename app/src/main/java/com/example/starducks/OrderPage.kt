package com.example.starducks

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.util.Locale

class OrderPage : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_order_page)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//git test
        val rvOrderList = findViewById<RecyclerView>(R.id.rvOrderList)
        val tvTotalAmount = findViewById<TextView>(R.id.tvTotalAmount)

        rvOrderList.layoutManager = LinearLayoutManager(this)

        val adapter = OrderAdapter(CartManager.itemsInOrder)
        rvOrderList.adapter = adapter

        val total = CartManager.getTotalPrice()
        tvTotalAmount.text = String.format(Locale.US, "Total: $%.2f", total)
    }
}