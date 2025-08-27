package com.example.shuttlehub

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class ViewRacket : AppCompatActivity() {

    private var currentQuantity = 1
    private lateinit var tvQuantity: TextView
    private lateinit var productData: Product

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_view_racket)

        val productName = intent.getStringExtra("product_name") ?: "Product Name"
        val productPrice = intent.getStringExtra("product_price") ?: "Rs 0.00"
        val productImageResId = intent.getIntExtra("product_image", R.drawable.racketimg)

        productData = Product(productName, productPrice, productImageResId)

        initializeViews(productImageResId, productName, productPrice)
        setupClickListeners()
    }

    private fun initializeViews(imageResId: Int, name: String, price: String) {

        val productImageView = findViewById<ImageView>(R.id.productImage)
        val productNameTextView = findViewById<TextView>(R.id.productName)
        val productPriceTextView = findViewById<TextView>(R.id.productPrice)
        tvQuantity = findViewById(R.id.tvQuantity)

        productImageView.setImageResource(imageResId)
        productNameTextView.text = name
        productPriceTextView.text = price
        tvQuantity.text = currentQuantity.toString()
    }

    private fun setupClickListeners() {

        val backButton = findViewById<ImageButton>(R.id.backButton)
        backButton.setOnClickListener {
            finish()
        }

        val btnDecrease = findViewById<Button>(R.id.btnDecrease)
        val btnIncrease = findViewById<Button>(R.id.btnIncrease)

        btnDecrease.setOnClickListener {
            if (currentQuantity > 1) {
                currentQuantity--
                tvQuantity.text = currentQuantity.toString()
            }
        }

        btnIncrease.setOnClickListener {
            currentQuantity++
            tvQuantity.text = currentQuantity.toString()
        }

        val addToCartButton = findViewById<Button>(R.id.addToCartButton)
        addToCartButton.setOnClickListener {

            repeat(currentQuantity) {
                CartManager.addItem(productData)
            }
            Toast.makeText(this, "Added $currentQuantity item(s) to cart", Toast.LENGTH_SHORT).show()

            currentQuantity = 1
            tvQuantity.text = currentQuantity.toString()
        }

        val buyNowButton = findViewById<Button>(R.id.buyNowButton)
        buyNowButton.setOnClickListener {

            repeat(currentQuantity) {
                CartManager.addItem(productData)
            }
            Toast.makeText(this, "Added to cart", Toast.LENGTH_SHORT).show()

            val intent = Intent(this, Cart::class.java)
            startActivity(intent)
        }
    }
}