package com.example.shuttlehub

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class Home : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)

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

        val shopIcon = findViewById<ImageView>(R.id.shop_icon)

        shopIcon.setOnClickListener {
            val intent = Intent(this, Racket1::class.java)
            startActivity(intent)
            finish()
        }

        val courtIcon = findViewById<ImageView>(R.id.court_icon)

        courtIcon.setOnClickListener {
            val intent = Intent(this, CourtBook1::class.java)
            startActivity(intent)
            finish()
        }

        val repairIcon = findViewById<ImageView>(R.id.repair_icon)

        repairIcon.setOnClickListener {
            val intent = Intent(this, RequestRepair::class.java)
            startActivity(intent)
            finish()
        }




    }
}