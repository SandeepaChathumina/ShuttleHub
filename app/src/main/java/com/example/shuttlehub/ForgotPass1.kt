package com.example.shuttlehub

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class ForgotPass1 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_forgotpass1)

        val resetBtn = findViewById<TextView>(R.id.reset_btn)

        resetBtn.setOnClickListener {
            val intent = Intent(this, ForgotPass2::class.java)
            startActivity(intent)
            finish()
        }

    }
}