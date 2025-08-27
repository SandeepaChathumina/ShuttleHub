package com.example.shuttlehub

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class BookingForm : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_book_court_form)

        val cartIcon = findViewById<ImageView>(R.id.cart_icon)

        cartIcon.setOnClickListener {
            val intent = Intent(this, Cart::class.java)
            startActivity(intent)
            finish()
        }

        val logo = findViewById<ImageView>(R.id.logo)

        logo.setOnClickListener {
            val intent = Intent(this, AboutUs::class.java)
            startActivity(intent)
            finish()
        }

        val profileIcon = findViewById<ImageView>(R.id.profile_icon)

        profileIcon.setOnClickListener {
            val intent = Intent(this, Userprofile::class.java)
            startActivity(intent)
            finish()
        }

        val homeIcon = findViewById<ImageView>(R.id.home_icon)

        homeIcon.setOnClickListener {
            val intent = Intent(this, Home::class.java)
            startActivity(intent)
            finish()
        }

        findViewById<Button>(R.id.confirmButton).setOnClickListener {
            Toast.makeText(this, "Court Booked successfully!", Toast.LENGTH_SHORT).show()
        }

    }
}