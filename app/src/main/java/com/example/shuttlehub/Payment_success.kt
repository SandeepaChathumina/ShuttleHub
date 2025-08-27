package com.example.shuttlehub

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class Payment_success : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_payment_success)

        val continueBtn = findViewById<Button>(R.id.continueButton)
        val viewOrdersBtn = findViewById<Button>(R.id.viewOrdersButton)



        // Navigate to home (or shopping screen)
        continueBtn.setOnClickListener {
            val intent = Intent(this, Racket1::class.java)
            startActivity(intent)
            finish()
        }

        // Navigate to Orders screen
        viewOrdersBtn.setOnClickListener {
            val intent = Intent(this, Cart::class.java)
            startActivity(intent)
        }
    }
}
