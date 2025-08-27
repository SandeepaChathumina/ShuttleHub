package com.example.shuttlehub

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class PayMethods : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_pay_methods)


        val bookButton = findViewById<Button>(R.id.bookButton)

        bookButton.setOnClickListener {
            val intent = Intent(this, Payment_success::class.java)
            startActivity(intent)
            finish()
        }
    }
}