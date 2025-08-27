package com.example.shuttlehub

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class Delivery : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_delivery)

        val payNowButton = findViewById<Button>(R.id.payNowButton)
        payNowButton.setOnClickListener {
            val intent = Intent(this, PayMethods::class.java)
            startActivity(intent)
        }

    }
}