package com.example.shuttlehub

object CartManager {
    private val cartItems = mutableListOf<CartItem>()

    fun addItem(product: Product) {
        val existingItem = cartItems.find { it.name == product.name }
        if (existingItem != null) {
            existingItem.quantity++
        } else {
            val price = product.price.replace("Rs ", "").replace(",", "").toDoubleOrNull() ?: 0.0
            cartItems.add(
                CartItem(
                    id = System.currentTimeMillis().toString(),
                    name = product.name,
                    price = price,
                    imageResId = product.imageResId,
                    quantity = 1
                )
            )
        }
    }

    fun removeItem(itemId: String) {
        cartItems.removeAll { it.id == itemId }
    }

    fun updateQuantity(itemId: String, newQuantity: Int) {
        val item = cartItems.find { it.id == itemId }
        if (item != null) {
            if (newQuantity <= 0) {
                removeItem(itemId)
            } else {
                item.quantity = newQuantity
            }
        }
    }

    fun getCartItems(): List<CartItem> {
        return cartItems.toList()
    }

    fun getSubtotal(): Double {
        return cartItems.sumOf { it.getTotalPrice() }
    }

    fun clearCart() {
        cartItems.clear()
    }

    fun getItemCount(): Int {
        return cartItems.sumOf { it.quantity }
    }
}