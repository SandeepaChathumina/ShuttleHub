package com.example.shuttlehub

data class CartItem(
    val id: String,
    val name: String,
    val price: Double,
    val imageResId: Int,
    var quantity: Int = 1
) {
    fun getTotalPrice(): Double {
        return price * quantity
    }
}