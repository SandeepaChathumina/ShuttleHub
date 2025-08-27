package com.example.shuttlehub

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import java.text.DecimalFormat

class CartAdapter(
    private var cartItems: MutableList<CartItem>,
    private val onQuantityChanged: () -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    private val decimalFormat = DecimalFormat("#,##0.00")

    class CartViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val productImage: ImageView = itemView.findViewById(R.id.productImage)
        val productName: TextView = itemView.findViewById(R.id.productName)
        val productPrice: TextView = itemView.findViewById(R.id.productPrice)
        val tvQuantity: TextView = itemView.findViewById(R.id.tvQuantity)
        val btnDecrease: Button = itemView.findViewById(R.id.btnDecrease)
        val btnIncrease: Button = itemView.findViewById(R.id.btnIncrease)
        val totalPrice: TextView = itemView.findViewById(R.id.totalPrice)
        val removeButton: ImageButton = itemView.findViewById(R.id.removeButton)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.activity_cart_item, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val item = cartItems[position]

        holder.productImage.setImageResource(item.imageResId)
        holder.productName.text = item.name
        holder.productPrice.text = "Rs ${decimalFormat.format(item.price)}"
        holder.tvQuantity.text = item.quantity.toString()
        holder.totalPrice.text = "Rs ${decimalFormat.format(item.getTotalPrice())}"

        holder.btnDecrease.setOnClickListener {
            if (item.quantity > 1) {
                CartManager.updateQuantity(item.id, item.quantity - 1)
                updateCartItems()
                onQuantityChanged()
            }
        }

        holder.btnIncrease.setOnClickListener {
            CartManager.updateQuantity(item.id, item.quantity + 1)
            updateCartItems()
            onQuantityChanged()
        }

        holder.removeButton.setOnClickListener {
            CartManager.removeItem(item.id)
            updateCartItems()
            onQuantityChanged()
        }
    }

    override fun getItemCount(): Int = cartItems.size

    fun updateCartItems() {
        cartItems.clear()
        cartItems.addAll(CartManager.getCartItems())
        notifyDataSetChanged()
    }
}