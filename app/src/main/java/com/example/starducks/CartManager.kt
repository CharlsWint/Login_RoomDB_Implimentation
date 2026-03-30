package com.example.starducks

object CartManager {
    val itemsInOrder = mutableListOf<Coffee>()

    fun getTotalPrice(): Double {
        return itemsInOrder.sumOf { it.price }
    }
}