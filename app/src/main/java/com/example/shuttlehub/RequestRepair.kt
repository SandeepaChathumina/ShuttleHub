package com.example.shuttlehub

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RequestRepair : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_request_repair)

        findViewById<Button>(R.id.requestButton).setOnClickListener {
            Toast.makeText(this, "Repair request submitted successfully!", Toast.LENGTH_SHORT).show()
        }

        findViewById<ImageView>(R.id.cart_icon).setOnClickListener {
            startActivity(Intent(this, Cart::class.java))
            finish()
        }

        findViewById<ImageView>(R.id.logo).setOnClickListener {
            startActivity(Intent(this, AboutUs::class.java))
            finish()
        }

        findViewById<ImageView>(R.id.profile_icon).setOnClickListener {
            startActivity(Intent(this, Userprofile::class.java))
            finish()
        }

        findViewById<ImageView>(R.id.home_icon).setOnClickListener {
            startActivity(Intent(this, Home::class.java))
            finish()
        }
    }
}