package com.example.starducks

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat.startActivity
import androidx.recyclerview.widget.RecyclerView

class CoffeeAdapter(private val coffeeList: List<Coffee>) :
    RecyclerView.Adapter<CoffeeAdapter.CoffeeViewHolder>() {

    class CoffeeViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val img: ImageView = view.findViewById(R.id.imgCoffee)
        val name: TextView = view.findViewById(R.id.tvCoffeeName)
        val price: TextView = view.findViewById(R.id.tvCoffeePrice)
        val btn: Button = view.findViewById(R.id.btnAddOrder)
    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CoffeeViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_coffee, parent, false)
        return CoffeeViewHolder(view)
    }

    override fun onBindViewHolder(holder: CoffeeViewHolder, position: Int) {
        val coffee = coffeeList[position]
        holder.name.text = coffee.name
        holder.price.text = String.format("$%.2f", coffee.price)
        holder.img.setImageResource(coffee.imageRes)

        holder.btn.setOnClickListener {
            CartManager.itemsInOrder.add(coffee)

            Toast.makeText(holder.itemView.context, "${coffee.name} added!", Toast.LENGTH_SHORT).show()

            val context = holder.itemView.context
            val intent = Intent(context, OrderPage::class.java)
            context.startActivity(intent)
        }
    }

    override fun getItemCount() = coffeeList.size
}