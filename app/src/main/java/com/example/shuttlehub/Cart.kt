package com.example.shuttlehub

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.text.DecimalFormat

class Cart : AppCompatActivity() {

    private lateinit var cartRecyclerView: RecyclerView
    private lateinit var cartAdapter: CartAdapter
    private lateinit var subtotalValue: TextView
    private lateinit var emptyCartMessage: TextView
    private lateinit var checkoutButton: Button
    private lateinit var orderNoteLabel: TextView
    private lateinit var orderNoteInput: View
    private lateinit var subtotalLabel: TextView

    private val decimalFormat = DecimalFormat("#,##0.00")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_cart)

        initializeViews()
        setupRecyclerView()
        setupClickListeners()
        updateUI()
    }

    override fun onResume() {
        super.onResume()
        cartAdapter.updateCartItems()
        updateUI()
    }

    private fun initializeViews() {
        cartRecyclerView = findViewById(R.id.cartRecyclerView)
        subtotalValue = findViewById(R.id.subtotalValue)
        emptyCartMessage = findViewById(R.id.emptyCartMessage)
        checkoutButton = findViewById(R.id.checkoutButton)
        orderNoteLabel = findViewById(R.id.orderNoteLabel)
        orderNoteInput = findViewById(R.id.orderNoteInput)
        subtotalLabel = findViewById(R.id.subtotalLabel)
    }

    private fun setupRecyclerView() {
        cartAdapter = CartAdapter(CartManager.getCartItems().toMutableList()) {
            updateUI()
        }
        cartRecyclerView.layoutManager = LinearLayoutManager(this)
        cartRecyclerView.adapter = cartAdapter
    }

    private fun setupClickListeners() {

        val cartIcon = findViewById<ImageView>(R.id.cart_icon)
        cartIcon.setOnClickListener {
        }

        val logo = findViewById<ImageView>(R.id.logo)
        logo.setOnClickListener {
            val intent = Intent(this, AboutUs::class.java)
            startActivity(intent)
        }

        val profileIcon = findViewById<ImageView>(R.id.profile_icon)
        profileIcon.setOnClickListener {
            val intent = Intent(this, Userprofile::class.java)
            startActivity(intent)
        }

        val homeIcon = findViewById<ImageView>(R.id.home_icon)
        homeIcon.setOnClickListener {
            val intent = Intent(this, Home::class.java)
            startActivity(intent)
        }

        val backButton = findViewById<ImageView>(R.id.backButton)
        backButton.setOnClickListener {
            finish()
        }

        checkoutButton.setOnClickListener {
            if (CartManager.getCartItems().isNotEmpty()) {
                val intent = Intent(this, Delivery::class.java)
                startActivity(intent)
            }
        }
    }

    private fun updateUI() {
        val cartItems = CartManager.getCartItems()
        val subtotal = CartManager.getSubtotal()

        if (cartItems.isEmpty()) {

            cartRecyclerView.visibility = View.GONE
            emptyCartMessage.visibility = View.VISIBLE
            orderNoteLabel.visibility = View.GONE
            orderNoteInput.visibility = View.GONE
            subtotalLabel.visibility = View.GONE
            subtotalValue.visibility = View.GONE
            checkoutButton.visibility = View.GONE
        } else {

            cartRecyclerView.visibility = View.VISIBLE
            emptyCartMessage.visibility = View.GONE
            orderNoteLabel.visibility = View.VISIBLE
            orderNoteInput.visibility = View.VISIBLE
            subtotalLabel.visibility = View.VISIBLE
            subtotalValue.visibility = View.VISIBLE
            checkoutButton.visibility = View.VISIBLE

            subtotalValue.text = "Rs ${decimalFormat.format(subtotal)}"
        }
    }
}