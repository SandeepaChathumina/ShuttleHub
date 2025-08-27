package com.example.shuttlehub

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class Userprofile : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_userprofile)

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

        val logout = findViewById<TextView>(R.id.logout)

        logout.setOnClickListener {
            val intent = Intent(this, Login::class.java)
            startActivity(intent)
            finish()
        }

    }
}