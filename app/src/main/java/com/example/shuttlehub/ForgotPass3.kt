package com.example.shuttlehub

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class ForgotPass3 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_forgot_pass3)


        val confirmBtn = findViewById<TextView>(R.id.confirm_btn)

        confirmBtn.setOnClickListener {
            val intent = Intent(this, ForgotPass4::class.java)
            startActivity(intent)
            finish()
        }

    }
}